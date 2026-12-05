#import "../ayudas.typ": *
 
= Seguridad

El enunciado pide reforzar la protección de las cuentas de usuario y mantener un registro de los accesos a la información compartida. Lo hicimos en dos partes: configuramos las directivas de contraseñas y de bloqueo de cuentas de Windows, y configuramos la auditoría de la carpeta compartida `Programadores`.

== Directivas de contraseñas
Las configuramos en la Directiva de seguridad local de Windows (Configuración de seguridad → Directivas de cuenta → Directiva de contraseñas). Estos son los valores elegidos y por qué:

#tabla(
  columns: (1fr, auto, 2fr),
  [*Directiva*], [*Valor*], [*Justificación*],
  [Longitud mínima de la contraseña], [12 caracteres], [Cuanto más larga es una contraseña, más difícil es adivinarla por fuerza bruta. Doce caracteres son un mínimo razonable para un equipo con datos de empleados y no es difícil de recordar si se usa una frase.],
  [Requisitos de complejidad], [Habilitada], [Obliga a mezclar mayúsculas, minúsculas, números o símbolos, y a no incluir el nombre de usuario. Evita contraseñas fáciles como «gimnasio123».],
  [Vigencia máxima de la contraseña], [90 días], [Limita el tiempo que sirve una contraseña robada sin que el cambio sea tan frecuente que los usuarios acaben apuntándola. Cada trimestre es un equilibrio habitual.],
  [Historial de contraseñas], [5 contraseñas], [Impide volver a usar las últimas cinco, de modo que los usuarios no alternen siempre entre dos o tres contraseñas.],
)

La vigencia mínima de la contraseña la dejamos como estaba (0 días), para poder comprobar el historial sin esperar.

Abrimos la Directiva de seguridad local (Windows + R y `secpol.msc`) y, en el panel izquierdo, entramos en Configuración de seguridad → Directivas de cuenta → Directiva de contraseñas. Hicimos doble clic en cada directiva, escribimos el valor y pulsamos Aplicar y Aceptar. En la captura se ve el resultado final: historial de 5 contraseñas recordadas, requisitos de complejidad habilitados, longitud mínima de 12 caracteres, vigencia máxima de 90 días y vigencia mínima de 0 días. El almacenamiento con cifrado reversible sigue deshabilitado, que es el valor por defecto.

#figure(
  image("/assets/seguridad/directiva-contrasenas.png", width: 67%),
  caption: [Directiva de contraseñas configurada en la Directiva de seguridad local]
)

== Bloqueo de cuentas
Las configuramos en la misma herramienta, en Directivas de cuenta → Directiva de bloqueo de cuenta:

#tabla(
  columns: (1fr, auto, 2fr),
  [*Directiva*], [*Valor*], [*Justificación*],
  [Umbral de bloqueos de cuenta], [5 intentos fallidos], [Con menos intentos se bloquearía a usuarios que solo se equivocan al teclear. Con muchos más, un atacante podría probar demasiadas contraseñas. Cinco es un equilibrio habitual.],
  [Duración del bloqueo de cuenta], [15 minutos], [Frena los ataques automáticos sin dejar al usuario legítimo sin acceso durante demasiado tiempo. Además el administrador puede desbloquear antes.],
  [Restablecer el recuento de bloqueos después de], [15 minutos], [Los intentos fallidos aislados dejan de contar pasado ese tiempo. No puede ser mayor que la duración del bloqueo.],
)

En la misma herramienta abrimos Directiva de bloqueo de cuenta. Primero pusimos el umbral en 5 intentos; Windows propone entonces dejar las otras dos directivas en 30 minutos, y después las cambiamos a 15 minutos (la duración del bloqueo y el restablecimiento del recuento, que no puede ser mayor que la duración). La captura muestra los tres valores: duración del bloqueo de 15 minutos, restablecer el bloqueo de cuenta después de 15 minutos y umbral de 5 intentos de inicio de sesión no válidos.

#figure(
  image("/assets/seguridad/directiva-bloqueo-cuenta.png", width: 90%),
  caption: [Directiva de bloqueo de cuenta configurada]
)
#pagebreak()
== Comprobación de las directivas
Para demostrar que las directivas funcionan hicimos las siguientes pruebas, con el usuario Ander:

