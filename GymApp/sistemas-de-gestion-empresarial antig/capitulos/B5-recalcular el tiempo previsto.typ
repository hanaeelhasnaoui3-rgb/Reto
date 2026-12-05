= Bloque 5. Comprobación del tiempo previsto

== Objetivo
Recalcular el tiempo previsto de cada workout a partir de sus series y descansos, y compararlo con el valor almacenado en el histórico. Según la regla del ejercicio:

PrevistoCalculado = suma de la duración de todas las series + suma del descanso del ejercicio por cada serie

==  Power Query y crear una referencia
#image("/assets/image-146.png")

==  Agrupar por workout

Seleccionar Inicio → Agrupar por → Avanzado y configurar:

#image("/assets/image-143.png")


#image("/assets/image-148.png")

#image("/assets/image-149.png")

==  Calcular PrevistoCalculado

#image("/assets/image-150.png")

#image("/assets/image-151.png")

#image("/assets/image-152.png")

#image("/assets/image-153.png")

== Calcular la diferencia
Seleccionar Agregar columna → Columna personalizada. Nombre: Diferencia. Fórmula:

[TiempoPrevisto] - [PrevistoCalculado]
#image("/assets/image-156.png")

#image("/assets/image-157.png")

== Filtrar y contar los errores

#image("/assets/image-159.png")

#image("/assets/image-160.png")

Se han detectado 9 entrenamientos con un tiempo previsto incorrecto al filtrar los registros cuya Diferencia ≠ 0. Las desviaciones van de −60 a +120 segundos.

Estos errores pueden mostrar al usuario una duración estimada incorrecta y distorsionar las comparaciones entre el tiempo real y el previsto. Se recomienda revisar el cálculo y el almacenamiento del tiempo previsto en la aplicación.
#image("/assets/image-161.png")


