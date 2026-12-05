#import "../ayudas.typ": *

= Usuarios y grupos

Para organizar el acceso a la información del gimnasio, creamos en el servidor (SRV-GYM) un usuario por
cada trabajador y los agrupamos según su departamento, tal como pide el enunciado. Todo se hizo con la
cuenta de administrador `admin-gym` y con la herramienta gráfica «Usuarios y grupos locales» de Windows.

== Estructura de departamentos
El gimnasio se divide en tres departamentos: Secretaría, Programadores y Sistemas. Para reflejarlo,
creamos un grupo por cada departamento. Además creamos un grupo con todos los empleados, que nos servirá
para dar permisos comunes, como el de lectura en la carpeta `Shared`.

#tabla(
  columns: (auto, 1fr, auto),
  [*Departamento*], [*Personas*], [*Grupo*],
  [Secretaría], [Ander, Ane], [`GRP_Secretaria`],
  [Programadores], [Aitor, Nerea], [`GRP_Programadores`],
  [Sistemas], [Miren, Gorka], [`GRP_Sistemas`],
  [Todos los empleados], [Las 6 personas anteriores], [`GRP_Empleados`],
)

Cada usuario pertenece a la vez al grupo de su departamento y al grupo de todos los empleados. Los
permisos se darán siempre a los grupos y no a cada persona, así que si alguien cambia de departamento
solo habrá que cambiarle de grupo.

== Tabla de usuarios
#tabla(
  columns: (auto, auto, auto),
  [*Usuario*], [*Departamento*], [*Grupos*],
  [Ander], [Secretaría], [`GRP_Secretaria`, `GRP_Empleados`],
  [Ane], [Secretaría], [`GRP_Secretaria`, `GRP_Empleados`],
  [Aitor], [Programadores], [`GRP_Programadores`, `GRP_Empleados`],
  [Nerea], [Programadores], [`GRP_Programadores`, `GRP_Empleados`],
  [Miren], [Sistemas], [`GRP_Sistemas`, `GRP_Empleados`],
  [Gorka], [Sistemas], [`GRP_Sistemas`, `GRP_Empleados`],
)

Todos son usuarios estándar, sin derechos de administrador. Lo que pueden hacer depende solo de los grupos
a los que pertenecen.

== Acceso a la herramienta
Abrimos «Administración de equipos» (clic derecho en el botón de Inicio, o Windows + X) y, en el panel de la izquierda, entramos en Herramientas del sistema → Usuarios y grupos locales. Allí aparecen las carpetas
Usuarios y Grupos.

Para llegar a la herramienta hicimos clic derecho en el botón de Inicio y elegimos «Administración de equipos» (también vale Windows + X). En el panel izquierdo desplegamos Herramientas del sistema y entramos en «Usuarios y grupos locales». La captura muestra que, al seleccionarla, el panel derecho enseña las dos carpetas que vamos a usar: `Usuarios` y `Grupos`.

#figure(
  image("/assets/usuarios-grupos/administracion-equipos-locales.png", width: 90%), caption: [Usuarios y grupos locales]
  )

== Creación de los usuarios
Para cada trabajador abrimos Usuarios, hicimos clic derecho en la zona vacía y elegimos «Usuario nuevo…».
Rellenamos el nombre de usuario, el nombre completo y una descripción con el departamento, y escribimos
la contraseña inicial dos veces. Esta contraseña es larga y compleja, para que siga siendo válida cuando configuremos las directivas de seguridad.

Dejamos desmarcadas las opciones de cambiar la contraseña en el siguiente inicio de sesión, de que el usuario no pueda cambiarla, de que nunca caduque y de cuenta deshabilitada. La primera es importante: si se deja marcada, el usuario no puede conectarse por red a las carpetas compartidas, y las directivas de seguridad necesitan que la contraseña pueda caducar.

#tabla(
  columns: (auto, auto, 1fr),
  [*Usuario*], [*Nombre completo*], [*Descripción*],
  [Ander], [Ander], [Departamento Secretaria],
  [Ane], [Ane], [Departamento Secretaria],
  [Aitor], [Aitor], [Departamento Programadores],
  [Nerea], [Nerea], [Departamento Programadores],
  [Miren], [Miren], [Departamento Sistemas],
  [Gorka], [Gorka], [Departamento Sistemas],
)

Dentro de la carpeta Usuarios, clic derecho en una zona vacía y «Usuario nuevo…». La captura muestra el cuadro rellenado para Ander: nombre de usuario `Ander`, nombre completo `Ander` y la descripción «Departamento Secretaria», con la contraseña inicial escrita dos veces. Las cuatro casillas inferiores están sin marcar (cambiar la contraseña en el siguiente inicio de sesión, que no pueda cambiarla, que nunca expire y cuenta deshabilitada), como explicamos antes. Al pulsar «Crear» el usuario se añade, y repetimos el proceso con los otros cinco trabajadores.

#figure(
  image("/assets/usuarios-grupos/usuario-ander.png", width: 90%), 
  caption: [Cuadro Usuario nuevo]
  )

  Al terminar, la carpeta Usuarios muestra los seis usuarios que hemos creado (`Aitor`, `Ander`, `Ane`, `Gorka`, `Miren` y `Nerea`) junto a las cuentas que ya traía Windows (`admin-gym`, `Administrador`, `DefaultAccount`, `Invitado` y `WDAGUtilityAccount`). Con la columna «Descripción» se comprueba el departamento de cada uno.

