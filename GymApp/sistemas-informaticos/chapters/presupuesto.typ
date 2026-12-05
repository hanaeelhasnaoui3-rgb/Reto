#import "../ayudas.typ": *

#let fecha-precios = "19/10/2026"
#let fecha-benchmarks = "29/10/2026"

// ---------- Precios en euros ----------
#let precios-intel = (
  cpu: 174.95, placa: 61.46, ram: 298.89, nvme: 149.89, hdd: 173.62,
  refrigeracion: 0, fuente: 59.96, caja: 49.90, red: 26.60,
)
#let precios-amd = (
  cpu: 167.90, placa: 49.95, ram: 298.89, nvme: 149.89, hdd: 173.62,
  refrigeracion: 0, fuente: 59.96, caja: 49.90, red: 26.60,
)
#let total-intel = precios-intel.values().sum()
#let total-amd = precios-amd.values().sum()

// ---------- Enlaces de compra ----------
#let urls-intel = (
  cpu: "https://www.geeknetic.es/comparador-precios/intel-core-i3-14100-socket-1700/comprar/",
  placa: "https://www.geeknetic.es/comparador-precios/gigabyte-h610m-s2h-v3-ddr4/comprar/",
  ram: "https://www.geeknetic.es/comparador-precios/7920-kingston-kit-32gb-2-x-16gb-ddr4-3200mhz-fury-beast-negro-1r-cl16/comprar/",
  nvme: "https://www.geeknetic.es/comparador-precios/ssd-kingston-nv3-1tb-gen4-m2-nvme-2280-6000-4000mb-s/comprar/",
  hdd: "https://www.geeknetic.es/comparador-precios/disco-seagate-barracuda-4tb-5400rpm-256mb-sata-iii/comprar/",
  fuente: "https://www.pccomponentes.com/corsair-cx650-650-w-80-plus-bronze",
  caja: "https://www.geeknetic.es/comparador-precios/41699-torre-pc-nox-hummer-glock-argb-semitorre-atx-cristal-templado-usb-c-negra-by-starwraith/comprar/",
  red: "https://arvutitark.ee/en/pc-components/extension-cards/network-cards/adap-tp-link-tx201-1194298",
)
#let urls-amd = (
  cpu: "https://www.geeknetic.es/comparador-precios/amd-ryzen-5-5600g-hasta-4-4-ghz-6-n-cleos-12-hilos-19-mb-cach-socket-am4-box/comprar/",
  placa: "https://www.geeknetic.es/comparador-precios/gigabyte-a520m-k-v2/comprar/",
  ram: "https://www.geeknetic.es/comparador-precios/7920-kingston-kit-32gb-2-x-16gb-ddr4-3200mhz-fury-beast-negro-1r-cl16/comprar/",
  nvme: "https://www.geeknetic.es/comparador-precios/ssd-kingston-nv3-1tb-gen4-m2-nvme-2280-6000-4000mb-s/comprar/",
  hdd: "https://www.geeknetic.es/comparador-precios/disco-seagate-barracuda-4tb-5400rpm-256mb-sata-iii/comprar/",
  fuente: "https://www.pccomponentes.com/corsair-cx650-650-w-80-plus-bronze",
  caja: "https://www.geeknetic.es/comparador-precios/41699-torre-pc-nox-hummer-glock-argb-semitorre-atx-cristal-templado-usb-c-negra-by-starwraith/comprar/",
  red: "https://arvutitark.ee/en/pc-components/extension-cards/network-cards/adap-tp-link-tx201-1194298",
)

// ---------- Resultados de los benchmarks ----------
// cpumark y single: PassMark (cpubenchmark.net). geekbench: Geekbench 6 un solo núcleo (NanoReview).
#let bench-intel = (cpumark: 15087, single: 3760, geekbench: 2514, tdp: 60, coste: 10.95)
#let bench-amd = (cpumark: 19618, single: 3178, geekbench: 1938, tdp: 65, coste: 11.86)

// ---------- Ayudas de formato ----------
#let enlace(url, tienda) = text(size: 9pt)[#link(url)[Ver en #tienda]]

// 15087 -> 15.087
#let miles(n) = {
  let s = str(n)
  if s.len() > 3 { s.slice(0, s.len() - 3) + "." + s.slice(s.len() - 3) } else { s }
}
// 10.95 -> 10,95
#let coma(x) = str(x).replace(".", ",")

