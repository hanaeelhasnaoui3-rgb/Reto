#let conf(title_header, titulo_documento, doc) = {
  set page(
    paper: "a4",
    header: {
      table(
        align: horizon,
        stroke: none,
        inset: 0pt,
        columns: (50%, 50%),
        align(left, [#image("assets/logos/logo-y-texto.svg", height: 0.45cm)]),
        align(right, [#box(
          image("assets/logos/logo.svg", height: 0.45cm),
        ) #title_header]),
      )
    },
    columns: 1,
    numbering: "1",
  )

  set document(
    title: titulo_documento
  )

  set heading(
    numbering: "1.",
  )

  // idioma
  set text(lang: "es")

  set par(
    justify: true
  )

  doc
}
