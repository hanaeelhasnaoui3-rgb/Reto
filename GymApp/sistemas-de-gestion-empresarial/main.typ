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
#let mi_titulo = "Gym DAM - Reto 1"
#let mi_curso = "Sistemas de gestion empresarial"
#let mi_autor = ("Hanae", "Hajar", "Mohammed Aouragh", "Bryan")
#let mi_centro = "Elorrieta Erreka Mari"
#let mi_docente = "Iker Gutierrez Larraona"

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


= Convertir datos a excel

#include "capitulos/B1_1-Usuarios.typ"
#include "capitulos/B1_2-workouts-ejercicios-series.typ"
#include "capitulos/B1_3-Entrenamientos-XML.typ"
#include "capitulos/B1.4_El XMLdeAplicación.typ"
#include "capitulos/B1_4-Comprobacion.typ"
#include "capitulos/B2_ConsultasQUERY_Google Sheets.typ"
#include "capitulos/B3_Modelo datos_tablas dinámicas.typ"
#include "capitulos/B4.1— Añadir tus datos.typ"
#include "capitulos/B5-recalcular el tiempo previsto.typ"