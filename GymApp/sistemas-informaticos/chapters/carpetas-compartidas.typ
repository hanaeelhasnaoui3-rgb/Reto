#import "../ayudas.typ": *

= Carpetas compartidas y permisos

== Estructura
Siguiendo el enunciado, creamos en la partición de datos compartidos (G:) la carpeta `Shared`, con una
carpeta por departamento y, dentro de las de Secretaría y Programadores, una carpeta personal por cada
trabajador. La carpeta de Sistemas no tiene carpetas personales, como en el esquema del enunciado. Aparte,
creamos la carpeta `Oculta`, que compartiremos de forma oculta.

```text
G:\Shared
├─ Programadores
│  ├─ Aitor
│  └─ Nerea
├─ Secretaria
│  ├─ Ander
│  └─ Ane
└─ Sistemas

G:\Oculta      (se comparte con el nombre Oculta$ para que no aparezca en la red)
```

== Reglas del enunciado
- Sistemas tiene permisos en todas las carpetas.
- En `Shared` solo Sistemas escribe; el resto, solo lectura.
- En la carpeta de cada departamento, sus trabajadores pueden escribir, pero no borrar lo que ya existe.
- Cada trabajador tiene control total en su carpeta personal y lectura en las demás de su departamento.
- A las carpetas personales de otros departamentos no se accede; a la carpeta del departamento sí, solo lectura.
- A `Sistemas` solo acceden los de Sistemas, con escritura.
- La carpeta `Oculta` no aparece en la red y solo accede Sistemas.
- Cada empleado de secretaría tiene su propia partición, a la que no entran otros trabajadores.

== Preparación del servidor
Antes de compartir nada, dejamos el servidor listo para recibir conexiones. Hay que hacer dos cosas: poner la red en perfil privado y permitir «Compartir archivos e impresoras» en el cortafuegos de Windows.

Como la red de VMware no tiene puerta de enlace, Windows la llama «Red no identificada» y la trata como pública, y en Configuración no deja cambiar su perfil. Lo cambiamos desde la directiva de seguridad local:
abrimos `secpol.msc` (Windows + R), entramos en «Directivas del administrador de listas de redes», hacemos
doble clic en «Red no identificada» y, en la pestaña «Ubicación de red», elegimos el tipo «Privada».

Abrimos la Directiva de seguridad local con Windows + R y `secpol.msc`. En el panel izquierdo entramos en «Directivas del administrador de listas de redes» y, en la lista de la derecha, hicimos doble clic en «Redes no identificadas». En la pestaña «Ubicación de red» marcamos el tipo «Privado» y dejamos los permisos de usuario en «No configurado». La captura muestra la ventana «Propiedades: Redes no identificadas» con esa opción marcada; después pulsamos Aceptar.

#figure(
  image("/assets/carpetas-compartidas/directivas-seguridad-local.png", width: 90%), 
  caption: [Directiva de seguridad local: Red no identificada con ubicación Privada]
)

Después abrimos el cortafuegos desde Panel de control → Sistema y seguridad → Firewall de Windows
Defender, pulsamos «Permitir una aplicación o una característica a través de Firewall de Windows Defender»
y, con «Cambiar la configuración», marcamos la casilla «Privada» de la fila «Compartir archivos e
impresoras». El mismo cambio de ubicación de red se hace también en la máquina cliente (CLI-GYM).

Para el cortafuegos abrimos el Panel de control → Sistema y seguridad → Firewall de Windows Defender → «Permitir una aplicación o una característica a través de Firewall de Windows Defender». Con «Cambiar la configuración» activa, localizamos la fila «Compartir archivos e impresoras». En la captura está marcada la casilla «Privada» y desmarcada la «Pública», es decir, solo se permite el tráfico de compartir archivos en redes privadas.

#figure(
  image("/assets/carpetas-compartidas/compartir-archivos-impresoras.png", width: 90%), 
  caption: [Cortafuegos: Compartir archivos e impresoras permitido en red privada]
)

== Creación de las carpetas
Creamos la estructura con el Explorador de archivos: dentro de la partición G: hacemos clic derecho en una zona vacía y elegimos Nuevo → Carpeta, y le ponemos el nombre. Creamos primero `Shared` y `Oculta` en la raíz de G:, después `Programadores`, `Secretaria` y `Sistemas` dentro de `Shared`, y por último las carpetas
personales dentro de la de su departamento.

