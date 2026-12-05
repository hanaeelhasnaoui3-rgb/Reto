#import "../ayudas.typ": *
 
= Instalación de Windows 10 Pro

Esta parte documenta la instalación del sistema operativo en la máquina virtual que hará de
servidor de archivos (VM 1). Se divide en preparación del medio de instalación, instalación del
sistema y creación de particiones durante la instalación.

== Preparación del medio de instalación

#tabla(
  columns: (4cm, auto),
  [*Dato*], [*Valor*],
  [Edición], [Windows 10 Pro, 64 bits],
  [Idioma], [Español],
  [Origen], [Página oficial de Microsoft: https://www.microsoft.com/es-es/software-download/windows10],
  [Herramienta], [Herramienta de creación de medios (Media Creation Tool), opción de archivo ISO],
  [Nombre y tamaño del archivo], [Win10_22H2_Spanish_x64v1.iso],
  [Suma de comprobación (SHA-256)], [ 
    #text(
      "0d48c6f236ca9f966eccd84d9be01b038516567aabf1c46dcbee785556b19813",
    )
  ],
)

// corregir formato tabla

Pasos seguidos:

#tabla(
  columns: (auto, 1fr),
  [*Paso*], [*Qué se hace*],
  [1], [Descargar la herramienta de creación de medios desde la página oficial de Microsoft.],
  [2], [Ejecutarla, aceptar la licencia y elegir "Crear medios de instalación (unidad flash USB, DVD o archivo ISO) para otro PC".],
  [3], [Seleccionar idioma Español, edición Windows 10 y arquitectura de 64 bits.],
  [4], [Elegir "Archivo ISO" y guardarlo en una carpeta conocida.],
  [5], [Calcular la suma de comprobación del archivo y anotarla en la tabla anterior.],
  [6], [En VMware, conectar la ISO a la unidad de CD/DVD de la máquina virtual.],
)

```powershell
# Suma de comprobación del archivo ISO (cambiar la ruta por la tuya)
Get-FileHash "C:\ISO\Windows.iso" -Algorithm SHA256
```

En Linux, utiliza el comando `sha256sum` para calcular el hash SHA-256 de la imagen ISO descargada.

```bash
# Suma de comprobación del archivo ISO (cambiar la ruta por la tuya)
sha256sum "/home/usuario/ISO/Windows.iso"
```

La ISO incluye varias ediciones. La edición Pro se elige durante la instalación.

Desde la página oficial de descarga de Windows 10 usamos la herramienta de creación de medios, con la opción de descargar la ISO. En la captura se ve la pantalla en la que elegimos la edición («Windows 10 (ISO con varias ediciones)») y, más abajo, el idioma del producto, «Español», seguido de «Confirmar» en cada paso. A continuación la página nos ofrece el enlace de descarga de la imagen de 64 bits.

#figure(
  caption: [Herramienta de creación de medios: idioma, edición y arquitectura],
  image("/assets/creacion-vm/instalacion-medios.png")
)


Una vez descargada la ISO, comprobamos que no está corrupta ni alterada calculando su suma SHA-256. Como descargamos el archivo en Linux, abrimos la terminal (Konsole) en la carpeta de la imagen y ejecutamos `sha256sum Win10_22H2_Spanish_x64v1.iso`. La captura muestra el hash obtenido, que empieza por `0d48c6f2` y termina en `b19813`.

#figure(
  caption: [Suma de comprobacion SHA-256 de la ISO en konsole(linux)],
  image("/assets/creacion-vm/sha256-1.png")
)

#pagebreak()
Para validar el resultado, comparamos ese hash con el que publica Microsoft en la misma página de descarga, en una tabla con una fila por idioma. La captura muestra marcada la fila «Español de 64 bits», cuyo hash coincide con el que calculamos nosotros. Esto confirma que la imagen es la original y está completa.

#figure(
  caption: [Sha256 de la pagina de microsoft que se usa para comprobar],
  image("/assets/creacion-vm/sha256-2.png", width: 80%)
)

 Para instalar el sistema, conectamos la ISO a la máquina virtual. En VMware, con la máquina seleccionada, abrimos «Edit virtual machine settings», elegimos el dispositivo «CD/DVD (SATA)», marcamos «Use ISO image» y buscamos el archivo con «Browse…». También dejamos marcada la casilla «Connect at power on», para que la máquina arranque desde la imagen. La captura muestra esa ventana con la ruta de la ISO ya seleccionada.

