#import "../ayudas.typ": *

= Entorno de virtualización y red

El enunciado pide trabajar con dos máquinas virtuales conectadas entre sí en la red 10.1.10.0/24,
usando VMware Workstation Pro. Hemos preparado una máquina que hace de servidor de archivos (VM 1)
y otra que hace de cliente para probar los accesos desde la red (VM 2). En este apartado explicamos
cómo hemos creado la red, cómo hemos conectado las dos máquinas y cómo hemos comprobado que se ven
entre ellas.

== Red virtual
Primero creamos la red en VMware, antes de conectar ninguna máquina. Abrimos el Virtual Network Editor
(Edit → Virtual Network Editor) con permisos de administrador, añadimos la red VMnet2 y la configuramos
como solo anfitrión. Desmarcamos el servicio DHCP de VMware, porque las direcciones las ponemos nosotros
a mano, e indicamos la subred 10.1.10.0 con la máscara 255.255.255.0.

#tabla(
  columns: (auto, 1fr),
  [*Parámetro*], [*Valor*],
  [Red virtual de VMware], [VMnet2],
  [Tipo], [Solo anfitrión (host-only)],
  [Dirección de red y máscara], [10.1.10.0 y 255.255.255.0],
  [Servicio DHCP de VMware], [Desactivado (las direcciones son estáticas)],
)

Elegimos una red solo anfitrión porque queda aislada de Internet y de la red del centro. Solo se
comunican entre sí las máquinas virtuales conectadas a ella, que es lo que necesitamos para practicar
con los permisos y las carpetas compartidas sin afectar a ninguna otra red.

#figure(image("/assets/redes/red-vmnet2.png", width: 80%), caption: [Editor de redes virtuales de VMware con la red VMnet2])

== Máquinas virtuales
Repartimos las direcciones de forma fija, para saber siempre qué IP tiene cada máquina. Esto nos hará
falta cuando accedamos a las carpetas compartidas desde el cliente.

#tabla(
  columns: (auto, auto, 1fr, auto, auto, auto),
  [*Máquina*], [*Nombre*], [*Función*], [*IP*], [*Máscara*], [*Puerta de enlace*],
  [VM 1], [SRV-GYM], [Servidor de archivos (recursos compartidos)], [10.1.10.10], [255.255.255.0], [No se usa],
  [VM 2], [CLI-GYM], [Cliente para probar accesos desde la red], [10.1.10.20], [255.255.255.0], [No se usa],
)

No usamos puerta de enlace porque las dos máquinas están en la misma red y no necesitan salir de ella.

=== Creación de la VM 2
La VM 2 (CLI-GYM) la creamos desde cero, con Windows 10 Pro de 64 bits y la misma imagen ISO que usamos para
la VM 1. Siguió el mismo proceso de instalación que explicamos en el apartado de instalación del sistema, con
estas diferencias: el equipo se llama CLI-GYM, tiene una cuenta de administrador local propia y su disco solo
tiene la partición del sistema `C:`, porque el cliente no necesita las particiones de Secretaría ni la de datos
compartidos, que son propias del servidor.

#tabla(
  columns: (auto, 1fr),
  [*Parámetro*], [*Valor*],
  [Programa], [VMware Workstation Pro],
  [Sistema invitado], [Windows 10 Pro, 64 bits],
  [Nombre del equipo], [CLI-GYM],
  [Cuenta de administrador], [admin-cli],
  [Memoria RAM], [4 GB],
  [Disco], [40 GB, una sola partición `C:`],
  [Red], [VMnet2 (solo anfitrión, 10.1.10.0/24)],
)

El cliente solo se usa para probar los accesos por la red, así que no tiene usuarios, carpetas ni directivas
propias. Las pruebas se hacen escribiendo las credenciales del servidor al conectar con las carpetas
compartidas.

