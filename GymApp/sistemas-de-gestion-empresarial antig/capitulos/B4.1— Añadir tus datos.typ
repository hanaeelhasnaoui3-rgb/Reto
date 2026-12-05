= Bloque 4 — Añadir los datos de la aplicación e informe

== Añadir los datos

Se anexan las consultas Entrenamientos y Entrenamientos_app
en una nueva consulta llamada Entrenamientos_total.
La columna Origen permite distinguir los datos comunes
de los importados del XML de ejemplo.
#image("/assets/image-193.png")

#image("/assets/image-194.png")
#image("/assets/image-195.png")

#image("/assets/image-196.png")
#image("/assets/image-197.png")

#image("/assets/image-198.png")

#image("/assets/image-199.png")
#image("/assets/image-200.png")

=== Tabla dinámica por origen

Se crea una tabla dinámica a partir del Modelo de datos.
Se muestra el número de entrenamientos y el completado
medio por workout, diferenciando los orígenes app y comun.

#image("/assets/image-201.png")

#image("/assets/image-202.png")

#image("/assets/image-204.png")


#image("/assets/image-205.png")

#image("/assets/image-206.png")
La tabla dinámica confirma que se han integrado correctamente los 1.039 entrenamientos comunes y los 12 del XML de ejemplo, con un total de 1.051 registros. La columna Origen permite distinguir ambos conjuntos. El completado medio es del 89,58 % para el origen app y del 91,89 % para el origen comun.