#figure(
  caption: [ISO conectada a la unidad de DVD de la máquina virtual],
  image("/assets/creacion-vm/disco-conectado.png", width: 80%)
)


== Creación de la máquina virtual

#tabla(
  columns: (auto, auto),
  [*Parámetro*], [*Valor*],
  [Programa], [VMware Workstation Pro],
  [Sistema invitado], [Windows 10 x64],
  [Firmware], [UEFI],
  [Memoria RAM], [(4 GB)],
  [Procesadores], [(2)],
  [Disco], [60 GB],
  [Red], [VMnet2 (solo anfitrión, 10.1.10.0/24)]
)

 Esta captura resume el hardware de la máquina virtual `srv-gym` tal como queda en VMware: 4 GB de memoria, 2 procesadores, un disco duro NVMe de 60 GB, la unidad de DVD con la ISO `…panish_x64v1.iso`, una tarjeta de red, el controlador USB, la tarjeta de sonido y la pantalla. El adaptador de red figura como NAT, que es la configuración que tenía durante la instalación; después se conectó a la red VMnet2 (ver el apartado de red).

#figure(
  caption: [Resumen del hardware de la máquina virtual],
  image("/assets/creacion-vm/resumen-hardware.png", width: 43%)
)

#pagebreak()
 En «Edit virtual machine settings» → Hard Disk (NVMe) se ven los datos del disco virtual: el archivo `srv-gym.vmdk`, con capacidad máxima de 60 GB. El tamaño actual es de solo 7,6 MB porque el espacio no está preasignado, y el contenido se guarda en varios archivos, de forma que el archivo crece a medida que se usa.

#figure(
  caption: [Configuración del disco virtual de 60 GB],
  image("/assets/creacion-vm/disco-60gb.png", width: 90%)
)


== Instalación del sistema
#tabla(
  columns: (auto, 1fr),
  [*Pantalla o decisión*], [*Valor elegido*],
  [Idioma, formato de hora y moneda, teclado], [Español (España)],
  [Clave de producto], [No tengo clave de producto],
  [Edición], [Windows 10 Pro],
  [Tipo de instalación], [Personalizada (solo instalar Windows)],
  [Particiones], [Ver el apartado siguiente],
  [Región y distribución del teclado], [España, teclado español],
  [Cuenta], [admin-gym],
  [Nombre del equipo], [SRV-GYM],
  [Zona horaria], [(UTC+01:00) Bruselas, Copenhague, Madrid, París],
  [Privacidad], [opciones opcionales desactivadas],
)

#pagebreak()
Al arrancar la máquina desde la ISO aparece el programa de configuración de Windows. En la primera pantalla elegimos como idioma de instalación «Español (España, internacional)», con el mismo formato de hora y moneda, y como teclado «Español». Después pulsamos «Siguiente» y «Instalar ahora».

#figure(
  caption: [Selección de idioma y teclado en el instalador],
  image("/assets/instalacion/idioma-y-teclado.png")
)

Como no tenemos clave de producto, pulsamos «No tengo clave de producto». Aparece entonces la lista de ediciones que incluye la ISO, de la que seleccionamos «Windows 10 Pro» (marcada en azul en la captura) y pulsamos «Siguiente». Después aceptamos la licencia y elegimos la instalación personalizada, que da paso a la pantalla de particiones.

#figure(
  caption: [Selección de la edición Windows 10 Pro],
  image("/assets/instalacion/windows-10-pro.png")
)

Tras instalarse Windows y reiniciarse, el asistente de primera configuración nos pide la región y la distribución del teclado (España y teclado español), y después la cuenta. Elegimos una cuenta local y, en la pantalla «¿Quién va a usar este equipo?», escribimos el nombre `admin-gym`, que es la cuenta de administrador del servidor. En las opciones de privacidad desactivamos las opcionales.

#figure(
  caption: [Creación de la cuenta local de administrador],
  image("/assets/instalacion/cuenta-local-admin.png")
)

Al terminar la configuración inicial aparece el escritorio de Windows 10, con la Papelera de reciclaje y el acceso directo de Microsoft Edge. Esto confirma que la instalación se ha completado y que ya podemos iniciar sesión con `admin-gym`.