#tabla(
  columns: (auto, auto, auto, auto, auto),
  [*N.º*], [*Prueba*], [*Resultado esperado*], [*Resultado real*], [*Captura*],
  [1], [Establecer a Ander una contraseña de 8 caracteres (`Ab1!cdef`)], [Rechazada por longitud], [Rechazada por longitud], [@prueba-directiva-1],
  [2], [Establecer una contraseña larga sin mayúsculas, números ni símbolos (`contrasenalarguisima`)], [Rechazada por complejidad], [Rechazada por complejidad], [@prueba-directiva-2],
  [3], [Establecer una contraseña válida (`Gym-Nueva2026!`)], [Aceptada], [Aceptada], [@prueba-directiva-3],
  [4], [Que Ander cambie su contraseña a una de las anteriores], [Rechazada por historial], [Rechazada por historial], [@prueba-directiva-4],
  [5], [Consultar cuándo caduca la contraseña de Ander], [Caduca 90 días después del último cambio], [Caduca 90 días después del último cambio], [@prueba-directiva-5],
  [6], [Introducir 5 contraseñas incorrectas de Ander en el inicio de sesión], [Cuenta bloqueada], [Cuenta bloqueada], [@prueba-directiva-6],
  [7], [Comprobar el estado de la cuenta y desbloquearla], [Aparece como bloqueada y se puede desbloquear], [Aparece como bloqueada y se puede desbloquear], [@prueba-directiva-7],
)

Para la prueba 1 abrimos Administración de equipos → Usuarios y grupos locales → Usuarios, hicimos clic derecho en Ander y elegimos «Establecer contraseña…». Escribimos `Ab1!cdef`, que tiene solo 8 caracteres. Windows la rechaza con el aviso «La contraseña no cumple con los requisitos de la directiva de contraseñas», que se ve en la captura sobre la ventana «Establecer contraseña para Ander». Es el comportamiento esperado, porque el mínimo configurado es de 12 caracteres.

#figure(
  image("/assets/seguridad/prueba-directiva/1.png", width: 90%),
  caption: [Prueba 1: contraseña corta rechazada]
)<prueba-directiva-1>

En la prueba 2 repetimos el mismo procedimiento con `contrasenalarguisima`. Esta contraseña sí supera los 12 caracteres, pero solo tiene minúsculas, así que el motivo del rechazo es la complejidad. Windows muestra el mismo aviso que antes, porque no indica cuál de los requisitos falla (longitud, complejidad o historial).

#figure(
  image("/assets/seguridad/prueba-directiva/2.png", width: 90%),
  caption: [Prueba 2: contraseña sin complejidad rechazada]
)<prueba-directiva-2>


En la prueba 3 establecimos la contraseña `Gym-Nueva2026!`, que tiene más de 12 caracteres y mezcla mayúsculas, minúsculas, números y un símbolo. Esta vez Windows la acepta y muestra el mensaje «Se ha cambiado la contraseña», visible en la captura. Esta pasa a ser la contraseña de Ander para las pruebas siguientes.

#figure(
  image("/assets/seguridad/prueba-directiva/3.png", width: 90%),
  caption: [Prueba 3: contraseña válida aceptada]
)<prueba-directiva-3>


Para comprobar el historial cerramos la sesión de admin-gym e iniciamos sesión como Ander. Pulsamos Ctrl + Alt + Supr (en VMware, menú VM → Send Ctrl+Alt+Del), elegimos «Cambiar una contraseña» y escribimos como nueva una contraseña que Ander ya había usado. La pantalla muestra «Cambiar una contraseña» y un mensaje que indica que no se puede actualizar porque el valor no cumple los requisitos de longitud, complejidad o historial, lo que demuestra que el historial de 5 contraseñas funciona.

#figure(
  image("/assets/seguridad/prueba-directiva/4.png", width: 90%),
  caption: [Prueba 4: contraseña repetida rechazada por el historial]
)<prueba-directiva-4>


Para consultar la caducidad abrimos un símbolo del sistema (Windows + R, `cmd`) y ejecutamos `net user Ander`. En la captura, «Último cambio de contraseña» es el 25/10/2026 a la 1:27:35 y «La contraseña expira» es el 23/01/2027 a la misma hora, es decir, 90 días después, igual que la vigencia máxima configurada. La línea «La cuenta expira: Nunca» se refiere a la cuenta y no a la contraseña. También se ve que Ander pertenece a `GRP_Secretaria` y `GRP_Empleados`.