// Gráfico de barras sencillo. Cada fila: (etiqueta, valor Intel, valor AMD)
#let grafico-barras(titulo, filas) = figure(
  block(width: 100%, inset: 6pt)[
    #for f in filas {
      let m = calc.max(f.at(1), f.at(2))
      [
        #text(size: 9pt, weight: "bold")[#f.at(0)]
        #grid(
          columns: (1.6cm, 1fr),
          row-gutter: 3pt,
          align: (left + horizon, left + horizon),
          [Intel], [#box(width: f.at(1) / m * 75%, height: 0.45cm, fill: rgb("#1f6fb2")) #text(size: 8pt)[#miles(f.at(1))]],
          [AMD], [#box(width: f.at(2) / m * 75%, height: 0.45cm, fill: rgb("#c0392b")) #text(size: 8pt)[#miles(f.at(2))]],
        )
        #v(6pt)
      ]
    }
  ],
  caption: [#titulo],
)

// ---------- Tabla con imágenes ----------
#let ancho-imagen = 1.1cm
#let alto-imagen = 1.1cm

#let componente(imagen, nombre) = {
  grid(
    columns: (ancho-imagen, 1fr),
    column-gutter: 8pt,
    align: (center + horizon, left + horizon),
    image(imagen, width: ancho-imagen, height: alto-imagen, fit: "contain"),
    nombre,
  )
}

// Cada fila: (archivo de imagen sin extensión, nombre, características, precio)
#let tabla-presupuesto(carpeta, titulo, filas) = {
  let total = filas.map(f => f.at(3)).sum(default: 0)
  table(
    columns: (4.5cm, 1fr, auto),
    align: (left + horizon, left + horizon, right + horizon),
    inset: 8pt,
    stroke: 0.5pt + gray,

    [*Componente*],
    [*Características técnicas*],
    [*Precio*],

    ..filas.map(f => (
      componente("../assets/" + carpeta + "/" + f.at(0) + ".png", f.at(1)),
      f.at(2),
      [#eur(f.at(3))],
    )).flatten(),

    table.cell(colspan: 2, align: right + horizon)[
      *Total del presupuesto #titulo* \
      #text(size: 9pt)[
        #if total <= limite [Dentro del límite de #limite €.] else [*Supera el límite de #limite €.*]
      ]
    ],
    [*#eur(total)*],
  )
}

= Presupuesto del equipo

== Requisitos
Para digitalizar el gimnasio hay que comprar un ordenador. El enunciado pide dos presupuestos, uno con procesador
Intel y otro con AMD, y los dos tienen que cumplir lo siguiente:

- Procesador de última generación.
- Dos discos de tecnologías distintas: un NVMe de 1 TB y otro de al menos 4 TB para las copias de seguridad.
- Tarjeta de red de al menos 2,5 Gbit/s.
- 32 GB de memoria RAM.
- Todo lo necesario para que el equipo funcione (placa, fuente, caja, refrigeración…).
- No pasar de #limite € cada presupuesto.
- Comparar los benchmarks de los procesadores elegidos.

== Presupuesto con procesador Intel

