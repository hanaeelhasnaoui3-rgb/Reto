// portada.typ
// Módulo reutilizable para la carátula de un documento.
//
// Uso básico (desde tu archivo principal):
//
//   #import "portada.typ": caratula
//
//   #caratula(
//     titulo: [tu titulo],
//     autores: ("Nombre Apellido",),
//     curso: "tu curso",
//     docente: "Prof. Fulano de Tal",
//     fecha: "15 de setiembre de 2026",
//   )
//
// Solo "titulo" es obligatorio — todo lo demás es opcional y se omite
// del layout si no lo pasas (no deja huecos vacíos).

// --- Fecha de hoy, calculada automáticamente en español ---
#let meses = ("enero","febrero","marzo","abril","mayo","junio","julio","agosto","setiembre","octubre","noviembre","diciembre")
#let hoy = datetime.today()
#let fecha-hoy = [#hoy.day() de #meses.at(hoy.month() - 1) de #hoy.year()]

#let caratula(
  titulo: none,        // content o string — obligatorio
  subtitulo: none,      // content o string — opcional
  logo: none,            // ruta a la imagen del logo, ej: "logo.png" — opcional
  logo-ancho: 3cm,       // ancho del logo — opcional
  institucion: none,    // string — opcional, ej: "Universidad XYZ"
  facultad: none,       // string — opcional, ej: "Facultad de Ingeniería"
  autores: (),          // array de strings, o un solo string — opcional
  curso: none,          // string — opcional
  docente: none,        // string — opcional
  fecha: fecha-hoy,     // string/content — opcional, por defecto la fecha de hoy
) = {
  assert(titulo != none, message: "caratula() necesita al menos `titulo:`")

  // Permite pasar un solo autor como string suelto, además de un array
  let lista-autores = if type(autores) == str { (autores,) } else { autores }

  align(center + horizon)[
    #box(width: 80%)[

      // --- Logo (opcional, siempre lo primero, centrado arriba) ---
      #if logo != none [
        #image(logo, width: logo-ancho)
        #v(0.6cm)
      ]

      // --- Institución / facultad (opcional, arriba del todo) ---
      #if institucion != none [
        #text(size: 13pt, weight: "bold")[#institucion]
        #v(0.15cm)
      ]
      #if facultad != none [
        #text(size: 11pt, fill: gray)[#facultad]
        #v(1cm)
      ]

      // --- Título ---
      #line(length: 100%, stroke: 1pt + rgb("#333333"))
      #v(0.5cm)
      #text(size: 26pt, weight: "bold", tracking: 0.5pt)[#titulo]
      #if subtitulo != none [
        #v(0.3cm)
        #text(size: 14pt, style: "italic", fill: gray)[#subtitulo]
      ]
      #v(0.5cm)
      #line(length: 100%, stroke: 1pt + rgb("#333333"))

      // --- Autor(es) ---
      #if lista-autores.len() > 0 [
        #v(2cm)
        #text(size: 11pt, fill: gray)[
          #if lista-autores.len() > 1 { "Autores" } else { "Autor" }
        ]
        #v(0.2cm)
        #for autor in lista-autores [
          #text(size: 13pt, weight: "bold")[#autor] \
        ]
      ]

      // --- Curso / docente ---
      #if curso != none or docente != none [
        #v(1.5cm)
        #if curso != none [
          #text(size: 11pt)[#curso]
        ]
        #if docente != none [
          #v(0.15cm)
          #text(size: 10pt, fill: gray)[#docente]
        ]
      ]

      // --- Fecha (siempre al final, abajo) ---
      #if fecha != none [
        #v(2cm)
        #text(size: 10pt)[#fecha]
      ]
    ]
  ]
  pagebreak()
}