#figure(
  image("/assets/seguridad/prueba-directiva/5.png", width: 90%),
  caption: [Prueba 5: fecha de caducidad de la contraseña de Ander]
)<prueba-directiva-5>

#pagebreak()
Para probar el bloqueo cerramos la sesión y, en la pantalla de inicio de sesión, escribimos 5 veces seguidas una contraseña incorrecta para Ander. Al llegar al umbral, Windows muestra el mensaje «La cuenta a que se hace referencia está bloqueada y no se puede utilizar», que es lo que se ve en la captura. Usamos una cuenta normal y no la de administrador, para no bloquearnos nosotros mismos.

#figure(
  image("/assets/seguridad/prueba-directiva/6.png", width: 90%),
  caption: [Prueba 6: mensaje de cuenta bloqueada en el inicio de sesión]
)<prueba-directiva-6>


Para ver el estado de la cuenta iniciamos sesión con admin-gym, abrimos Administración de equipos → Usuarios y grupos locales → Usuarios y entramos en las propiedades de Ander. En la pestaña General está marcada la casilla «La cuenta está bloqueada», como muestra la captura. Para desbloquear la cuenta sin esperar los 15 minutos basta con desmarcar esa casilla y pulsar Aceptar.

#figure(
  image("/assets/seguridad/prueba-directiva/7.png", width: 90%),
  caption: [Prueba 7: propiedades de Ander con la cuenta bloqueada]
)<prueba-directiva-7>

#pagebreak()
== Auditoría de la carpeta Programadores
Se registran los accesos por red a la carpeta `Programadores` (que está dentro del recurso compartido `Shared`), tanto los permitidos como los denegados. Para ello hay que hacer dos cosas: activar las directivas de auditoría
del sistema, y indicar en la carpeta qué accesos queremos registrar.

=== Directivas de auditoría
Activamos, en la Directiva de seguridad local, cuatro directivas de auditoría avanzada de la categoría Acceso a objetos, con registro de los éxitos y de los errores:

#tabla(
  columns: (1fr, auto, 2fr),
  [*Directiva*], [*Registro*], [*Qué permite registrar*],
  [Auditar sistema de archivos], [Éxito y error], [Los accesos a los archivos y carpetas que tengan reglas de auditoría (aquí, `Programadores`).],
  [Auditar recurso compartido de archivos], [Éxito y error], [Cuando alguien accede a un recurso compartido por la red: usuario y dirección IP de origen.],
  [Auditar recurso compartido de archivos detallado], [Éxito y error], [Cada archivo o carpeta al que se accede por la red y si pasó la comprobación de la capa de compartir.],
  [Auditar manipulación de identificadores], [Éxito y error], [Las solicitudes de acceso a un archivo o carpeta (evento 4656), incluidas las denegadas por los permisos NTFS.],
)

En la Directiva de seguridad local entramos en Configuración de directiva de auditoría avanzada → Directivas de auditoría del sistema → Acceso a objetos. En cada una de las cuatro directivas hicimos doble clic, marcamos «Configurar los siguientes eventos de auditoría» y activamos las casillas «Correcto» y «Error». La captura muestra las cuatro con «Aciertos y errores»: auditar recurso compartido de archivos detallado, auditar recurso compartido de archivos, auditar sistema de archivos y auditar manipulación de identificadores. El resto de subcategorías siguen «No configurada».

#figure(
  image("/assets/seguridad/directivas-auditoria-avanzada.png", width: 90%),
  caption: [Directivas de auditoría avanzada de Acceso a objetos configuradas],
)
#pagebreak()
=== Auditoría en la carpeta
En las propiedades de la carpeta `G:\Shared\Programadores`, pestaña Seguridad, Opciones avanzadas, pestaña
Auditoría, añadimos una regla para el grupo «Todos» con tipo «Todos» (éxito y error), permisos «Control total» y
aplicada a «Esta carpeta, subcarpetas y archivos». Usamos «Todos» para registrar tanto a los usuarios con
permiso como a los que intentan entrar sin autorización.


La captura muestra la ventana «Configuración de seguridad avanzada para Programadores» (ruta `G:\Shared\Programadores`), en la pestaña Auditoría. Hay una sola entrada: tipo «Todo» (éxito y error), entidad de seguridad «Todos», acceso «Control total» y aplicada a «Esta carpeta, subcarpetas y archivos». Para llegar hasta ella entramos en Propiedades → Seguridad → Opciones avanzadas → Auditoría y pulsamos Agregar.

