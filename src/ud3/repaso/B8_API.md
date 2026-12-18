# B8 · Clases básicas de la API

Clases envoltorio (`Integer`, `Double`, `Character`), `Math`, `Random` y fechas y horas (`LocalDate`, `LocalTime`, `LocalDateTime`, `Duration`, `Period`, `ChronoUnit`, `DateTimeFormatter`).

**Recuerda:**
- Las fechas y horas también son **inmutables**: `fecha.plusDays(1)` devuelve una fecha nueva. Igual que con `String`, hay que asignarla.
- Consulta la documentación oficial de la clase (*Javadoc*) cuando no recuerdes un método. Saber buscar en ella también es parte del repaso.

---

## ★ Práctica directa

### B8.1 · De texto a número
Lee una línea con `nextLine()` y conviértela a entero con `Integer.parseInt`. Si no es un número válido, captura `NumberFormatException` y vuelve a pedirla. Después escribe:
- el número, su doble y su representación en binario (`Integer.toBinaryString`);
- `Integer.MAX_VALUE` y el resultado de `Integer.MAX_VALUE + 1`.

¿Qué ha pasado con la última suma? Explícalo en un comentario.

| Entrada | Salida |
|---|---|
| `doce`, `12` | `12 · 24 · 1100` |
| `-5` | `-5 · -10 · 11111111111111111111111111111011` |

### B8.2 · Dos dados
Simula 10 000 lanzamientos de dos dados (`Random`, valores de 1 a 6) y cuenta cuántas veces sale cada suma, de 2 a 12, con un array de contadores. Escribe la tabla de frecuencias con el porcentaje de cada suma, con 1 decimal.

> `rnd.nextInt(6) + 1` da un valor de 1 a 6. ¿En qué posición del array guardas la suma 2? Una solución es un array de 13 posiciones y no usar las dos primeras. La suma más frecuente debería ser el 7 (alrededor del 16,7 %).

### B8.3 · Redondeos
Completa la tabla **sin ejecutar** y después compruébala con un programa:

| x | `Math.round(x)` | `Math.floor(x)` | `Math.ceil(x)` | `(int) x` |
|---|:-:|:-:|:-:|:-:|
| 2.5 | | | | |
| 2.7 | | | | |
| -2.5 | | | | |
| -2.7 | | | | |

Después escribe `static double redondear(double x, int decimales)`. Con ella, `redondear(3.14159, 2)` → `3.14` y `redondear(2.675, 0)` → `3.0`.

---

## ★★ Combinar ideas

### B8.4 · Edad exacta
Lee una fecha de nacimiento (día, mes y año) y escribe la edad exacta en años, meses y días a fecha de hoy, con `Period.between(nacimiento, LocalDate.now())`.

Con nacimiento el 1/3/2008 y fecha de hoy el 15/12/2026: `18 años, 9 meses y 14 días`.

> Para que el resultado se pueda comprobar, prueba también con una fecha fija en lugar de `LocalDate.now()`.

### B8.5 · Cuenta atrás
Escribe cuántos días faltan desde hoy hasta una fecha (`ChronoUnit.DAYS.between`) y qué día de la semana será (`getDayOfWeek`). Si la fecha ya ha pasado, escribe hace cuántos días fue.

Del 15/12/2026 al 19/6/2027: `faltan 186 días`.

### B8.6 · Horario de clases
Las clases empiezan a las 8:30, duran 50 minutos y hay un recreo de 20 minutos después de la tercera. Escribe el horario de las 6 sesiones con `LocalTime` y `plusMinutes`:
```
1.ª  08:30 - 09:20
2.ª  09:20 - 10:10
3.ª  10:10 - 11:00
     Recreo 11:00 - 11:20
4.ª  11:20 - 12:10
5.ª  12:10 - 13:00
6.ª  13:00 - 13:50
```
Después, lee una hora y escribe en qué sesión estamos, si es el recreo o si estamos fuera del horario. Por ejemplo, `10:45` → `3.ª sesión` y `13:50` → `fuera del horario`.

### B8.7 · Fechas en formato español
Lee una fecha escrita como `dd/MM/yyyy`, conviértela con `LocalDate.parse` y un `DateTimeFormatter`, y escríbela en formato largo en español:

`15/12/2026` → `martes, 15 de diciembre de 2026`.

Si el texto no es una fecha válida (`31/02/2026`, `hola`), captura `DateTimeParseException` y avisa.

> El patrón de salida es `"EEEE, d 'de' MMMM 'de' yyyy"`, con `Locale` español (`Locale.of("es", "ES")` en Java 19 o posterior). Para rechazar el 31 de febrero en lugar de corregirlo, el formateador necesita `ResolverStyle.STRICT`, y entonces el año se escribe `uuuu` en el patrón. Busca en la documentación qué significa cada cosa.

---

## ★★★ Nivel examen

### B8.8 · Calendario de un mes
Lee mes y año y dibuja el calendario de ese mes, con la semana empezando en lunes:
```
       febrero 2027
 Lu Ma Mi Ju Vi Sa Do
  1  2  3  4  5  6  7
  8  9 10 11 12 13 14
 15 16 17 18 19 20 21
 22 23 24 25 26 27 28
```
> `LocalDate.of(año, mes, 1).getDayOfWeek().getValue()` da 1 para el lunes y 7 para el domingo, así que sabes cuántos huecos dejar antes del día 1. `lengthOfMonth()` da los días del mes. Prueba también un mes que no empiece en lunes.

### B8.9 · Sorteo sin repetidos
```java
static int[] combinacion(Random rnd)
```
Devuelve 6 números distintos entre 1 y 49, ordenados de menor a mayor. Para no repetir, usa un `boolean[] usado` de 50 posiciones.
- En `main`, crea el `Random` con una semilla fija, `new Random(2026)`. Ejecuta dos veces: ¿salen los mismos números? ¿Por qué es útil para probar?
- Después, simula cuántos sorteos hacen falta, de media en 20 pruebas, para que salga una combinación con **3 números consecutivos** (por ejemplo, 7, 8 y 9).

### B8.10 · ¿Es un número válido?
```java
static boolean esNumero(String s)
```
**Sin** `parseInt` ni `parseDouble`: recorre el texto con `Character.isDigit`. Es un número válido si tiene un signo opcional (`+` o `-`) al principio, al menos un dígito y como mucho un punto decimal.

Casos: `"12"`, `"-3.5"`, `"+0.25"` y `".5"` → `true` · `""`, `"-"`, `"1.2.3"`, `"a1"`, `"5-"` y `"."` → `false`.

Después compara tus resultados con lo que hace `Double.parseDouble` en cada caso (con `try/catch`). ¿Coinciden todos?
