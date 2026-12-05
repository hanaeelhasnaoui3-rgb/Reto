#import "../ayudas.typ": *

= Copias de seguridad

== Buenas prácticas estudiadas
Una copia de seguridad solo sirve si se puede restaurar cuando hace falta. Estas son las prácticas que hemos tenido en cuenta para diseñar el plan:

- *Regla 3-2-1:* tres copias de los datos (el original y dos copias), en dos tipos de medios distintos, con una
  de ellas fuera del equipo.
- *Tipos de copia:* la completa copia todo; la incremental copia solo lo que ha cambiado desde la última copia; la diferencial copia lo que ha cambiado desde la última completa. Las incrementales ocupan poco y son rápidas, pero para restaurar hacen falta todas las anteriores.
- *Automatización:* las copias manuales se olvidan. Se programan a una hora en la que haya poco uso del servidor.
- *Retención:* decidir cuántas versiones se conservan y durante cuánto tiempo, para no llenar el disco ni perder  el historial útil.
- *Cifrado:* las copias contienen los datos de todos los departamentos, así que se cifran y el disco de copias tiene permisos restringidos.
- *Pruebas de restauración:* una copia que nunca se ha restaurado no se sabe si funciona.

Fuentes consultadas:

- Travelers Institute, «Practice Five: Back Up Your Data, Save Your Organization», que resume las recomendaciones de CISA sobre la regla 3-2-1. https://institute.travelers.com/cyber-security/cyber-readiness/backup-data
- CISA, «Cyber Essentials Toolkit 5: Your Data», sobre copias de seguridad automáticas y pruebas de restauración. https://www.cisa.gov/sites/default/files/publications/Cyber%20Essentials%20Toolkit%205%2020201015_508.pdf
- Documentación oficial de Duplicati. https://docs.duplicati.com

== Comparativa de herramientas
Buscamos una herramienta externa de código abierto, con interfaz gráfica y capaz de ejecutarse sola. Estas fueron las candidatas:

#tabla(
  columns: (3cm, 3cm, 3cm, auto, auto),
  [*Herramienta*], [*Licencia*], [*Interfaz*], [*Automatización*], [*Observaciones*],
  [Duplicati], [MIT (código abierto)], [Web gráfica], [Programador propio y servicio de Windows], [Copias incrementales, cifrado AES-256, restauración desde la interfaz y uso de instantáneas VSS para archivos abiertos.],
  [Kopia], [Apache 2.0 (código abierto)], [Aplicación gráfica (KopiaUI)], [Políticas de programación propias], [Muy completa, pero con menos documentación y tutoriales en español.],
  [UrBackup], [AGPL (código abierto)], [Panel web], [Servidor propio], [Pensada para copiar muchos equipos; exige montar un servidor y un cliente.],
  [FreeFileSync], [GPL (código abierto)], [Gráfica], [Necesita el Programador de tareas de Windows], [Es una herramienta de sincronización, no de copias con historial de versiones.],
  [Veeam Agent Free y Iperius Backup], [Propietarias], [Gráfica], [Programador propio], [Descartadas porque no son de código abierto.],
)

Elegimos *Duplicati* porque cumple todos los requisitos con el menor montaje: es de código abierto, se maneja desde una interfaz gráfica, hace copias incrementales cifradas y trae su propio programador de tareas. Los problemas que tuvimos al instalarla en la máquina virtual y cómo se resolvieron se explican en el apartado #link(<actualizacion-windows>)[Actualización de Windows].