La captura muestra el Explorador de archivos en la partición Datos (G:) con el panel izquierdo desplegado. Se ven las carpetas `Oculta` y `Shared` en la raíz, y dentro de `Shared` las carpetas `Programadores` (con `Aitor` y `Nerea`), `Secretaria` (con `Ander` y `Ane`) y `Sistemas`, tal como pide el esquema del enunciado.

#figure(
  image("/assets/carpetas-compartidas/estructura-carpetas.png", width: 90%),
   caption: [Estructura de carpetas creada en el Explorador de archivos]
   
)


== Matriz de permisos
Esta tabla resume qué puede hacer cada grupo en cada carpeta:

#tabla(
  columns: (3cm, auto, 4cm, auto, 1fr),
  [*Carpeta*], [*Sistemas*], [*Su departamento*], [*Otros departamentos*], [*Notas*],
  [`Shared`], [Control total], [Solo lectura], [Solo lectura], [Los empleados solo ven la carpeta raíz, no pueden crear nada en ella.],
  [Carpeta de departamento], [Control total], [Leer y escribir, sin borrar], [Solo lectura], [Se aplica «Escritura» sin «Eliminar».],
  [Carpeta personal], [Control total], [Su dueño: control total. Compañeros: solo lectura], [Sin acceso], [Se corta la herencia de la carpeta del departamento.],
  [`Sistemas`], [Control total], [(es el mismo)], [Sin acceso], [Los empleados no tienen permisos en ella.],
  [`Oculta`], [Control total], [Sin acceso], [Sin acceso], [Compartida como `Oculta$`.],
  [Particiones de Secretaría], [Control total], [Solo su dueño (modificar)], [Sin acceso], [Cada empleada tiene su propia partición.],
)

== Cómo se aplican
Hay dos capas de permisos que se combinan: los del recurso compartido en red («compartir») y los NTFS de las carpetas («seguridad»). Siempre gana la más restrictiva de las dos. En el recurso compartido damos a los empleados el permiso «Cambiar» y a Sistemas el «Control total», y no damos nada al resto. Los permisos NTFS son
los que afinan quién puede qué dentro de cada carpeta.

Los permisos los damos siempre a grupos y no a personas, con una excepción: el control total de cada usuario sobre su carpeta personal.

=== Permisos de seguridad (NTFS)
Los permisos NTFS se asignan desde las Propiedades de cada carpeta, en la pestaña «Seguridad» → «Opciones avanzadas». Allí se puede elegir, además del permiso, a qué se aplica («Solo esta carpeta» o «Esta carpeta, subcarpetas y archivos»), algo imprescindible para cumplir el enunciado. En resumen, esto es lo que se configura en cada carpeta:

#tabla(
  columns: (4cm , auto, auto, 3cm),
  [*Carpeta*], [*Entidad*], [*Permiso*], [*Se aplica a*],
  [`Shared` (sin herencia)], [`GRP_Sistemas`], [Control total], [Esta carpeta, subcarpetas y archivos],
  [`Shared`], [`GRP_Empleados`], [Lectura y ejecución], [Solo esta carpeta],
  [`Shared`], [Sistema y Administradores], [Control total], [Esta carpeta, subcarpetas y archivos (ya estaban)],
  [Carpeta de departamento], [`GRP_Empleados`], [Lectura y ejecución], [Esta carpeta, subcarpetas y archivos],
  [Carpeta de departamento], [Grupo del departamento], [Escritura], [Esta carpeta, subcarpetas y archivos],
  [Carpeta personal (sin herencia)], [El dueño], [Control total], [Esta carpeta, subcarpetas y archivos],
  [Carpeta personal], [Grupo del departamento], [Lectura y ejecución], [Esta carpeta, subcarpetas y archivos],
  [Carpeta personal], [`GRP_Sistemas`, Sistema y Administradores], [Control total], [Esta carpeta, subcarpetas y archivos],
  [`Sistemas`], [Solo lo heredado de `Shared`], [Control total para `GRP_Sistemas`], [Esta carpeta, subcarpetas y archivos],
  [`Oculta` (sin herencia)], [`GRP_Sistemas`, Sistema y Administradores], [Control total], [Esta carpeta, subcarpetas y archivos],
)

