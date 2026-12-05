== El XML de tu aplicación
Se utiliza el fichero historico_ejemplo.xml facilitado por el profesorado, como alternativa permitida mientras no se dispone del XML exportado por la aplicación.

Se importa mediante Datos → Obtener datos → Desde archivo → Desde XML. A continuación, se expanden los entrenamientos y se adaptan los nombres y tipos de las columnas al modelo común.

Los tiempos originales, expresados en mm:ss, se convierten a segundos. Se añade la columna Origen con el valor "app" y se obtiene el mes a partir de Fecha.
#image("/assets/image-126.png")
#image("/assets/image-127.png")
#image("/assets/image-128.png")
#image("/assets/image-129.png")
#image("/assets/image-130.png")
#image("/assets/image-131.png")
#image("/assets/image-132.png")
#image("/assets/image-133.png")
#image("/assets/image-162.png")
#image("/assets/image-163.png")
#image("/assets/image-164.png")

#image("/assets/image-166.png")
La consulta se denomina Entrenamientos_app y contiene 12 entrenamientos del usuario 7. Sus columnas finales son: Usuario, Workout, Nivel, Fecha, TiempoTotal, TiempoPrevisto, Completado, Origen y Mes.

Se carga como Solo crear conexión para utilizarla posteriormente en la consulta Entrenamientos_total.
== 1.5 El JSON de tu aplicación (en el Sprint 2)
Se importa el fichero json-SGE.json de la aplicación y se crea la consulta Gimnasio_json_app.

Se expanden sucesivamente las listas de workouts, ejercicios y series hasta obtener una fila por serie. Después se adaptan los nombres de las columnas al esquema de Gimnasio_json.

El campo videoUrl se renombra como video y el campo tiempo de cada serie como series.duracion. El nombre de la serie se genera a partir de su número. Como el JSON no incluye una descripción del ejercicio, ejercicios.descripcion se completa con null.

En este JSON, el descanso se almacena por serie. Se conserva el valor de cada fila en ejercicios.descanso para mantener la suma correcta de los tiempos. Esta diferencia debe tenerse en cuenta si posteriormente se crea una tabla con una sola fila por ejercicio.

La consulta se carga como Solo crear conexión.
#image("/assets/image-167.png")
#image("/assets/image-168.png")
#image("/assets/image-137.png")
#image("/assets/image-169.png")
#image("/assets/image-170.png")
#image("/assets/image-174.png")

==  Comprobación:
=== Comprobación del número de workouts:

Para comprobar el número de workouts sin modificar la consulta original, se ha creado una referencia de Gimnasio_json_app, denominada Control_Workouts_app.

En esta consulta se conserva únicamente el identificador del workout, se eliminan los duplicados y se cuentan las filas. Así, cada workout se cuenta una sola vez, aunque aparezca repetido por sus ejercicios y series.


#image("/assets/image-175.png")
#image("/assets/image-176.png")
#image("/assets/image-177.png")
#image("/assets/image-179.png")
#image("/assets/image-180.png")
Tras eliminar los identificadores duplicados y contar las filas, se obtienen 19 workouts distintos.

=== Comprobación del número de ejercicios:

Se crea una referencia de Gimnasio_json_app llamada Control_Ejercicios_app. Se conservan los identificadores del workout (Value.id) y del ejercicio (ejercicios. id), se eliminan las combinaciones duplicadas y se cuentan las filas.

Así, cada ejercicio se cuenta una sola vez dentro de su workout, aunque tenga varias series

#image("/assets/image-181.png")
#image("/assets/image-182.png")
#image("/assets/image-183.png")
#image("/assets/image-184.png")

Tras eliminar las combinaciones duplicadas de workout y ejercicio, se obtienen 54 ejercicios dentro de los 19 workouts.

=== Comprobación del número de series

Se crea una referencia de Gimnasio_json_app llamada Control_Series_app. Como cada fila corresponde a una serie, se cuentan las filas directamente, sin eliminar duplicados.
#image("/assets/image-185.png")
Al contar las filas de la consulta, se obtienen 137 series.
#image("/assets/image-186.png")

#image("/assets/image-188.png")

#image("/assets/image-189.png")

=== Conclusión

Los recuentos obtenidos en Power Query coinciden con los datos de la aplicación: 19 workouts, 54 ejercicios y 137 series.

==  Comprobación de los datos comunes

Las consultas de los ficheros comunes contienen 60 usuarios,
14 workouts, 42 ejercicios y 1.039 entrenamientos, coincidiendo
con las cantidades indicadas en la guía.

Fecha es de tipo Fecha y hora. TiempoTotal, TiempoPrevisto
y Completado son numéricos. Los tiempos están expresados
en segundos.

El libro se guarda con el nombre GymApp_datos.xlsx.
#image("/assets/image-192.png")