#tabla-presupuesto("presupuesto-intel", "Intel", (
  ("procesador", [Procesador], [
    *Intel Core i3-14100*

    4 núcleos y 8 hilos, turbo hasta 4,7 GHz.
    Socket LGA1700 (14.ª generación) y gráficos integrados Intel UHD 730.
    Potencia base: 60 W. Incluye disipador en la caja.

    #enlace(urls-intel.cpu, "Geeknetic (Coolmod)")
  ], precios-intel.cpu),

  ("placa-base", [Placa base], [
    *Gigabyte H610M S2H V3 DDR4*

    Socket LGA1700 y chipset Intel H610. Formato micro ATX.
    2 ranuras DDR4 (hasta 64 GB), 1 ranura M.2 y 4 puertos SATA III.
    Ethernet de 1 Gbit/s.

    #enlace(urls-intel.placa, "Geeknetic (PcComponentes)")
  ], precios-intel.placa),

  ("ram", [Memoria RAM], [
    *Kingston Fury Beast 32 GB (2 × 16 GB)*

    Memoria DDR4-3200 CL16 con perfil XMP.
    Doble canal.

    #enlace(urls-intel.ram, "Geeknetic (Neobyte)")
  ], precios-intel.ram),

  ("nvme", [Disco NVMe], [
    *Kingston NV3 de 1 TB*

    Formato M.2 2280, interfaz PCIe 4.0 ×4.
    Lectura de hasta 6.000 MB/s.
    Para el sistema operativo y los programas.

    #enlace(urls-intel.nvme, "Geeknetic (Neobyte)")
  ], precios-intel.nvme),

  ("disco-copias", [Disco de copias], [
    *Seagate BarraCuda de 4 TB*

    Disco duro HDD de 3,5 pulgadas.
    Interfaz SATA III, 5400 rpm y 256 MB de caché.
    Para copias de seguridad y archivos.

    #enlace(urls-intel.hdd, "Geeknetic (Informaticabarata)")
  ], precios-intel.hdd),

  ("refrigeracion", [Refrigeración], [
    *Disipador incluido con el procesador*

    El i3-14100 en caja ya trae su propio disipador, así que no compramos otro y nos ahorramos ese gasto.
  ], precios-intel.refrigeracion),

  ("fuente", [Fuente de alimentación], [
    *Corsair CX650*

    650 W, certificación 80 PLUS Bronze.
    Formato ATX, no modular.

    #enlace(urls-intel.fuente, "PcComponentes")
  ], precios-intel.fuente),

  ("caja", [Caja], [
    *NOX Hummer GLOCK ARGB*

    Semitorre ATX con cristal templado.
    Admite placas ATX, micro ATX y mini-ITX.
    Incluye 4 ventiladores y espacio para discos de 3,5 pulgadas.

    #enlace(urls-intel.caja, "Geeknetic (Neobyte)")
  ], precios-intel.caja),

  ("tarjeta-red", [Tarjeta de red], [
    *TP-Link TX201*

    Tarjeta PCIe de 2,5 Gbit/s con puerto RJ45.
    Funciona también con redes de 1 Gbit/s y 100 Mbit/s.
    La placa solo trae Ethernet de 1 Gbit/s, por eso hay que añadirla.

    #enlace(urls-intel.red, "Arvutitark (precio de referencia)")
  ], precios-intel.red),
))

Los precios los consultamos el #fecha-precios en las tiendas de cada enlace.

== Presupuesto con procesador AMD

#tabla-presupuesto("presupuesto-amd", "AMD", (
  ("procesador", [Procesador], [
    *AMD Ryzen 5 5600G*

    6 núcleos y 12 hilos, turbo hasta 4,4 GHz.
    Socket AM4 y gráficos integrados Radeon Vega.
    Potencia base: 65 W. Incluye disipador Wraith Stealth en la caja.

    #enlace(urls-amd.cpu, "Geeknetic (PcComponentes)")
  ], precios-amd.cpu),

  ("placa-base", [Placa base], [
    *Gigabyte A520M K V2*

    Socket AM4 y chipset AMD A520. Formato micro ATX.
    2 ranuras DDR4 (hasta 64 GB), 1 ranura M.2 y 4 puertos SATA III.
    Compatible con Ryzen serie 5000. Ethernet de 1 Gbit/s.

    #enlace(urls-amd.placa, "Geeknetic (Coolmod)")
  ], precios-amd.placa),

  ("ram", [Memoria RAM], [
    *Kingston Fury Beast 32 GB (2 × 16 GB)*

    Memoria DDR4-3200 CL16 con perfil XMP.
    Doble canal.

    #enlace(urls-amd.ram, "Geeknetic (Neobyte)")
  ], precios-amd.ram),

  ("nvme", [Disco NVMe], [
    *Kingston NV3 de 1 TB*

    Formato M.2 2280, interfaz PCIe 4.0 ×4.
    En esta placa funciona a PCIe 3.0 (unos 3.500 MB/s).
    Para el sistema operativo y los programas.

    #enlace(urls-amd.nvme, "Geeknetic (Neobyte)")
  ], precios-amd.nvme),

  ("disco-copias", [Disco de copias], [
    *Seagate BarraCuda de 4 TB*

    Disco duro HDD de 3,5 pulgadas.
    Interfaz SATA III, 5400 rpm y 256 MB de caché.
    Para copias de seguridad y archivos.

    #enlace(urls-amd.hdd, "Geeknetic (Informaticabarata)")
  ], precios-amd.hdd),

  ("refrigeracion", [Refrigeración], [
    *Disipador incluido con el procesador*

    El Ryzen 5 5600G en caja ya trae el disipador Wraith Stealth, así que no compramos otro y nos ahorramos ese gasto.
  ], precios-amd.refrigeracion),

  ("fuente", [Fuente de alimentación], [
    *Corsair CX650*

    650 W, certificación 80 PLUS Bronze.
    Formato ATX, no modular.

    #enlace(urls-amd.fuente, "PcComponentes")
  ], precios-amd.fuente),

  ("caja", [Caja], [
    *NOX Hummer GLOCK ARGB*

    Semitorre ATX con cristal templado.
    Admite placas ATX, micro ATX y mini-ITX.
    Incluye 4 ventiladores y espacio para discos de 3,5 pulgadas.

    #enlace(urls-amd.caja, "Geeknetic (Neobyte)")
  ], precios-amd.caja),

  ("tarjeta-red", [Tarjeta de red], [
    *TP-Link TX201*

    Tarjeta PCIe de 2,5 Gbit/s con puerto RJ45.
    Funciona también con redes de 1 Gbit/s y 100 Mbit/s.
    La placa solo trae Ethernet de 1 Gbit/s, por eso hay que añadirla.

    #enlace(urls-amd.red, "Arvutitark (precio de referencia)")
  ], precios-amd.red),
))