Las ideas principales son:

- En `Shared` desactivamos la herencia y quitamos los grupos «Usuarios» y «Usuarios autenticados», que Windows da por defecto a todas las unidades. Dejamos control total a Sistemas y al administrador. A los empleados les damos lectura únicamente sobre la propia carpeta (no sobre lo que contiene), para que vean los departamentos pero no puedan entrar en todos.
- En cada carpeta de departamento damos lectura a todos los empleados, y escritura al grupo del departamento.
  La escritura permite crear archivos y carpetas, pero no incluye eliminar. Así se cumple que los trabajadores puedan escribir pero no borrar lo ya creado.
- En cada carpeta personal cortamos la herencia, para que no llegue la lectura de los demás departamentos.
  Damos control total al dueño y a Sistemas, y lectura al grupo de su departamento.
- La carpeta `Sistemas` hereda de `Shared` y no tiene permisos para los empleados, así que solo entran los de Sistemas.
- La carpeta `Oculta` también se queda solo con Sistemas.

==== Carpeta Shared
Abrimos las Propiedades de `G:\Shared`, pestaña «Seguridad» → «Opciones avanzadas». Pulsamos «Deshabilitar
herencia» y elegimos «Convertir los permisos heredados en permisos explícitos en este objeto». Después quitamos las entradas de «Usuarios» y «Usuarios autenticados», y añadimos `GRP_Sistemas` con control total y `GRP_Empleados` con «Lectura y ejecución» solo en esta carpeta.

Para llegar a esta ventana abrimos las Propiedades de `G:\Shared`, pestaña Seguridad → Opciones avanzadas. Tras deshabilitar la herencia, convertir los permisos en explícitos y quitar «Usuarios» y «Usuarios autenticados», quedan cuatro entradas, todas con «Heredada de: Ninguno». `Administradores`, `SYSTEM` y `GRP_Sistemas` tienen control total sobre la carpeta, sus subcarpetas y archivos. `GRP_Empleados` tiene solo «Lectura y ejecución» y se aplica únicamente a «Solo esta carpeta», de modo que los empleados ven los departamentos pero no pueden crear nada en la raíz.

#figure(
  image("/assets/carpetas-compartidas/permisos-avanzados-shared.png", width: 90%),
   caption: [Permisos avanzados de Shared: herencia desactivada y entradas de Sistemas y Empleados]
   
)

==== Carpetas de departamento
En `Secretaria` y `Programadores` los permisos heredados de `Shared` ya dan control total a Sistemas. Añadimos dos entradas: `GRP_Empleados` con «Lectura y ejecución» y el grupo del departamento con «Escritura», ambas sobre la carpeta, sus subcarpetas y archivos. Elegimos «Escritura» y no «Modificar» porque «Modificar» incluye «Eliminar».


