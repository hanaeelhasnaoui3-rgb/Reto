#import "portada.typ" : caratula
#import "template.typ": conf
// CODLY
#import "@preview/codly:1.3.0": *
#import "@preview/codly-languages:0.1.10": *
#show: codly-init.with()

#codly(languages: codly-languages,
number-format: none,
stroke: 1pt+gray)


// COLOCAR SIEMPRE EL TITULO
#let mi_titulo = "GymApp - Reto DAM"
#let mi_curso = "Sistemas Informáticos"
#let mi_autor = ("Hanae El Hasnaoui", "Hajar Nassit", "Mohammed Aouragh", "Bryan")
#let mi_centro = "Elorrieta Erreka Mari"
#let mi_docente = "Oier Arostegui"

// caratula
#caratula(
  titulo: mi_titulo,
  institucion: mi_centro,
  autores: (mi_autor),
  curso: mi_curso,
  docente: mi_docente,
  logo: "assets/logos/logo.svg"
)

// despues documento configuracion
#show: doc => conf(
  [#mi_curso],
  [#mi_titulo],
  doc
)


#show link: it => underline(
    text(fill: blue,
        weight: "bold",
        it)
)

#outline()
#pagebreak()


#import "ayudas.typ": *
#include "chapters/presupuesto.typ"
#pagebreak()
#include "chapters/red.typ"
#pagebreak()
#include "chapters/instalacion-windows.typ"
#pagebreak()
#include "chapters/usuarios-grupos.typ"
#pagebreak()
#include "chapters/carpetas-compartidas.typ"
#pagebreak()
#include "chapters/seguridad.typ"
#pagebreak()
#include "chapters/copias-seguridad.typ"
#pagebreak()
#include "chapters/conclusiones.typ"