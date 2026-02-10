- BC3- COLECCIONES, FICHEROS Y ENTRADA/SALIDA
- ITERADORES

Filtrado de Menores de Edad

Programa en Java que gestiona una lista de objetos tipo "Persona" y aplica una lógica de limpieza basada en la edad.

🚀 Funcionalidades
- Gestión de Objetos: Maneja una colección de instancias con atributos de nombre y edad.
- Criterio de Mayoría de Edad: Identifica y mantiene exclusivamente a las personas con 18 años o más.
- Eliminación Dinámica: Procesa la lista de forma que los menores de edad son removidos automáticamente.
- Reporte en Consola: Muestra la comparativa de la lista antes y después del filtrado.

🛠️ Estructura técnica
- El programa utiliza un diseño modular y herramientas de iteración segura:
- ArrayList<Persona>: Estructura de datos para el almacenamiento dinámico.
- Iterator<Persona>: Empleado para recorrer y modificar la colección sin riesgo de excepciones por modificación concurrente.
- Método estático EliminarMenores18: Encapsula la lógica de negocio para mejorar la legibilidad del código.