En las opciones avanzadas de `G:\Shared\Secretaria` hay seis entradas. Las que tienen la columna «Heredada de» en `G:\Shared\` (`Administradores`, `SYSTEM`, `GRP_Sistemas` y `admin-gym`) vienen de la carpeta superior y dan control total. Las dos que añadimos nosotros, con «Heredada de: Ninguno», son `GRP_Empleados` con «Lectura y ejecución» y `GRP_Secretaria` con «Escritura», ambas aplicadas a esta carpeta, subcarpetas y archivos.

#figure(
  image("/assets/carpetas-compartidas/config-av-secretaria.png", width: 90%),
   caption: [Permisos avanzados de la carpeta Secretaria]
)


Aquí vemos el detalle de la entrada de `GRP_Secretaria`, que se abre seleccionándola y pulsando Editar (con el enlace «Mostrar permisos avanzados»). Con el tipo «Permitir» aplicado a esta carpeta, subcarpetas y archivos, solo están marcados «Crear archivos / escribir datos», «Crear carpetas / anexar datos», «Escribir atributos» y «Escribir atributos extendidos». Las casillas «Eliminar» y «Eliminar subcarpetas y archivos» están sin marcar, que es lo que impide borrar.

#figure(
  image("/assets/carpetas-compartidas/config-adv-secretaria-sin-eliminar.png", width: 90%),
   caption: [Permisos avanzados de la entrada de GRP_Secretaria: sin Eliminar]
)

==== Carpetas personales
En las cuatro carpetas personales cortamos la herencia, para que no llegue la lectura de los demás departamentos ni la escritura del grupo. Quitamos `GRP_Empleados` y el grupo del departamento, damos control total al dueño y volvemos a dar al grupo del departamento solo «Lectura y ejecución».

#tabla(
  columns: (auto, auto, auto),
  [*Carpeta personal*], [*Dueño (control total)*], [*Grupo del departamento (lectura)*],
  [`Secretaria\Ander`], [`Ander`], [`GRP_Secretaria`],
  [`Secretaria\Ane`], [`Ane`], [`GRP_Secretaria`],
  [`Programadores\Aitor`], [`Aitor`], [`GRP_Programadores`],
  [`Programadores\Nerea`], [`Nerea`], [`GRP_Programadores`],
)

En la carpeta personal `G:\Shared\Secretaria\Ander` la herencia está deshabilitada, y todas las entradas aparecen con «Heredada de: Ninguno». Hay control total para `Administradores`, `SYSTEM`, `GRP_Sistemas`, `admin-gym` y el propio `Ander`, y solo «Lectura y ejecución» para `GRP_Secretaria`. Ya no aparece `GRP_Empleados`, así que ningún otro departamento puede entrar.

#figure(
  image("/assets/carpetas-compartidas/personal/opt-adv-ander.png", width: 90%),
   caption: [Permisos avanzados de la carpeta personal de Ander]
)

La carpeta personal de Ane (`G:\Shared\Secretaria\Ane`) tiene la misma estructura que la de Ander: control total para los administradores, el sistema, `GRP_Sistemas`, `admin-gym` y `Ane`, y lectura y ejecución para `GRP_Secretaria`.

#figure(
  image("/assets/carpetas-compartidas/personal/opt-adv-ane.png", width: 90%),
   caption: [Permisos avanzados de la carpeta personal de Ane]
)

#pagebreak()
La carpeta personal de Aitor (`G:\Shared\Programadores\Aitor`) sigue el mismo esquema: control total para los administradores, el sistema, `GRP_Sistemas`, `admin-gym` y `Aitor`, y lectura y ejecución para `GRP_Programadores`.

#figure(
  image("/assets/carpetas-compartidas/personal/opt-adv-aitor.png", width: 90%),
   caption: [Permisos avanzados de la carpeta personal de Aitor]
)


Y la de Nerea (`G:\Shared\Programadores\Nerea`) igual: control total para ella y para Sistemas y los administradores, y solo lectura y ejecución para `GRP_Programadores`.

#figure(
  image("/assets/carpetas-compartidas/personal/opt-adv-nerea.png", width: 90%),
   caption: [Permisos avanzados de la carpeta personal de Nerea]
)

==== Carpetas Sistemas y Oculta
La carpeta `Sistemas` no necesita cambios: hereda de `Shared` el control total de Sistemas y no tiene ninguna entrada para los empleados. La carpeta `Oculta` está en la raíz de G:, así que hereda los permisos por defecto de la unidad. Cortamos la herencia, quitamos «Usuarios» y «Usuarios autenticados» y damos control total solo a `GRP_Sistemas`.

La carpeta `G:\Oculta` está en la raíz de la partición, así que tuvimos que deshabilitar la herencia y quitar «Usuarios» y «Usuarios autenticados». La captura muestra que solo quedan tres entradas, con control total sobre la carpeta, subcarpetas y archivos: `Administradores`, `SYSTEM` y `GRP_Sistemas`. Ningún empleado tiene permisos.

#figure(
  image("/assets/carpetas-compartidas/personal/opt-adv-oculta.png", width: 90%),
   caption: [Permisos avanzados de la carpeta Oculta: solo Sistemas, Administradores y Sistema]
)

=== Comprobación con «Acceso efectivo»
Para comprobar los permisos sin cambiar de usuario, usamos la pestaña «Acceso efectivo» de la ventana de opciones avanzadas. Seleccionamos un usuario y Windows muestra qué puede hacer realmente en esa carpeta, sumando todos sus grupos. En `Secretaria`, Ander puede crear archivos y carpetas, pero «Eliminar» aparece sin marcar.


Para comprobar los permisos sin cambiar de usuario, abrimos las opciones avanzadas de `G:\Shared\Secretaria`, pestaña «Acceso efectivo», pulsamos «Seleccionar un usuario», elegimos `Ander` y «Ver acceso efectivo». La captura muestra que Ander puede atravesar la carpeta, leer, crear archivos y carpetas y escribir atributos. En cambio, «Eliminar», «Eliminar subcarpetas y archivos», «Cambiar permisos» y «Tomar posesión» aparecen con una cruz roja, igual que «Control total».

#figure(
  image("/assets/carpetas-compartidas/personal/acceso-efectivo-ander.png", width: 78%),
   caption: [Acceso efectivo de Ander en la carpeta Secretaria: puede crear, no puede eliminar]
)


Repetimos la comprobación con Ander sobre la carpeta personal `G:\Shared\Programadores\Aitor`. Todos los permisos aparecen con una cruz roja: Ander no tiene ningún acceso a la carpeta de un compañero de otro departamento.

#figure(
  image("/assets/carpetas-compartidas/personal/acc-efec-ander-en-aitor.png", width: 90%),
   caption: [Acceso efectivo de Ander en la carpeta G:\\Shared\\Programadores\\Aitor: no tiene permisos]
)


Como contraste, el acceso efectivo de Aitor sobre su propia carpeta muestra todos los permisos con tic verde, incluido el control total. Así se comprueba que cada trabajador tiene control total en su carpeta personal.

#figure(
  image("/assets/carpetas-compartidas/personal/acc-efec-aitor-en-aitor.png", width: 90%),
   caption: [Acceso efectivo de Aitor en la carpeta G:\\Shared\\Programadores\\Aitor: Tiene todos los permisos]
)


== Particiones de Secretaría
El enunciado pide que cada empleado de secretaría tenga su propia partición para que no entren otros trabajadores. Ya creamos las particiones E: (Ander) y F: (Ane) durante la instalación. Ahora les quitamos los permisos generales («Usuarios» y «Usuarios autenticados») y damos acceso solo a su dueño, con permiso de modificar, y a Sistemas, con control total.

#tabla(
  columns: (auto, auto, auto),
  [*Partición*], [*Dueño (modificar)*], [*Sistemas (control total)*],
  [`E:`], [`Ander`], [`GRP_Sistemas`],
  [`F:`], [`Ane`], [`GRP_Sistemas`],
)

Para comprobarlo usamos otra vez «Acceso efectivo»: Ane no tiene ningún permiso en `E:`, y Ander sí.

Para cada partición abrimos Propiedades → Seguridad → Opciones avanzadas. La captura es de la partición `E:` (Secretario-Ander), cuyo propietario es `SYSTEM`. Tras quitar «Usuarios» y «Usuarios autenticados», quedan cuatro entradas: `Ander` con «Modificar», y `SYSTEM`, `GRP_Sistemas` y `Administradores` con control total, todas aplicadas a esta carpeta, subcarpetas y archivos.

#figure(
  image("/assets/carpetas-compartidas/particiones/particion-permisos-ander.png", width: 90%),
   caption: [Permisos de la partición E]
)

En la pestaña «Acceso efectivo» de la partición `E:` seleccionamos a Ane. Todos los permisos aparecen con cruz roja: Ane no puede hacer nada en la partición de Ander.

#figure(
  image("/assets/carpetas-compartidas/particiones/particion-e-acc-efec-ane.png", width: 90%),
   caption: [Acceso efectivo de Ane en la partición E]
)

Con Ander, en cambio, casi todos los permisos aparecen con tic verde: puede leer, crear y eliminar archivos. Solo faltan el control total, «Eliminar subcarpetas y archivos», «Cambiar permisos» y «Tomar posesión», lo que corresponde al permiso «Modificar».

#figure(
  image("/assets/carpetas-compartidas/particiones/particion-e-acc-efec-ander.png", width: 90%),
   caption: [Acceso efectivo de Ander en la partición E]
)

Además hicimos una prueba real. En SRV-GYM iniciamos sesión como Ane y, en «Este equipo», intentamos abrir la partición de Ander (`E:`). Windows muestra el mensaje «Ubicación no disponible. No se puede obtener acceso a E:\. Acceso denegado», que confirma que la partición está protegida.

#figure(
  image("/assets/carpetas-compartidas/particiones/error-permiso-ane.png", width: 90%),
   caption: [Prueba real, acceso de Ane en la partición E]
)

#pagebreak()
== Recursos compartidos
Compartimos `Shared` para todos los empleados y `Oculta$` solo para Sistemas. El símbolo `$` al final del nombre hace que el recurso no aparezca cuando se explora la red, aunque se puede abrir escribiendo su ruta.
Estos son los permisos de la capa de compartir:

#tabla(
  columns: (auto, auto, auto, 1fr),
  [*Recurso*], [*Grupo*], [*Permiso*], [*Motivo*],
  [`Shared`], [`GRP_Empleados`], [Cambiar], [Permite leer y escribir; los límites los pone NTFS (los empleados solo leen la raíz y escriben sin borrar en su departamento).],
  [`Shared`], [`GRP_Sistemas`], [Control total], [Sistemas tiene permisos en todas las carpetas.],
  [`Oculta$`], [`GRP_Sistemas`], [Control total], [Solo el departamento de Sistemas accede.],
)

Para compartir una carpeta abrimos sus Propiedades, pestaña «Compartir» → «Uso compartido avanzado». Marcamos «Compartir esta carpeta», escribimos el nombre del recurso y en «Permisos» quitamos el grupo «Todos», que Windows pone por defecto con permiso de lectura, y añadimos los grupos de la tabla.

Para compartir `Shared` abrimos sus Propiedades → pestaña Compartir → «Uso compartido avanzado», marcamos «Compartir esta carpeta» y dejamos el nombre `Shared`. Con el botón «Permisos» quitamos el grupo «Todos» y añadimos `GRP_Sistemas` y `GRP_Empleados`. La captura muestra `GRP_Sistemas` seleccionado, con «Control total», «Cambiar» y «Leer» en «Permitir».

#figure(
  image("/assets/carpetas-compartidas/recursos-compartidos/recursos-compartidos-grp-sistemas.png", width: 90%),
   caption: [Permisos del recurso compartido Shared]
)

#pagebreak()
Con `GRP_Empleados` seleccionado en la misma ventana, solo están marcados «Cambiar» y «Leer» en «Permitir»; «Control total» queda sin marcar. Así los empleados pueden leer y escribir a través de la red, y los límites los ponen los permisos NTFS.

#figure(
  image("/assets/carpetas-compartidas/recursos-compartidos/recursos-compartidos-grp-empleados.png", width: 90%),
   caption: [Permisos del recurso compartido Shared]
)


Para `Oculta` repetimos el procedimiento, pero con el nombre del recurso `Oculta$`, con el símbolo del dólar al final, que lo oculta de la red. En «Permisos» quitamos «Todos» y dejamos solo `GRP_Sistemas`, con «Control total», «Cambiar» y «Leer» permitidos, como se ve en la captura.

#figure(
  image("/assets/carpetas-compartidas/recursos-compartidos/recursos-compartidos-oculta.png", width: 90%),
   caption: [Permisos del recurso compartido Oculta\$]
)

#pagebreak()
Para verificar los recursos creados abrimos Administración de equipos → Herramientas del sistema → Carpetas compartidas → Recursos compartidos. En la lista aparecen `Shared` y `Oculta$`, cada uno con su ruta en `G:`, junto a los recursos administrativos de Windows (`ADMIN$`, `C$`, `IPC$` y otros).

#figure(
  image("/assets/carpetas-compartidas/recursos-compartidos/recursos-compartidos-adm-de-equipos.png", width: 90%),
   caption: [Recursos compartidos creados (Administración de equipos → Carpetas compartidas)]
)

== Pruebas de permisos
Probamos los permisos desde la VM 2 (CLI-GYM), por la red, conectándonos con las credenciales de cada usuario. Usamos la IP del servidor porque en la red no hay DNS. Desde el Explorador elegimos «Conectar a unidad de red», escribimos `\\10.1.10.10\Shared`, marcamos «Conectar con otras credenciales» e indicamos el usuario del servidor, por ejemplo `SRV-GYM\Ander`. Así queda disponible como unidad `Z:`.

Antes de cambiar de usuario hay que desconectar la unidad de red, porque Windows no deja usar dos usuarios distintos contra el mismo servidor a la vez. Para crear archivos copiamos y pegamos un archivo de texto preparado en el escritorio, porque con «Nuevo documento» el Explorador intenta cambiarle el nombre y renombrar también requiere permiso de borrado.

#tabla(
  columns: (8mm, auto, auto, auto, auto, auto),
  [Nº], [*Usuario*], [*Acción*], [*Resultado esperado*], [*Resultado real*], [*Captura*],
  [1], [Ander], [Listar `Z:\` (carpeta Shared)], [Permitido], [Permitido], [@Prueba-1],
  [2],[Ander], [Crear un archivo en `Z:\` (raíz de Shared)], [Denegado], [Denegado], [@Prueba-2],
  [3],[Ander], [Crear un archivo en `Z:\Secretaria`], [Permitido], [Permitido], [@Prueba-3],
  [4],[Ander], [Borrar ese archivo], [Denegado], [Denegado], [@Prueba-4],
  [5],[Ander], [Listar `Z:\Secretaria\Ane`], [Permitido (lectura)], [Permitido (lectura)], [@Prueba-5],
  [6],[Ander], [Crear un archivo en `Z:\Secretaria\Ane`], [Denegado], [Denegado], [@Prueba-6],
  [7],[Ander], [Crear y borrar un archivo en `Z:\Secretaria\Ander`], [Permitido], [Permitido], [@Prueba-7],
  [8],[Ander], [Listar `Z:\Programadores` (carpeta del departamento)], [Permitido (lectura)], [Permitido (lectura)], [@Prueba-8],
  [9],[Ander], [Crear un archivo en `Z:\Programadores`], [Denegado], [Denegado], [@Prueba-9],
  [10],[Ander], [#text()[Entrar en Z:\\Programadores\\Aitor]], [Denegado], [Denegado], [@Prueba-10],
  [11],[Ander], [Entrar en `Z:\Sistemas`], [Denegado], [Denegado], [@Prueba-11],
  [12],[Ander], [#text()[Ver la lista de recursos de `\\10.1.10.10` y abrir `\\10.1.10.10\\Oculta$`]], [No aparece y acceso denegado], [No aparece y acceso denegado], [@Prueba-12],
  [13],[Miren], [#text()[Crear y borrar archivos en `Shared`, `Secretaria`, Programadores\\Aitor y `Sistemas`]], [Permitido], [Permitido], [@Prueba-13],
  [14],[Miren], [#text()[Abrir `\\10.1.10.10\\Oculta$` y crear un archivo]], [Permitido], [Permitido], [@Prueba-14],
)

Para las pruebas desde CLI-GYM, con la unidad `Z:` conectada como Ander (`SRV-GYM\Ander`), abrimos `Z:`. La captura muestra el contenido de `Shared`: las carpetas `Programadores`, `Secretaria` y `Sistemas`.

#figure(
  image("/assets/carpetas-compartidas/pruebas/ander/1.png", width: 88%),
  caption: [Prueba 1: Ander lista Shared],
)<Prueba-1>

Intentamos pegar un archivo de texto en la raíz de `Z:`. Windows muestra el aviso «Acceso a la carpeta de destino denegado» («Necesitas permisos para realizar esta acción»), porque los empleados solo tienen lectura en `Shared`.

#figure(
  image("/assets/carpetas-compartidas/pruebas/ander/2.png", width: 90%),
  caption: [Prueba 2: Ander no puede crear archivos en la raíz],
)<Prueba-2>

Pegamos el mismo archivo dentro de `Secretaria`. Se crea sin errores y aparece en la lista junto a las carpetas `Ander` y `Ane`, porque `GRP_Secretaria` tiene permiso de escritura en su carpeta de departamento.

#figure(
  image("/assets/carpetas-compartidas/pruebas/ander/3.png", width: 90%),
  caption: [Prueba 3: Ander crea un archivo en secretaria],
)<Prueba-3>
#pagebreak()
Al seleccionar ese archivo y pulsar Supr, Windows muestra «Acceso denegado al archivo» y pide permisos de `SRV-GYM\Ander` para hacer cambios. Ander puede crear, pero no borrar.

#figure(
  image("/assets/carpetas-compartidas/pruebas/ander/4.png", width: 90%),
  caption: [Prueba 4: Ander no puede borrar  archivo creado en Secretaria],
)<Prueba-4>

Abrimos `Secretaria\Ane`. La carpeta se abre y muestra el mensaje de carpeta vacía, así que Ander tiene permiso de lectura en la carpeta de su compañera.

#figure(
  image("/assets/carpetas-compartidas/pruebas/ander/5.png", width: 90%),
  caption: [Prueba 5: Ander lee la carpeta de Ane],
)<Prueba-5>

#pagebreak()
Intentamos pegar un archivo dentro de la carpeta de Ane. Aparece el aviso «Acceso a la carpeta de destino denegado», porque Ander solo tiene lectura ahí.

#figure(
  image("/assets/carpetas-compartidas/pruebas/ander/6.png", width: 90%),
  caption: [Prueba 6: Ander no puede crear un archivo en carpeta de Ane],
)<Prueba-6>

En su propia carpeta `Secretaria\Ander`, Ander pega un archivo y lo borra. La captura muestra el cuadro de confirmación para eliminar el archivo de forma permanente, sin errores de permisos, porque tiene control total.

#figure(
  image("/assets/carpetas-compartidas/pruebas/ander/7.png", width: 90%),
  caption: [Prueba 7: Ander crea y borra archivos en su carpeta personal],
)<Prueba-7>

#pagebreak()
Abrimos `Programadores` (la carpeta del departamento). Ander ve las carpetas `Aitor` y `Nerea`, así que tiene lectura en los demás departamentos.

#figure(
  image("/assets/carpetas-compartidas/pruebas/ander/8.png", width: 90%),
  caption: [Prueba 8: Ander lee carpeta Programadores],
)<Prueba-8>

Al intentar pegar un archivo en `Programadores`, Windows deniega el acceso a la carpeta de destino: Ander solo tiene lectura.

#figure(
  image("/assets/carpetas-compartidas/pruebas/ander/9.png", width: 90%),
  caption: [Prueba 9: Ander no puede escribir en la capreta Programadores],
)<Prueba-9>
#pagebreak()
Al hacer doble clic en `Programadores\Aitor`, aparece un «Error de red»: Windows no puede obtener acceso a `\\10.1.10.10\Shared\Programadores\Aitor` porque no se tienen permisos.

#figure(
  image("/assets/carpetas-compartidas/pruebas/ander/10.png", width: 90%),
  caption: [Prueba 10: Ander no puede entrar en la carpeta de Aitor],
)<Prueba-10>

Lo mismo ocurre al abrir `Z:\Sistemas`: el «Error de red» indica que no se tiene permiso para acceder a la carpeta del departamento de Sistemas.

#figure(
  image("/assets/carpetas-compartidas/pruebas/ander/11.png", width: 90%),
  caption: [Prueba 11: Ander no puede entrar en la carpeta de Sistemas],
)<Prueba-11>

#pagebreak()
En la barra de direcciones escribimos `\\10.1.10.10`. La lista de recursos solo muestra `Shared`, y `Oculta$` no aparece. Al escribir directamente la ruta `\\10.1.10.10\Oculta$`, Windows responde con otro error de acceso denegado.

#figure(
  image("/assets/carpetas-compartidas/pruebas/ander/12.png", width: 90%),
  caption: [Prueba 12: Ander no puede entrar en la carpeta Oculta\$],
)<Prueba-12>

Cambiamos a Miren (`SRV-GYM\Miren`), del departamento de Sistemas. Puede crear archivos en la raíz de `Shared` y en las carpetas `Secretaria`, `Programadores\Aitor` y `Sistemas`, y también borrarlos, sin ningún error. La captura muestra el resultado en `Z:`.

#figure(
  image("/assets/carpetas-compartidas/pruebas/miren/1.png", width: 90%),
  caption: [Prueba 13: Miren escribe y borra en todas las carpetas],
)<Prueba-13>

#pagebreak()
Por último, Miren abre `\\10.1.10.10\Oculta$` y crea un archivo en ella. La carpeta se abre y el archivo aparece en la lista, lo que confirma que solo Sistemas accede a esta carpeta.

#figure(
  image("/assets/carpetas-compartidas/pruebas/miren/2.png", width: 90%),
  caption: [Prueba 14: Miren accede a Oculta\$ y crea un archivo],
)<Prueba-14>