== Cumplimiento de los requisitos

#tabla(
  columns: (1.3fr, 1fr, 1fr),
  [*Requisito*], [*Intel*], [*AMD*],
  [Procesador de última generación], [Parcial: 14.ª generación, la última que admite DDR4], [Parcial: Ryzen serie 5000, socket AM4],
  [NVMe de 1 TB], [Sí: Kingston NV3], [Sí: Kingston NV3],
  [Disco de 4 TB para copias], [Sí: Seagate BarraCuda], [Sí: Seagate BarraCuda],
  [Red de al menos 2,5 Gbit/s], [Sí: tarjeta TP-Link TX201], [Sí: tarjeta TP-Link TX201],
  [32 GB de RAM], [Sí: 2 × 16 GB DDR4-3200], [Sí: 2 × 16 GB DDR4-3200],
  [Límite de #limite €], [Sí: #eur(total-intel)], [Sí: #eur(total-amd)],
  [Comparación de benchmarks], [Ver apartado siguiente], [Ver apartado siguiente],
)

El único requisito que no cumplimos del todo es el de la última generación. Primero miramos un equipo con
procesadores actuales (un Core Ultra 5 250K Plus o un Ryzen 5 9600X, con memoria DDR5) y pasaba de 1.200 € al
mirar los precios. Los kits de 32 GB de DDR5 que encontramos con stock costaban unos 410 €, mientras que el
DDR4 salía por unos 299 €. Por eso elegimos la 14.ª generación de Intel, que es la última que admite DDR4, y el
Ryzen 5000 de AMD, y así los dos presupuestos quedan por debajo de #limite €. Además, como las placas baratas solo
traen red de 1 Gbit/s, añadimos una tarjeta de 2,5 Gbit/s.

La memoria RAM, el NVMe y el disco de 4 TB suman #eur(precios-intel.ram + precios-intel.nvme + precios-intel.hdd)
y no se pueden recortar, porque el enunciado los exige. Son más de la mitad del precio de cada equipo.

== Compatibilidad de componentes
Antes de dar por buenas las piezas comprobamos que encajan entre sí. Las fichas técnicas están en los enlaces
de las tablas anteriores.

#tabla(
  columns: (1fr, 1fr, 1fr),
  [*Comprobación*], [*Intel*], [*AMD*],
  [Socket del procesador y de la placa], [Core i3-14100 y H610M S2H V3: los dos son LGA1700.], [Ryzen 5 5600G y A520M K V2: los dos son AM4.],
  [La placa admite el procesador (BIOS)], [La placa admite procesadores de 12.ª, 13.ª y 14.ª generación. Al montarla hay que mirar la versión de BIOS por si necesita actualizarse.], [La ficha de la placa dice que admite Ryzen serie 5000. Al montarla hay que mirar la versión de BIOS por si necesita actualizarse.],
  [Tipo y velocidad de la RAM], [Admite DDR4 hasta 3200 MHz y el kit es DDR4-3200.], [Admite DDR4 y el kit es DDR4-3200.],
  [Ranura M.2 para el NVMe], [Tiene una ranura M.2 y el NV3 es de formato 2280.], [Tiene una ranura M.2 PCIe 3.0 ×4. El NV3 es PCIe 4.0, así que irá a menos velocidad que su máximo.],
  [SATA para el disco de copias], [4 puertos SATA III.], [4 puertos SATA III.],
  [Red de 2,5 Gbit/s], [La placa trae 1 Gbit/s, así que añadimos la TX201 en una ranura PCIe.], [La placa trae 1 Gbit/s, así que añadimos la TX201 en una ranura PCIe.],
  [Fuente], [El procesador es de 60 W y no hay tarjeta gráfica. Con una fuente de 650 W vamos sobrados.], [El procesador es de 65 W y no hay tarjeta gráfica. Con una fuente de 650 W vamos sobrados.],
  [Disipador], [El que viene con el procesador es compatible con LGA1700.], [El Wraith Stealth que viene con el procesador es compatible con AM4.],
  [Caja], [Placa micro ATX en una caja ATX.], [Placa micro ATX en una caja ATX.],
)

