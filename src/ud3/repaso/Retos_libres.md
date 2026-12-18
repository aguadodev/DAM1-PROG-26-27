# Retos libres

Aquí no hay categorías, estrellas, firmas ni pistas, y los retos no están ordenados por dificultad. Igual que en un problema real, **decides tú**:
- qué datos necesitas y cómo los representas (variables, arrays, matrices, cadenas…);
- qué funciones vas a escribir, con qué parámetros y qué devuelven;
- qué casos de prueba demuestran que funciona.

**Para cada reto, entrega:**
1. Un comentario al principio con tu **plan**: qué funciones vas a escribir y qué hace cada una, en una línea por función.
2. Al menos **4 casos de prueba** escritos **antes** de programar: uno normal, uno mínimo, uno límite y uno «trampa».
3. El código, con `main` que ejecuta tus casos y muestra si cada uno es correcto.

Si un reto te bloquea más de 20 minutos, vuelve a leer [01_Patrones_y_errores.md](01_Patrones_y_errores.md) y pregúntate qué patrones se parecen al problema.

---

**R1 · Capicúas.** Un número es capicúa si se lee igual al revés (12321). Encuentra todos los capicúas de 4 cifras que también son múltiplos de 11. ¿Son todos? ¿Por qué?

**R2 · Sopa de letras.** Dada una matriz de letras y una palabra, indica si la palabra está escrita en horizontal (de izquierda a derecha) o en vertical (de arriba abajo) y en qué posición empieza. Después, admite también las dos direcciones al revés.

**R3 · Cambio de base.** Convierte números de decimal a binario y de binario a decimal **sin** usar los métodos de `Integer` que lo hacen. Después, de decimal a cualquier base entre 2 y 16.

**R4 · Próximos cumpleaños.** Tienes los nombres y las fechas de nacimiento de un grupo en dos arrays. Muestra los cumpleaños de los próximos 30 días, del más cercano al más lejano, con la edad que cumple cada uno.

**R5 · Criba.** Obtén todos los números primos menores que 1 000 000 tachando múltiplos en un array de `boolean`. Compara el tiempo con el de comprobar uno a uno si cada número es primo (`System.currentTimeMillis()`).

**R6 · Cuadrado mágico.** En un cuadrado mágico, todas las filas, columnas y las dos diagonales suman lo mismo, y aparecen todos los números del 1 a n² sin repetir. Comprueba si una matriz lo es.

**R7 · Histograma.** Lee una lista de notas enteras de 0 a 10 y dibuja un histograma **vertical** de asteriscos con el número de alumnos de cada nota.

**R8 · Separador de miles.** Escribe un entero con puntos de miles (`1234567` → `1.234.567`, `-1000` → `-1.000`, `999` → `999`) sin usar `printf` ni `String.format`.

**R9 · Vida en la rejilla.** En una rejilla de células vivas y muertas, cada célula viva sobrevive si tiene 2 o 3 vecinas vivas, y una muerta nace si tiene exactamente 3. Calcula la siguiente generación y muestra 10 generaciones seguidas de una rejilla de 10 × 10.

**R10 · Palabras distintas.** Dado un texto, muestra cada palabra distinta y cuántas veces aparece, sin distinguir mayúsculas y sin signos de puntuación. No puedes usar colecciones: solo arrays.

**R11 · Autobuses.** Un autobús sale cada 15 minutos desde las 7:00 hasta las 22:00. Dada una hora, indica cuánto falta para el siguiente y a qué hora sale. Si ya no quedan autobuses, indica a qué hora sale el primero del día siguiente.

**R12 · Rotar una imagen.** Una imagen en blanco y negro es una matriz de `boolean`. Gírala 90° a la derecha. ¿Qué pasa si no es cuadrada?

**R13 · Sudoku.** Comprueba si un sudoku resuelto de 9 × 9 es correcto: cada fila, cada columna y cada caja de 3 × 3 contiene los números del 1 al 9 sin repetir.

**R14 · La mejor semana.** Tienes las ventas diarias de un año en un array de 365 posiciones. Encuentra los 7 días consecutivos con más ventas y di qué fechas son, si el 1 de enero es el primer día.

**R15 · Generador de contraseñas.** Genera contraseñas aleatorias de la longitud pedida con al menos una mayúscula, una minúscula, un dígito y un símbolo de `"!@#$%&*"`, y comprueba con tu función del ejercicio de contraseña segura que todas lo cumplen.

**R16 · Cola del supermercado.** Simula una hora de una caja: cada minuto llega un cliente con una probabilidad del 30 %, y atender a cada cliente cuesta entre 1 y 4 minutos al azar. ¿Cuál es la cola máxima? ¿Cuánto espera de media un cliente? ¿Y con dos cajas?

**R17 · Texto justificado.** Dado un texto y un ancho de línea, reparte las palabras en líneas que no superen ese ancho. Después, añade espacios entre palabras para que cada línea, salvo la última, ocupe exactamente el ancho.

**R18 · Inventa el tuyo.** Piensa un problema de tu vida diaria (deportes, videojuegos, música, horarios…) que se resuelva con lo que sabes. Escribe el enunciado con 4 casos de prueba, como si fueras el profesor, y resuélvelo. Después pásaselo a un compañero.
