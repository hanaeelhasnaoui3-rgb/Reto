// =====================================================================
// ayudas.typ · Funciones y valores comunes de toda la memoria.
// Cada capítulo (cap4.typ, etc.) y el archivo general los cargan con:
//   #import "ayudas.typ": *
// =====================================================================

// Límite de precio de los presupuestos (€)
#let limite = 1000

// Aviso amarillo de "por hacer"
#let todo(body) = box(
  fill: yellow.lighten(60%),
  inset: (x: 4pt, y: 2pt),
  radius: 2pt,
)[#text(size: 9pt)[*POR HACER:* #body]]

// Estados para la tabla del mapa de la rúbrica
#let hecho = text(fill: rgb("#2e7d32"), weight: "bold")[Hecho]
#let pendiente = text(fill: rgb("#c62828"), weight: "bold")[Pendiente]
#let encurso = text(fill: rgb("#ef6c00"), weight: "bold")[En curso]

// Tabla con cabecera azul
#let tabla(..contenido) = table(
  stroke: 0.5pt + gray,
  inset: 6pt,
  fill: (_, fila) => if fila == 0 { rgb("#dbe7f5") } else { none },
  ..contenido,
)

// Hueco para pegar una captura
#let captura(descripcion) = figure(
  rect(
    width: 100%,
    height: 3.2cm,
    radius: 3pt,
    stroke: (paint: gray, dash: "dashed"),
  )[#align(center + horizon)[#text(fill: gray, size: 9pt)[Pegar captura: #descripcion]]],
  caption: [#descripcion],
)

// Formato de precio en euros: 230,80 €
#let eur(x) = {
  let r = calc.round(x, digits: 2)
  let ent = int(r)
  let cent = int(calc.round((r - ent) * 100))
  str(ent) + "," + (if cent < 10 { "0" } else { "" }) + str(cent) + " €"
}