== Plan de copias
#tabla(
  columns: (auto, 1fr),
  [*Elemento*], [*Decisión*],
  [Qué se copia], [`G:\Shared` (con sus carpetas de departamentos y personales) y `G:\Oculta`.],
  [Destino], [Segundo disco virtual de la máquina (partición `H:`, etiqueta «Copias»), que representa el disco de 4 TB del presupuesto.],
  [Herramienta externa], [Duplicati, de código abierto, instalada como servicio de Windows.],
  [Tipo de copia], [Primera copia completa y después incrementales.],
  [Frecuencia y hora], [Todos los días: `Shared` a las 02:00 y `Oculta` a las 02:30, para que no se solapen.],
  [Retención], [Retención inteligente de Duplicati: una copia por día durante la última semana, una por semana durante el último mes y una por mes durante el último año.],
  [Organización de directorios], [Una carpeta por recurso: `H:\Copias\Shared` y `H:\Copias\Oculta`. Las pruebas de restauración van a `H:\Restauraciones`.],
  [Automatización], [Programador propio de Duplicati, con el servicio de Windows para que funcione sin sesión iniciada.],
  [Seguridad], [Copias cifradas con AES-256 y permisos del disco de copias solo para `GRP_Sistemas` y los administradores.],
  [Verificación], [Duplicati comprueba una muestra de ficheros después de cada copia, y hacemos una restauración de prueba.],
  [Supervisión], [Revisión semanal del estado de las copias en la interfaz de Duplicati. La máquina no tiene Internet ni correo, así que no se pueden recibir avisos por email.],
  [Pruebas de restauración], [Una restauración de prueba al terminar la configuración y después una vez al trimestre.],
  [Responsable], [Departamento de Sistemas.],
)

== Disco de copias
Para tener un destino independiente del disco del sistema añadimos un segundo disco virtual a la máquina. Primero apagamos la máquina desde Windows (Inicio > Apagar). Después, en VMware, hacemos clic derecho sobre `srv-gym`, abrimos «Edit virtual machine settings», pulsamos «Add…» y elegimos «Hard Disk», que es la primera pantalla del asistente que se ve a continuación.


#figure(
  image("../assets/copias-seguridad/discos/1.png"),
  caption: [Asistente de VMware para añadir el disco nuevo]
)

En las pantallas siguientes dejamos el tipo de disco que propone VMware (NVMe, igual que el primero), elegimos «Create a new virtual disk» y ponemos una capacidad de 20 GB. Marcamos «Store virtual disk as a single file» y no marcamos «Allocate all disk space now», para que el archivo vaya creciendo según se use y no ocupe los 20 GB desde el principio. Lo llamamos `srv-gym-backup.vmdk` y terminamos con «Finish». Al volver a la ventana de ajustes, la lista de hardware muestra los dos discos: el de 60 GB del sistema y el nuevo de 20 GB.

#figure(
  image("../assets/copias-seguridad/discos/2.png", width: 80%),
  caption: [Hardware de la máquina con los dos discos]
)

Después encendimos la máquina, iniciamos sesión con `admin-gym` y abrimos «Administración de discos» (clic derecho en el botón de Inicio). Al abrirla, Windows detecta el disco nuevo y muestra la ventana «Inicializar disco»: dejamos el estilo de partición GPT y aceptamos. El disco aparece como «No asignado», así que hacemos clic derecho sobre su barra negra, elegimos «Nuevo volumen simple…» y seguimos el asistente: usamos todo el espacio, asignamos la letra `H:`, sistema de archivos NTFS, etiqueta «Copias» y marcamos «Dar formato rápido». En la captura se ve el volumen `Copias (H:)` de unos 20 GB, separado del disco 0, que contiene el sistema, las particiones de Secretaría y la de Datos.

#figure(
  image("../assets/copias-seguridad/adm-de-discos.png", width: 80%),
  caption: [Administración de discos con el disco nuevo]
)

Dentro de `H:` creamos, con clic derecho > Nuevo > Carpeta, las carpetas `Copias` y `Restauraciones`, y dentro de `Copias` las carpetas `Shared` y `Oculta`, una por cada recurso que vamos a copiar. En el panel izquierdo del Explorador se ve el árbol resultante.

#figure(
  image("../assets/copias-seguridad/arbol-carpetas-copia.png"),
  caption: [Arbol de carpetas de copias H:]
)

