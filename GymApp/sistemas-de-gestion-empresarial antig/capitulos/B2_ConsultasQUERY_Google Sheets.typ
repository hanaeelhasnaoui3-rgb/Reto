== Bloque 2 — Consultas QUERY (Google Sheets)

Este bloque documenta las diez consultas solicitadas en la guia. Las formulas de referencia estan adaptadas a la hoja `historico` del trabajo (A workout, B nivel, G usuario, H segundos, I completado numerico, J fecha real). Las capturas originales se conservan y no se han alterado.

#image("../assets/image-81.png")
#image("../assets/image-82.png")

=== Consulta 1: Workouts de nivel 2 o inferior

Se muestran el nombre y el nivel de los workouts con nivel igual o inferior a 2, ordenados por nivel.

#image("../assets/image-83.png")

*Formula de referencia (Google Sheets):*

```text
=QUERY(Workouts!A:D;"SELECT A,C WHERE C<=2 ORDER BY C";1)
```

*Respuesta escrita:* Completar con los nombres y cifras exactos de Google Sheets. No se inventan datos a partir de las capturas.

=== Consulta 2: Entrenamientos completados al 100 %

Se filtran los registros cuyo porcentaje de completado es 100. En la hoja historico, la columna I contiene la conversion numerica del porcentaje.

#image("../assets/image-84.png")

*Formula de referencia (Google Sheets):*

```text
=QUERY(historico!A:J;"SELECT * WHERE I=100";1)
```

*Respuesta escrita:* Completar con los nombres y cifras exactos de Google Sheets. No se inventan datos a partir de las capturas.

=== Consulta 3: Numero de entrenamientos por workout

Se cuenta cuantas veces aparece cada workout en el historico, ordenando de mayor a menor.

#image("../assets/image-86.png")

*Formula de referencia (Google Sheets):*

```text
=QUERY(historico!A:J;"SELECT A,COUNT(A) WHERE A IS NOT NULL GROUP BY A ORDER BY COUNT(A) DESC LABEL COUNT(A) 'Total entrenamientos'";1)
```

*Respuesta escrita:* Completar con los nombres y cifras exactos de Google Sheets. No se inventan datos a partir de las capturas.

=== Consulta 4: Media del tiempo total por workout

Se calcula la media del tiempo de cada workout usando la columna auxiliar H (segundos).

#image("../assets/image-87.png")

*Formula de referencia (Google Sheets):*

```text
=QUERY(historico!A:J;"SELECT A,AVG(H) WHERE H IS NOT NULL GROUP BY A LABEL AVG(H) 'Tiempo medio (segundos)'";1)
```

*Respuesta escrita:* Completar con los nombres y cifras exactos de Google Sheets. No se inventan datos a partir de las capturas.

=== Consulta 5: Media del porcentaje completado por nivel

Se agrupan los entrenamientos por nivel y se calcula el promedio de completado con la columna numerica I.

#image("../assets/image-88.png")

*Formula de referencia (Google Sheets):*

```text
=QUERY(historico!A:J;"SELECT B,AVG(I) WHERE I IS NOT NULL GROUP BY B LABEL AVG(I) 'Completado medio (%)'";1)
```

*Respuesta escrita:* Completar con los nombres y cifras exactos de Google Sheets. No se inventan datos a partir de las capturas.

=== Consulta 6: Numero de series y duracion por ejercicio

Se agrupan las series por Workout (A) y Ejercicio (B), contando series y sumando su duracion.

#image("../assets/image-89.png")

*Formula de referencia (Google Sheets):*

```text
=QUERY(Series!A:E;"SELECT A,B,COUNT(C),SUM(E) WHERE A IS NOT NULL AND B IS NOT NULL GROUP BY A,B LABEL COUNT(C) 'Numero de series',SUM(E) 'Duracion total'";1)
```

*Respuesta escrita:* Completar con los nombres y cifras exactos de Google Sheets. No se inventan datos a partir de las capturas.

=== Consulta 7: Cinco entrenamientos mas largos

Se muestran usuario, workout y tiempo total de los cinco registros mas largos; no se agrupan por workout.

#image("../assets/image-90.png")

*Formula de referencia (Google Sheets):*

```text
=QUERY(historico!A:J;"SELECT G,A,H WHERE H IS NOT NULL ORDER BY H DESC LIMIT 5 LABEL G 'Usuario',A 'Workout',H 'Tiempo (segundos)'";1)
```

*Respuesta escrita:* Completar con los nombres y cifras exactos de Google Sheets. No se inventan datos a partir de las capturas.

=== Consulta 8: Numero de entrenamientos por mes

#image("/assets/image-95.png")

*Formula de referencia (Google Sheets):*

```text
=QUERY(historico!A:J;"SELECT YEAR(J),MONTH(J),COUNT(A) WHERE J IS NOT NULL GROUP BY YEAR(J),MONTH(J) ORDER BY YEAR(J),MONTH(J) LABEL YEAR(J) 'Año',MONTH(J) 'Mes (0=enero)',COUNT(A) 'Total entrenamientos'";1)
```

*Respuesta escrita:* Completar con los nombres y cifras exactos de Google Sheets. No se inventan datos a partir de las capturas.

=== Consulta 9: Workouts realizados mas de 80 veces

La consulta interior cuenta los entrenamientos por workout y la exterior filtra los totales superiores a 80.

#image("../assets/image-93.png")

*Formula de referencia (Google Sheets):*

```text
=QUERY(QUERY(historico!A:J;"SELECT A,COUNT(A) WHERE A IS NOT NULL GROUP BY A LABEL COUNT(A) ''";1);"SELECT Col1,Col2 WHERE Col2>80 LABEL Col1 'Workout',Col2 'Total entrenamientos'";1)
```

*Respuesta escrita:* Completar con los nombres y cifras exactos de Google Sheets. No se inventan datos a partir de las capturas.

=== Consulta 10: Usuarios con al menos 30 entrenamientos

La consulta interior cuenta entrenamientos por usuario y la exterior conserva los usuarios con 30 o mas.

#image("../assets/image-94.png")

*Formula de referencia (Google Sheets):*

```text
=QUERY(QUERY(historico!A:J;"SELECT G,COUNT(A) WHERE G IS NOT NULL AND A IS NOT NULL GROUP BY G LABEL COUNT(A) ''";1);"SELECT Col1,Col2 WHERE Col2>=30 LABEL Col1 'Usuario',Col2 'Total entrenamientos'";1)
```

*Respuesta escrita:* Completar con los nombres y cifras exactos de Google Sheets. No se inventan datos a partir de las capturas.

