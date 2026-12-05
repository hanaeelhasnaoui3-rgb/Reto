#import "../ayudas.typ": *

= Conclusiones y problemas encontrados
//#warning!: cambiar el precio aqui manualmente en caso se cambie algo del presupuesto.
Hemos cumplido el enunciado. Presupuestamos dos equipos por debajo de 1000 € (Intel por 995,27 € y AMD por 976,71 €, y recomendamos el de AMD), montamos en una máquina virtual un servidor de archivos con Windows 10 Pro y organizamos el acceso por departamentos con 6 usuarios y 4 grupos. Además reforzamos las cuentas con directivas de contraseña y bloqueo, auditamos los accesos a la carpeta `Programadores` y automatizamos las copias con Duplicati, probando también la restauración.

== Problemas encontrados

#tabla(
  columns: (auto, 1fr, 1fr),
  [*Problema*], [*Qué pasó*], [*Solución*],
  [Precios], [Un equipo con memoria DDR5 superaba los 1200 €.], [Elegimos plataformas DDR4 y quedamos por debajo de 1000 €.],
  [Particiones], [Con BIOS y MBR no caben las 5 particiones que necesitábamos.], [Usamos arranque UEFI y tabla GPT.],
  [Escribir sin borrar], [Los trabajadores debían crear archivos pero no borrarlos.], [Dimos el permiso «Escritura» sin «Modificar» y quitamos «Propietario creador».],
  [Auditoría], [Los accesos denegados no aparecían como error en el evento 5145.], [La denegación NTFS la registra el evento 4656, que exige activar la auditoría de manipulación de identificadores.],
  [Duplicati], [Fallaba en la máquina virtual, que no estaba actualizada.], [Actualizamos Windows con un adaptador NAT temporal y se instaló bien.],
)
 
= Anexo: bibliografía y fuentes

== Presupuesto y componentes
- Fichas técnicas y precios de los componentes: enlaces incluidos en las tablas de presupuesto (Geeknetic, PcComponentes, Neobyte, Coolmod, Informaticabarata y Arvutitark).
- NanoReview, comparativa Intel Core i3-14100 y AMD Ryzen 5 5600G. #link("https://nanoreview.net/en/cpu-compare/intel-core-i3-14100-vs-amd-ryzen-5-5600g")
- PassMark (cpubenchmark.net), comparativa de procesadores, con los datos de consumo y coste eléctrico. #link("https://cpubenchmark.net/compare/4325vs3807vs4687vs5170vs5831/AMD-Ryzen-5-5600G-vs-AMD-Ryzen-5-4600G-vs-Intel-i3-12100-vs-Intel-i3-13100-vs-Intel-i3-14100")

== Sistema operativo
- Microsoft, página de descarga de Windows 10. #link("https://www.microsoft.com/es-es/software-download/windows10")

== Auditoría y eventos de seguridad
- Microsoft Learn, «Event 5145», recurso compartido de red comprobado. #link("https://learn.microsoft.com/pl-pl/previous-versions/windows/it-pro/windows-10/security/threat-protection/auditing/event-5145")
- ManageEngine, «Event ID 5145». #link("https://www.manageengine.com/products/active-directory-audit/kb/object-access-events/event-id-5145.html")
- ManageEngine, auditoría de intentos de acceso fallidos a una carpeta compartida. #link("https://manageengine.com/products/active-directory-audit/how-to/audit-failed-access-attempts-to-shared-folder.html")

== Copias de seguridad
- Documentación oficial de Duplicati. #link("https://docs.duplicati.com")
- Travelers Institute, «Practice Five: Back Up Your Data, Save Your Organization», que resume las recomendaciones de CISA y la regla 3-2-1. #link("https://institute.travelers.com/cyber-security/cyber-readiness/backup-data")
- CISA, «Cyber Essentials Toolkit 5». #link("https://www.cisa.gov/sites/default/files/publications/Cyber%20Essentials%20Toolkit%205%2020201015_508.pdf")

== Problema con Duplicati en la máquina virtual
- Duplicati en GitHub, incidencia sobre el cierre del icono de la bandeja con el código de excepción c0000005. #link("https://github.com/duplicati/duplicati/issues/5136")
- .NET (dotnet/runtime) en GitHub, incidencia sobre cierres inesperados con el código c0000005 en `coreclr.dll`. #link("https://github.com/dotnet/runtime/issues/132324")