El disco de copias contiene los datos de todos los departamentos, incluida la carpeta oculta, así que restringimos quién puede entrar. Con clic derecho sobre `H:` > Propiedades > pestaña «Seguridad» > «Editar…» quitamos los grupos «Usuarios autenticados» y «Usuarios». Después, con «Agregar…», escribimos `GRP_Sistemas`, pulsamos «Comprobar nombres» y le damos «Control total». Al terminar solo quedan `SYSTEM`, los administradores y `GRP_Sistemas`.

#figure(
  image("../assets/copias-seguridad/permisos-disco-copias-h.png"),
  caption: [Permisos del disco de copias H:]
)

Para comprobar que la restricción funciona, entramos en «Opciones avanzadas» de la misma ventana de seguridad y abrimos la pestaña «Acceso efectivo». Con «Seleccionar un usuario» elegimos a `Ander`, que es de Secretaría, y pulsamos «Ver acceso efectivo». Todos los permisos aparecen con una cruz roja: Ander no puede ni leer el disco de copias.

#figure(
  image("../assets/copias-seguridad/acceso-efectivo-ander.png"),
  caption: [Acceso efectivo de Ander en H: (sin permisos)]
)

== Actualización de Windows<actualizacion-windows>
Al instalar Duplicati por primera vez en SRV-GYM tuvimos dos problemas: no se podía instalar como servicio y, al instalarlo sin servicio, el icono de la bandeja se cerraba solo. El Visor de eventos registró el fallo de
`Duplicati.GUI.TrayIcon.exe` en el módulo `coreclr.dll`, que forma parte del entorno .NET, con el código de excepción `0xc0000005` (acceso no válido a memoria).

Probamos el mismo programa en un Windows 10 nativo y actualizado, y se instaló como servicio sin problemas. La diferencia más clara era que la máquina virtual se instaló con una imagen de Windows 10 de 2023 y no había recibido ninguna actualización, porque su red es privada y no tiene salida a Internet. Concluimos que lo más probable era que la causa fuera el sistema sin actualizar y decidimos actualizarlo.

#tabla(
  columns: (auto, 1fr, 1fr),
  [*Problema*], [*Causa probable*], [*Solución*],
  [No se instalaba como servicio], [Windows 10 sin actualizaciones desde 2023], [Actualizar Windows y reinstalar],
  [El icono de la bandeja se cerraba solo], [Fallo en `coreclr.dll` (código `0xc0000005`)], [Actualizar Windows y reinstalar],
)
#pagebreak()
Para localizar el error abrimos el Visor de eventos (Windows + X > Visor de eventos) y, en «Registros de Windows» > «Aplicación», buscamos el evento de tipo «Error» generado por Duplicati. Al abrirlo, la pestaña «General» indica el programa que falló, el módulo `coreclr.dll` y el código de excepción.

#figure(
  image("../assets/copias-seguridad/error-duplicati.png", width: 90%),
  caption: [Visor de eventos: error de Duplicati.GUI.TrayIcon.exe en coreclr.dll]
)

Para poder actualizar, añadimos de forma temporal un segundo adaptador de red en modo NAT, que da salida a Internet, y dejamos intacto el adaptador de la red privada. Con la máquina apagada, en «Edit virtual machine settings» pulsamos «Add…», elegimos «Network Adapter» y marcamos la opción «NAT: Used to share the host's IP address», con «Connect at power on» activado.

#figure(
  image("../assets/copias-seguridad/actualizacion/nat-temporal.png", width: 80%),
  caption: [Adaptador de red NAT añadido temporalmente, junto al de VMnet2]
)

Con el adaptador NAT añadido, encendimos la máquina y abrimos Configuración > Actualización y seguridad > Windows Update. Pulsamos «Buscar actualizaciones», instalamos todo lo que apareció y reiniciamos cuando lo pidió, repitiendo la búsqueda hasta que no quedaron actualizaciones pendientes.