#figure(
  image("/assets/seguridad/reglas-audit-programadores.png", width: 90%),
  caption: [Regla de auditoría de la carpeta Programadores],
)

=== Pruebas de acceso por la red
Desde la VM 2 (CLI-GYM) nos conectamos por la red a `\\10.1.10.10\Shared` con tres usuarios que tienen permisos distintos y probamos operaciones sobre `Programadores`. Anotamos la hora de cada prueba para poder localizarla luego en el registro de eventos.

#tabla(
  columns: (auto, auto, 1fr, auto, auto, auto),
  [*Hora*], [*Usuario*], [*Acción en `Programadores`*], [*Esperado*], [*Real*], [*Captura*],
  [09:58], [Aitor], [Crear el archivo `prueba-aitor.txt` en `Programadores\Aitor`], [Permitido], [Permitido], [@prueba-acc-red-1],
  [09:59], [Aitor], [Crear el archivo `prueba-dep.txt` en `Programadores`], [Permitido], [Permitido], [@prueba-acc-red-2],
  [10:00], [Aitor], [Intentar borrar `prueba-dep.txt`], [Denegado], [Denegado], [@prueba-acc-red-3],
  [10:02], [Ander], [Abrir `Programadores` y ver su contenido], [Permitido (lectura)], [Permitido (lectura)], [@prueba-acc-red-4],
  [10:03], [Ander], [Intentar crear un archivo en `Programadores`], [Denegado], [Denegado], [@prueba-acc-red-5],
  [10:04], [Ander], [Intentar abrir `Programadores\Aitor`], [Denegado], [Denegado], [@prueba-acc-red-6],
  [10:07], [Miren], [Crear y borrar un archivo en `Programadores\Aitor`], [Permitido], [Permitido], [@prueba-acc-red-7],
)


Para cada usuario, desde CLI-GYM abrimos «Conectar a unidad de red», escribimos `\\10.1.10.10\Shared`, marcamos «Conectar con otras credenciales» e indicamos el usuario del servidor (por ejemplo `SRV-GYM\Aitor`). Así queda la unidad `Z:`, y la hora de cada prueba se lee en el reloj de la barra de tareas. En la primera prueba, Aitor copia un archivo de texto desde el escritorio a `Programadores\Aitor`. La captura muestra la ruta `Shared (\\10.1.10.10) (Z:) › Programadores › Aitor` con el archivo `prueba-aitor.txt` creado, a las 9:58.

#figure(
  image("/assets/seguridad/pruebas-acceso-red/1.png", width: 90%),
  caption: [Aitor crear archivo en Programadores\\Aitor],
)<prueba-acc-red-1>

#pagebreak()
Después Aitor crea otro archivo, `prueba-dep.txt`, directamente en la carpeta del departamento `Programadores`. La captura, tomada a las 9:59, muestra en esa carpeta las subcarpetas `Aitor` y `Nerea` y el archivo nuevo. Se permite porque el grupo `GRP_Programadores` tiene el permiso «Escritura» en esa carpeta.

#figure(
  image("/assets/seguridad/pruebas-acceso-red/2.png", width: 90%),
  caption: [Aitor crear archivo prueba-dep.txt en Programadores],
)<prueba-acc-red-2>


A las 10:00 Aitor intenta borrar `prueba-dep.txt` y Windows lo impide con el cuadro «Acceso denegado al archivo», que dice que se requieren permisos de `SRV-GYM\Aitor` para hacer cambios en el archivo. Esto confirma que el grupo puede crear pero no borrar, como pide el enunciado.

#figure(
  image("/assets/seguridad/pruebas-acceso-red/3.png", width: 90%),
  caption: [Aitor intenta borrar prueba-dep.txt],
)<prueba-acc-red-3>

#pagebreak()
Después cerramos la conexión de Aitor y nos conectamos como Ander (`SRV-GYM\Ander`), usuario del departamento de Secretaría. Según la tabla, a las 10:02 abre `Programadores`: la captura muestra que ve el contenido (`Aitor`, `Nerea` y `prueba-dep.txt`), porque todos los empleados tienen lectura en las carpetas de departamento.

#figure(
  image("/assets/seguridad/pruebas-acceso-red/4.png", width: 90%),
  caption: [Ander lee Programadores y ve su contenido],
)<prueba-acc-red-4>