== Comparativa de benchmarks
Para comparar los procesadores usamos resultados públicos de benchmarks, ya que no tenemos las piezas para
probarlas nosotros. Los datos principales salen de PassMark (cpubenchmark.net): buscamos los dos procesadores en
su comparador y anotamos el CPU Mark, que mide el rendimiento usando todos los núcleos, y el Single Thread, que
mide el rendimiento de un solo núcleo. Como segunda fuente para un solo núcleo usamos Geekbench 6, a través de
NanoReview. Los datos son del #fecha-benchmarks.

#tabla(
  columns: (1.4fr, auto, auto, 1fr),
  [*Prueba*], [*Intel i3-14100*], [*AMD Ryzen 5 5600G*], [*Fuente*],
  [CPU Mark (todos los núcleos)], [#miles(bench-intel.cpumark)], [#miles(bench-amd.cpumark)], [PassMark],
  [Un solo núcleo (Single Thread)], [#miles(bench-intel.single)], [#miles(bench-amd.single)], [PassMark],
  [Un solo núcleo (Geekbench 6)], [#miles(bench-intel.geekbench)], [#miles(bench-amd.geekbench)], [NanoReview],
  [Núcleos e hilos], [4 núcleos y 8 hilos], [6 núcleos y 12 hilos], [PassMark],
  [Potencia de diseño (TDP)], [#bench-intel.tdp W], [#bench-amd.tdp W], [PassMark],
  [Coste eléctrico anual estimado], [#coma(bench-intel.coste) USD], [#coma(bench-amd.coste) USD], [PassMark],
  [Gráficos integrados], [Intel UHD 730], [Radeon Vega 7], [PassMark],
  [Precio del procesador], [#eur(precios-intel.cpu)], [#eur(precios-amd.cpu)], [Tiendas de los enlaces],
  [CPU Mark por euro del procesador], [#coma(calc.round(bench-intel.cpumark / precios-intel.cpu, digits: 1))], [#coma(calc.round(bench-amd.cpumark / precios-amd.cpu, digits: 1))], [Cálculo propio],
)

#grafico-barras("Comparativa de rendimiento: más largo es mejor", (
  ("CPU Mark (todos los núcleos)", bench-intel.cpumark, bench-amd.cpumark),
  ("Un solo núcleo (PassMark)", bench-intel.single, bench-amd.single),
  ("Un solo núcleo (Geekbench 6)", bench-intel.geekbench, bench-amd.geekbench),
))


#figure(image("../assets/presupuesto-intel/passmark.png", width: 90%), caption: [Comparativa de PassMark de los dos procesadores (29/10/2026)])

El i3-14100 es más rápido cuando solo se usa un núcleo: un #calc.round((bench-intel.single / bench-amd.single - 1) * 100)
% más en PassMark y bastante más en Geekbench. Pero el Ryzen 5 5600G tiene dos núcleos más y, cuando se usan todos,
rinde un #calc.round((bench-amd.cpumark / bench-intel.cpumark - 1) * 100) % más. Además cuesta unos
#eur(precios-intel.cpu - precios-amd.cpu) menos y da más puntos por euro. El consumo es casi igual: solo se
diferencian en 5 W de TDP.

== Recomendación final
Elegimos el equipo con AMD Ryzen 5 5600G. El servidor va a mover archivos, hacer copias y ejecutar máquinas
virtuales, y eso se aprovecha más de tener muchos núcleos que de tener un solo núcleo muy rápido. Además es el
más barato de los dos: #eur(total-amd) frente a #eur(total-intel), unos #eur(total-intel - total-amd) menos.
Lo malo es que la plataforma AM4 ya no va a tener procesadores nuevos, así que si en el futuro se quiere ampliar
habría que cambiar también la placa. Si lo más importante fuera el rendimiento de un solo núcleo, sería mejor
el de Intel.