#figure(
  image("../assets/copias-seguridad/actualizacion/actualizaciones-completadas.png", width: 80%),
  caption: [Windows Update sin actualizaciones pendientes]
)

Para dejar constancia del resultado abrimos Configuración > Sistema > Acerca de, donde se ven la edición, la versión y la compilación de Windows ya actualizado.

#figure(
  image("../assets/copias-seguridad/actualizacion/version-windows-tras-actualizar.png", width: 80%),
  caption: [Versión de Windows tras actualizar]
)
#pagebreak()
Terminada la actualización apagamos la máquina y, en «Edit virtual machine settings», seleccionamos el adaptador NAT y pulsamos «Remove». Así la máquina vuelve a tener un único adaptador, el de `vmnet2`, y queda aislada en la red 10.1.10.0/24.

#figure(
  image("../assets/copias-seguridad/actualizacion/unico-adaptador-red.png", width: 80%),
  caption: [Máquina con un único adaptador de red (VMnet2) tras quitar el NAT]
)

Una vez actualizada, comprobamos que la red interna seguía funcionando: la dirección IP del servidor seguía siendo 10.1.10.10, había ping con CLI-GYM y se podía entrar en el recurso compartido `Shared`. Para ello, en SRV-GYM abrimos el Símbolo del sistema y ejecutamos `ipconfig` y `ping 10.1.10.20`, y desde CLI-GYM abrimos `\\10.1.10.10\Shared` en el Explorador.

#figure(
  image("../assets/copias-seguridad/prueba-tras-actualizacion/vm1-ipconfig.png", width: 80%),
  caption: [Comprobación de la red tras la actualización (ipconfig y ping a CLI-GYM)]
)

== Instalación de Duplicati
La máquina virtual no tiene Internet, así que descargamos el instalador `.msi` de Duplicati desde su página oficial en nuestro equipo y lo arrastramos a la máquina virtual. Elegimos la versión estable de 64 bits. Al ejecutarlo (doble clic, aceptar la licencia y «Next») marcamos la opción «Install Duplicati as a Windows Service», que hace que el programa funcione en segundo plano desde que arranca Windows, sin necesidad de iniciar sesión.

#figure(
  image("../assets/copias-seguridad/instalador-duplicati.png", width: 80%),
  caption: [Instalador de Duplicati con la opción de instalar como servicio]
)


Para comprobar que el servicio quedó en marcha pulsamos Windows + R, escribimos `services.msc` y buscamos «Duplicati» en la lista: debe aparecer «En ejecución» y con tipo de inicio «Automático».

#figure(
  image("../assets/copias-seguridad/duplicati-service.png", width: 80%),
  caption: [Servicio de Duplicati en ejecución (Servicios de Windows)]
)


#pagebreak()
Tras actualizar la máquina, el instalador se ejecutó sin errores y el servicio quedó en ejecución con inicio automático. El servicio se ejecuta con la cuenta del sistema (SYSTEM), que mantiene control total en `G:\Shared`, en `G:\Oculta` y en el disco de copias `H:`. Por eso puede leer todas las carpetas, incluida `Oculta`, a la que solo acceden Sistemas y los administradores, y escribir las copias aunque el disco `H:` solo permita el acceso a Sistemas y a los administradores. Lo comprobamos con doble clic sobre el servicio, en la pestaña «Iniciar sesión», donde aparece marcada la «Cuenta del sistema local».


#figure(
  image("../assets/copias-seguridad/propiedades-servicio-duplicati.png", width: 80%),
  caption: [Propiedades del servicio de Duplicati: pestaña «Iniciar sesión»]
)

== Configuración de las copias
Creamos una copia por cada recurso, para tener una carpeta de destino por cada uno. Los dos trabajos se crean desde la interfaz de Duplicati con la opción «Add backup» (añadir copia) y se configuran en cinco pasos: nombre y cifrado, origen de los datos, destino, programación y opciones. La interfaz se abre en el navegador de la máquina con la dirección `http://localhost:8200`.