#figure(
    image("/assets/usuarios-grupos/lista-usuarios.png", width: 90%), 
    caption: [Usuarios locales creados]
    )

#pagebreak()
== Creación de los grupos
Después creamos los grupos. En la carpeta Grupos, con clic derecho en la zona vacía elegimos «Grupo nuevo…», escribimos el nombre y la descripción y, con el botón «Agregar…», añadimos a los usuarios que forman parte del grupo. Al escribir los nombres separados por punto y coma y pulsar «Comprobar nombres», Windows los
reconoce y los marca como cuentas del equipo.

#tabla(
  columns: (auto, 1fr, auto),
  [*Grupo*], [*Miembros*], [*Descripción*],
  [`GRP_Secretaria`], [Ander, Ane], [Departamento de Secretaria],
  [`GRP_Programadores`], [Aitor, Nerea], [Departamento de Programadores],
  [`GRP_Sistemas`], [Miren, Gorka], [Departamento de Sistemas],
  [`GRP_Empleados`], [Ander, Ane, Aitor, Nerea, Miren, Gorka], [Todos los empleados del gimnasio],
)

Para los grupos, entramos en la carpeta Grupos, clic derecho en una zona vacía y «Grupo nuevo…». En la captura se ve el cuadro rellenado para `GRP_Secretaria`, con la descripción «Departamento de Secretaria» y los miembros Ander y Ane en la lista. Los miembros se añaden con el botón «Agregar…»: escribimos los nombres separados por punto y coma y pulsamos «Comprobar nombres», y Windows los reconoce como cuentas del equipo. Luego pulsamos «Crear» y repetimos con los demás grupos.

#figure(
    image("/assets/usuarios-grupos/grupo-nuevo.png", width: 90%),
   caption: [Cuadro Grupo nuevo]
)

#pagebreak()
La carpeta Grupos muestra ahora, entre los grupos que trae Windows, los cuatro nuestros: `GRP_Empleados`, `GRP_Programadores`, `GRP_Secretaria` y `GRP_Sistemas`, cada uno con su descripción.

#figure(
  image("/assets/usuarios-grupos/lista-grupos.png", width: 90%), 
  caption: [Grupos locales creados]
)

== Comprobación de los grupos
Para comprobar que cada usuario está en el grupo correcto, abrimos las propiedades de cada uno de los cuatro grupos (doble clic sobre el grupo) y miramos la lista de miembros.


Para comprobar los miembros hicimos doble clic en cada grupo. Las propiedades de `GRP_Secretaria` muestran, en la lista de miembros, a `Ander` y `Ane`.

#figure(
  image("/assets/usuarios-grupos/comprobacion-grp-secretaria.png"),
  caption: [Propiedades de GRP_Secretaria: miembros Ander y Ane]
)

#pagebreak()
Las propiedades de `GRP_Programadores` muestran como miembros a `Aitor` y `Nerea`.

#figure(
  image("/assets/usuarios-grupos/comprobacion-grp-programadores.png"),
  caption: [Propiedades de GRP_Programadores: miembros Aitor y Nerea]
)


Las propiedades de `GRP_Sistemas` muestran como miembros a `Miren` y `Gorka`.

#figure(
  image("/assets/usuarios-grupos/comprobacion-grp-sistemas.png"),
  caption: [Propiedades de GRP_Sistemas: miembros Miren y Gorka]
)

#pagebreak()
Las propiedades de `GRP_Empleados` muestran los seis miembros: `Aitor`, `Ander`, `Ane`, `Gorka`, `Miren` y `Nerea`, ya que todos los trabajadores pertenecen a este grupo además del de su departamento.

#figure(
  image("/assets/usuarios-grupos/comprobacion-grp-empleados.png"),
  caption: [Propiedades de GRP_Empleados: los 6 miembros]
)

Además, probamos con un usuario real: cerramos la sesión de `admin-gym` e iniciamos sesión como Ander con la
contraseña inicial. El inicio de sesión funcionó y comprobamos que Windows lo identifica como cuenta local.

Para la prueba con un usuario real cerramos la sesión de `admin-gym` (Inicio → icono de usuario → Cerrar sesión) e iniciamos sesión como Ander con la contraseña inicial. El inicio de sesión funcionó. Después abrimos Configuración → Cuentas → «Tu información», que, como muestra la captura, indica el nombre `ANDER` y el tipo «Cuenta local».

#figure(
  image("/assets/usuarios-grupos/sesion-ander.png", width: 90%), 
  caption: [Inicio de sesión del usuario Ander en SRV-GYM]
  )

#pagebreak()
Para mas detalles pulsar Windows + R, escribe cmd, Enter, y en la ventana negra escribir:

```cmd
whoami /groups
```
  Para ver a qué grupos pertenece, abrimos un símbolo del sistema con Windows + R, escribimos `cmd` y ejecutamos `whoami /groups`. En la captura, la lista de grupos incluye `SRV-GYM\GRP_Secretaria` y `SRV-GYM\GRP_Empleados` (tipo «Alias»), además de los grupos generales de Windows como «Todos» o «BUILTIN\Usuarios». Esto confirma que Ander hereda los permisos de su departamento y los de todos los empleados.

#figure(
  image("/assets/usuarios-grupos/whoami-groups.png", width: 90%), 
  caption: [Inicio de sesión del usuario Ander en SRV-GYM]
  )

Los permisos de cada grupo sobre las carpetas se asignan en el apartado de carpetas compartidas.