#pagebreak()
=== Conexión a la red virtual
Con las dos máquinas apagadas, conectamos el adaptador de red de cada una a VMnet2. Lo hicimos en
Edit virtual machine settings → Network Adapter, eligiendo la opción Custom: Specific virtual network y
seleccionando VMnet2 en la lista. Dejamos marcada la casilla Connect at power on para que el adaptador
se conecte solo al encender la máquina.

#figure(image("/assets/redes/vmnet-vm1.png", width: 90%), caption: [Adaptador de red de la VM 1 conectado a VMnet2])

#figure(image("/assets/redes/vmnet-vm2.png", width: 90%), caption: [Adaptador de red de la VM 2 conectado a VMnet2])

#pagebreak()
== Configuración de la dirección IP
Con las máquinas encendidas, pusimos la dirección IP fija en cada una. Los pasos fueron los mismos en las
dos, cambiando solo la dirección: abrimos las conexiones de red (Win + R y `ncpa.cpl`), entramos en las
propiedades del adaptador Ethernet y seleccionamos Protocolo de Internet versión 4 (TCP/IPv4). Allí marcamos
«Usar la siguiente dirección IP» y escribimos la IP y la máscara. Dejamos vacíos la puerta de enlace y el DNS,
porque la red es privada y no sale a Internet.

#figure(image("/assets/redes/vm1/cambiar-ip-vm1.png", width: 90%), caption: [Cambio de IP de la VM 1 (10.1.10.10)])

#figure(image("/assets/redes/vm2/cambiar-ip-vm2.png", width: 90%), caption: [Cambio de IP de la VM 2 (10.1.10.20)])

#pagebreak()
Para comprobar que la configuración se había aplicado, abrimos PowerShell y ejecutamos `hostname; ipconfig`.
Así vemos a la vez el nombre del equipo y su dirección. En la VM 1 aparece SRV-GYM con la IP 10.1.10.10, y en
la VM 2 aparece CLI-GYM con la IP 10.1.10.20, las dos con la máscara 255.255.255.0 y sin puerta de enlace.

#figure(image("/assets/redes/vm1/ipconfig-vm1.png", width: 90%), caption: [Configuración IPv4 de la VM 1 (resultado de ipconfig)])

#figure(image("/assets/redes/vm2/ipconfig-vm2.png", width: 90%), caption: [Configuración IPv4 de la VM 2 (resultado de ipconfig)])

== Comprobación de conectividad
Para comprobar que las máquinas se ven entre sí usamos el comando `ping`. El cortafuegos de Windows bloquea
por defecto los pings que llegan desde la red, así que antes tuvimos que crear una regla que los permita.
Abrimos PowerShell como administrador y ejecutamos este comando:

```powershell
New-NetFirewallRule -DisplayName "Permitir ping ICMPv4" -Protocol ICMPv4 -IcmpType 8 -Direction Inbound -Action Allow
```

Si la regla se crea bien, PowerShell muestra la información de la regla. Para asegurarnos de que existe,
la consultamos con este otro comando:

```powershell
Get-NetFirewallRule -DisplayName "Permitir ping ICMPv4"
```

Repetimos los dos comandos en la VM 2. Es importante hacerlo en las dos máquinas, porque cada una tiene que
permitir recibir los pings de la otra.

Con las reglas creadas, hicimos ping desde cada máquina a la otra. Desde la VM 1 lanzamos `ping 10.1.10.20`
y desde la VM 2 lanzamos `ping 10.1.10.10`. En los dos casos se enviaron 4 paquetes y se recibieron los 4,
con 0 % de paquetes perdidos y tiempos de respuesta de menos de 1 ms. Esto confirma que las dos máquinas
están conectadas correctamente a la red 10.1.10.0/24.

#figure(image("/assets/redes/vm1/ping-vm1.png", width: 90%), caption: [Ping de la VM 1 a la VM 2 (ping 10.1.10.20)])

#figure(image("/assets/redes/vm2/ping-vm2.png", width: 90%), caption: [Ping de la VM 2 a la VM 1 (ping 10.1.10.10)])