#tabla(
  columns: (auto, auto, auto),
  [*Ajuste*], [*Copia de Shared*], [*Copia de Oculta*],
  [Nombre], [Copia-Shared], [Copia-Oculta],
  [Cifrado], [AES-256 integrado], [AES-256 integrado],
  [Destino], [`H:\Copias\Shared`], [`H:\Copias\Oculta`],
  [Origen], [`G:\Shared`], [`G:\Oculta`],
  [Programación], [Cada día a las 02:00], [Cada día a las 02:30],
  [Retención], [Retención inteligente], [Retención inteligente],
)

Empezamos con «Add backup» en el menú de la izquierda y «Configure a new backup». El primer paso, «General», pide el nombre de la copia (`Copia-Shared`) y el cifrado: elegimos «AES-256 encryption, built in» y escribimos dos veces una contraseña larga. Esa contraseña no se puede recuperar, así que la guardamos en un lugar seguro: sin ella no se puede restaurar nada.

#figure(
  image("../assets/copias-seguridad/config-duplicati/nombre-cifrado-copia.png", width: 80%),
  caption: [Duplicati: nombre y cifrado de la copia]
)


En «Source Data» desplegamos «Este equipo» > «Datos (G:)» y marcamos solo la carpeta `Shared`, con todo su contenido. Si marcáramos más carpetas, la copia incluiría datos que no queremos guardar en ese trabajo.

#figure(
  image("../assets/copias-seguridad/config-duplicati/source.png", width: 80%),
  caption: [Duplicati: origen de los datos (G:\\Shared)]
)
#pagebreak()
En «Destination» elegimos guardar en el sistema de archivos local y escribimos la ruta `H:\Copias\Shared` (se puede escribir a mano o buscar con «Browse path»). Pulsamos «Test connection» y Duplicati confirma que la prueba se ha completado y que el destino está vacío.

#figure(
  image("../assets/copias-seguridad/config-duplicati/destination.png", width: 80%),
  caption: [Duplicati: destino de la copia (H:\\Copias\\Shared)]
)

En «Schedule» dejamos activada la ejecución automática («Automatically run backups»), indicamos la hora de la primera ejecución (02:00), repetición cada día y todos los días de la semana permitidos.

#figure(
  image("../assets/copias-seguridad/config-duplicati/schedule.png", width: 80%),
  caption: [Duplicati: programación de la copia]
)

En el último paso, «Options», elegimos la retención inteligente («Smart backup retention»), dejamos el resto de opciones por defecto y guardamos con «Save». Repetimos todo el proceso para `Copia-Oculta`, con destino `H:\Copias\Oculta`, origen `Oculta` en `G:` y la hora de las 02:30, para que las dos copias no se solapen.
#pagebreak()
== Ejecución y automatización
Ejecutamos la primera copia a mano con el botón «Start» («Run now») de cada copia, primero `Copia-Shared` y después `Copia-Oculta`, para comprobar que funciona. Al terminar, Duplicati muestra la fecha de la última copia correcta y el tamaño de los datos. Después demostramos que la programación funciona: cambiamos la hora del programador a unos minutos después del momento actual, sin tocar nada más, y comprobamos en el historial que la copia se ha lanzado sola. Por último, volvemos a poner la hora
definitiva.

#figure(
  image("../assets/copias-seguridad/ejecucion-y-automatizacion/ejecucion.png", width: 80%),
  caption: [Primera copia ejecutada correctamente (Run now)]
)


En el Explorador, la carpeta `H:\Copias\Shared` contiene ahora ficheros con extensión `.zip.aes`: son los datos, el índice y la lista de la copia, comprimidos y cifrados con AES. No se abren a mano, solo Duplicati puede leerlos y necesita la contraseña.