A las 10:03 Ander intenta crear un archivo en `Programadores`. Windows muestra el cuadro «Acceso a la carpeta de destino denegado» («Necesitas permisos para realizar esta acción»), que es lo que se ve en la captura. Ander solo tiene lectura en esa carpeta, así que no puede escribir.

#figure(
  image("/assets/seguridad/pruebas-acceso-red/5.png", width: 90%),
  caption: [Ander intenta crear archivo en Programadores],
)<prueba-acc-red-5>

#pagebreak()
A las 10:04 Ander intenta entrar en la carpeta personal `Programadores\Aitor`. Aparece un «Error de red»: Windows no puede obtener acceso a `\\10.1.10.10\Shared\Programadores\Aitor` porque no se tiene permiso. Es el resultado esperado: las carpetas personales de otros departamentos no son accesibles.

#figure(
  image("/assets/seguridad/pruebas-acceso-red/6.png", width: 90%),
  caption: [Ander intenta leer Programadores\\Aitor],
)<prueba-acc-red-6>

Por último nos conectamos como Miren (`SRV-GYM\Miren`), del departamento de Sistemas. A las 10:07 crea un archivo en `Programadores\Aitor` y lo borra. En la captura se ve el archivo creado junto a `prueba-aitor.txt` y el cuadro de confirmación para eliminarlo de forma permanente, sin ningún error de permisos. Miren puede hacerlo porque `GRP_Sistemas` tiene control total en todas las carpetas.

#figure(
  image("/assets/seguridad/pruebas-acceso-red/7.png", width: 90%),
  caption: [Miren crea y borra un archivo en Programadores\\Aitor],
)<prueba-acc-red-7>

#pagebreak()
=== Localización e interpretación de eventos
Los eventos se leen en el Visor de eventos del servidor, en Registros de Windows → Seguridad. Filtramos por los identificadores que nos interesan:

#tabla(
  columns: (auto, 1fr),
  [*Id. de evento*], [*Qué significa*],
  [5140], [Se accedió a un recurso compartido de red. Indica el usuario y la dirección IP de origen.],
  [5145], [Se comprobó el acceso a un archivo o carpeta a través del recurso compartido. Indica la operación solicitada y si el acceso se concedió o se denegó.],
  [4663], [Un usuario accedió a un archivo o carpeta con auditoría (resultado correcto).],
  [4656], [Se solicitó acceso a un archivo o carpeta con auditoría. Si el acceso se deniega, aparece como error de auditoría.],
)

Al activar la auditoría de manipulación de identificadores también se registran los eventos 4658 y 4690, que indican que se cerró o se duplicó un identificador. No aportan información sobre quién accedió, así que los excluimos del filtro.

Abrimos el Visor de eventos (clic derecho en Inicio) y entramos en Registros de Windows → Seguridad. El registro tiene 14.498 eventos, así que usamos «Filtrar registro actual…» y escribimos los identificadores `4656,4663,5140,5145`. El filtro deja 931 eventos, como muestra la barra superior de la captura. En la columna «Palabras clave» se mezclan filas «Auditoría correcta» (accesos permitidos) y «Error de auditoría» (accesos denegados, con un candado). Al seleccionar una fila, el panel inferior muestra un resumen del evento.

#figure(
  image("/assets/seguridad/lista-eventos-filtrado.png", width: 90%),
  caption: [Visor de eventos filtrado por los identificadores 4656, 4663, 5140 y 5145],
)

Para interpretar cada evento abrimos sus detalles (doble clic) y leemos estos campos: el usuario (Nombre de cuenta), la fecha y hora, la dirección IP de origen (Dirección de origen, en los eventos 5140 y 5145), el recurso (Nombre del recurso compartido y Nombre relativo de destino), la operación (Accesos, por ejemplo `WriteData` o `DELETE`) y el resultado (Auditoría correcta o Error de auditoría). Esta tabla recoge los eventos de dos pruebas representativas, una permitida y una denegada:

//#warning! arreglar tabla celda