#figure(
  caption: [Escritorio tras la primera configuración],
  image("/assets/instalacion/escritorio.png")
)

Comprobamos la zona horaria en Configuración → Hora e idioma → Fecha y hora. La captura muestra la zona «(UTC+01:00) Bruselas, Copenhague, Madrid, París» y el cambio automático de horario de verano activado. Esto es importante porque la hora de los eventos de auditoría y de las copias depende de este ajuste.

#figure(
  caption: [Zona horaria configurada en Windows],
  image("/assets/instalacion/zona-horaria.png")
)

Para cambiar el nombre del equipo abrimos Configuración → Sistema → Acerca de y pulsamos «Cambiar el nombre de este equipo». En la ventana «Cambiar el nombre de tu PC» escribimos `SRV-GYM`, que sustituye al nombre automático que Windows había asignado (se ve arriba, «Nombre actual del equipo»), y pulsamos «Siguiente». Después hay que reiniciar para que se aplique.

#figure(
  caption: [Nombre del equipo en Configuración, Acerca de],
  image("/assets/instalacion/nombre-equipo.png")
)

// =====================================================================
== Particiones del disco de 60 GB

El enunciado pide que cada empleado de secretaría tenga su propia partición, para que no entren en ella otros trabajadores. Con un disco de 60 GB se propone este reparto:

#tabla(
  columns: (1fr, auto, auto, auto),
  [*Partición*], [*Letra*], [*Tamaño*], [*Sistema de ficheros*],
  [Archivos del sistema (EFI, MSR y recuperación)], [Sin letra], [Unos 0,6 GB], [FAT32 y NTFS],
  [Sistema], [C:], [28 GB (28672 MB)], [NTFS],
  [Secretaría – Ander], [E:], [10 GB (10240 MB)], [NTFS],
  [Secretaría – Ane], [F:], [10 GB (10240 MB)], [NTFS],
  [Datos compartidos], [G:], [12 GB)], [NTFS]
)

El firmware es UEFI porque el disco usa GPT. Con BIOS y MBR solo caben 4 particiones primarias y harían falta 5: la reservada del sistema, C:, Ander, Ane y los datos compartidos.

```powershell
# Listar las particiones y los volúmenes al terminar (para la memoria)
Get-Disk | Get-Partition | Format-Table DiskNumber, PartitionNumber, DriveLetter, Size, Type
Get-Volume | Format-Table DriveLetter, FileSystemLabel, FileSystem, Size
```

Durante la instalación elegimos «Personalizada» y, en la pantalla «¿Dónde quieres instalar Windows?», creamos las particiones con «Nuevo» y el tamaño de cada una. La captura muestra el resultado: una partición reservada del sistema (MSR) de 16 MB, la principal de 27,9 GB seleccionada para instalar Windows, dos particiones de 10 GB (una para cada empleada de Secretaría) y una de 12 GB para los datos compartidos. Pulsamos «Siguiente» con la de 27,9 GB seleccionada.

#figure(
  caption: [Particiones creadas en el instalador de Windows],
  image("/assets/particiones/lista-particiones.png")
)

Una vez instalado el sistema, abrimos «Administración de discos» (clic derecho en el botón de Inicio) para comprobar las particiones. La captura muestra el Disco 0, de 59,98 GB, con las particiones del sistema (100 MB y 535 MB), `C:` de 27,36 GB, `Secretario-Ander (E:)` y `Secretario-Ane (F:)` de 10 GB cada una y `Datos (G:)` de 12 GB, todas en NTFS y con estado «Correcto». También se ve la unidad de DVD con la ISO, como `D:`.

#figure(
  caption: [Administración de discos tras la instalación],
  image("/assets/particiones/administrador-de-discos.png", width: 80%)
)

Por último, para dejar constancia en la memoria, abrimos PowerShell y ejecutamos los dos comandos de la tabla anterior: `Get-Disk | Get-Partition` muestra cada partición con su número, letra y tamaño, y `Get-Volume` muestra la etiqueta, el sistema de ficheros y el tamaño de cada volumen. La captura muestra el resultado, que coincide con lo que vimos en Administración de discos.

#figure(
  caption: [Resultado de los comandos Get-Partition y Get-Volume],
  image("/assets/particiones/powershell-get-partition.png", width: 98%)
)