#figure(
  image("../assets/copias-seguridad/ejecucion-y-automatizacion/archivos-cifrados.png", width: 80%),
  caption: [Contenido de la carpeta de destino H:\\Copias\\Shared]
)
#pagebreak()
Para demostrar la automatización comprobamos primero la hora de Windows. Después creamos un archivo nuevo en `G:\Shared\Sistemas`, para que la copia tuviera algo que guardar, y en `Copia-Shared` > «Edit» > «Schedule» pusimos la hora de la próxima ejecución unos minutos después de la actual. Esperamos sin pulsar nada y la copia arrancó sola: la pantalla principal muestra la fecha y la hora de la última copia.

#figure(
  image("../assets/copias-seguridad/ejecucion-y-automatizacion/copia-automatica.png", width: 80%),
  caption: [Copia lanzada automáticamente por el programador, con fecha y hora]
)

Para confirmarlo abrimos el registro de la copia (menú de la copia > «Show log»), donde aparece la ejecución con su fecha y hora sin que nadie pulsara el botón de inicio.

#figure(
  image("../assets/copias-seguridad/ejecucion-y-automatizacion/log-copia-automatica.png", width: 80%),
  caption: [Logs de la copia lanzada automaticamente]
)

== Restauración de prueba
Una copia solo vale si se puede restaurar. Para comprobarlo, borramos un archivo de prueba de `Sistemas` y lo recuperamos desde Duplicati a la carpeta `H:\Restauraciones`, comprobando que el contenido es el mismo.

#pagebreak()
La prueba se hizo con un archivo de texto, `prueba-restauracion.txt`, creado en `G:\Shared\Sistemas`. Ejecutamos otra vez `Copia-Shared` para que quedara guardado y después lo borramos. En Duplicati abrimos «Restore» en el menú de la izquierda, elegimos `Copia-Shared` y la versión más reciente, y desplegamos `Shared` > `Sistemas` para marcar el archivo borrado.

#figure(
  image("../assets/copias-seguridad/restauracion/source.png", width: 80%),
  caption: [Duplicati: selección de la versión y del archivo a restaurar]
)

En el paso siguiente indicamos dónde restaurar: «Pick location» y la carpeta `H:\Restauraciones`, para no pisar los datos originales. Dejamos activada la restauración de los permisos y, por si el archivo ya existe, la opción de guardar versiones distintas añadiendo la fecha al nombre. Duplicati nos pide la contraseña de cifrado de la copia.

#figure(
  image("../assets/copias-seguridad/restauracion/destination.png", width: 80%),
  caption: [Duplicati: selección de carpeta donde se va a restaurar]
)
#pagebreak()
Al confirmar, Duplicati descarga y descifra los ficheros necesarios. La pantalla de progreso termina con el mensaje «Restore completed».

#figure(
  image("../assets/copias-seguridad/restauracion/progreso-restauracion.png", width: 80%),
  caption: [Duplicati: Muestra del progreso de restauración]
)

Por último abrimos `H:\Restauraciones`, donde está `prueba-restauracion.txt`, y lo abrimos con el Bloc de notas: contiene la misma frase que el original, así que la restauración es correcta.

#figure(
  image("../assets/copias-seguridad/restauracion/archivo-restaurado.png", width: 80%),
  caption: [Archivo restaurado en H:\\Restauraciones, con su contenido correcto]
)
#pagebreak()
== Resumen de las comprobaciones
#tabla(
  columns: (auto, 1fr),
  [*Qué se comprobó*], [*Cómo se comprobó*],
  [El disco de copias existe], [Administración de discos muestra el volumen `Copias (H:)`.],
  [Solo Sistemas puede entrar en el disco de copias], [El acceso efectivo de Ander en `H:` sale sin ningún permiso.],
  [Duplicati funciona sin iniciar sesión], [El servicio está en ejecución, con inicio automático y con la cuenta del sistema.],
  [Las copias se lanzan solas], [El registro de `Copia-Shared` muestra una ejecución a la hora programada sin pulsar «Start».],
  [Las copias se pueden restaurar], [El archivo borrado de `Sistemas` se recupera en `H:\Restauraciones` con el mismo contenido.],
)