#tabla(
  columns: (auto, auto, auto, auto, auto, auto, auto),
  [*Evento*], [*Usuario*], [*Fecha y hora*], [*IP origen*], [*Recurso*], [*Operación*], [*Resultado*],
  [5145 (permitido)], [Aitor], [25/10/2026 14:33:32], [10.1.10.20], [`\\*\Shared`], [WriteData (o AddFile)], [Auditoría correcta],
  [4663 (permitido)], [Miren], [25/10/2026 15:05:41], [(no incluye IP)], [G:\\Shared\\Programadores\\Aitor\\prueba-miren-4663.txt], [#text("READ_CONTROL")], [Auditoría correcta],
  [5145 (capa de compartir)], [Ander], [25/10/2026 15:19:09], [10.1.10.20], [#text("\\\\*\\Shared\\Programadores\\Aitor")], [ReadData (o ListDirectory)], [Auditoría correcta],
  [4656 (capa NTFS)], [Ander], [25/10/2026 15:19:09], [(no incluye IP)], [#text("G:\\Shared\\Programadores\\Aitor")], [ReadData (o ListDirectory)], [Error de auditoría],
)

Un detalle importante: cuando un usuario sin permiso intenta entrar en una carpeta, el evento 5145 sale como «Auditoría correcta» y el que registra la denegación es el 4656. El evento 5145 solo comprueba los permisos de la capa de compartir, y en `Shared` los empleados tienen permiso «Cambiar», así que esa comprobación se concede. Es la capa NTFS la que después deniega el acceso, y esa denegación la registra el evento 4656 con «Error de auditoría». Esto confirma que las dos capas de permisos funcionan por separado.



En el primer evento (5145, acceso permitido) se identifican estos datos: usuario `SRV-GYM\Aitor`, dirección de origen 10.1.10.20 (la máquina CLI-GYM) y puerto de origen 49681; recurso compartido `\\*\Shared`, con ruta local `G:\Shared` y destino relativo `Programadores\Aitor\prueba-aitor.txt`; operación `WriteData (o AddFile)`, con máscara de acceso 0x2, que corresponde a crear o escribir el archivo; y registrado el 25/10/2026 a las 14:33:32, con la palabra clave «Auditoría correcta».

#figure(
  image("/assets/seguridad/eventos-reales/acceso-permitido-5145.png", width: 76%),
  caption: [Evento 5145 de un acceso permitido (detalles)],
)<evento-real-1>

El evento 4663 corresponde a Miren sobre el objeto `G:\Shared\Programadores\Aitor\prueba-miren-4663.txt`. Indica el usuario (`SRV-GYM\Miren`), la ruta completa del archivo y la operación solicitada (`READ_CONTROL`, máscara 0x20000), y está registrado el 25/10/2026 a las 15:05:41 con «Auditoría correcta». Este tipo de evento no incluye la dirección IP, por eso hay que completarlo con el 5145 de la misma hora.

#figure(
  image("/assets/seguridad/eventos-reales/acceso-permitido-miren-4663.png", width: 90%),
  caption: [Evento 4663 de un acceso permitido (detalles)],
)<evento-real-2>

Este es el evento 5145 del intento de Ander de entrar en `Programadores\Aitor`. Muestra al usuario `SRV-GYM\Ander`, la IP de origen 10.1.10.20 (puerto 49698), el recurso `\\*\Shared` con destino relativo `Programadores\Aitor` y los accesos solicitados (`SYNCHRONIZE`, `ReadData (o ListDirectory)` y `ReadAttributes`). Los tres aparecen «Concedido por» una entrada de permisos, porque en la capa de compartir los empleados tienen «Cambiar». Por eso el resultado es «Auditoría correcta», a las 15:19:09.

#figure(
  image("/assets/seguridad/eventos-reales/auditoria-correcta-ander-capa-compartir.png", width: 90%),
  caption: [Evento 5145 del intento de Ander (la capa de compartir lo concede)],
)<evento-real-3>
#pagebreak()
Este es el evento 4656 del mismo intento, a las 15:19:09. Indica el usuario (`SRV-GYM\Ander`), el objeto `G:\Shared\Programadores\Aitor` y los accesos solicitados. En «Motivos de acceso», `SYNCHRONIZE` y `ReadData (o ListDirectory)` aparecen como «No concedido», y solo `ReadAttributes` se concede por una entrada de la carpeta principal. El resultado es «Error de auditoría», que es la denegación real de los permisos NTFS.

#figure(
  image("/assets/seguridad/eventos-reales/error-auditoria-ander-4656.png", width: 90%),
  caption: [Evento 4656 del intento de Ander (la capa NTFS lo deniega)],
)<evento-real-4>