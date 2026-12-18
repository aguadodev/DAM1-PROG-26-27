# B3 · Bucles

Patrones útiles: **P2** (contador y acumulador), **P3** (máximo), **P4** (centinela) y **P5** (rachas). Para cada ejercicio, haz una **traza en papel** con la entrada más corta que se te ocurra: una columna por variable y una fila por vuelta.

---

## ★ Práctica directa

### B3.1 · Tabla de multiplicar
Lee un número `n` y escribe su tabla del 1 al 10 con este formato: `7 x 3 = 21`.

### B3.2 · Suma de pares en un intervalo
Lee dos enteros `a` y `b` y escribe la suma de los números pares entre ellos, **ambos incluidos**. Si `a > b`, intercámbialos antes.

| Entrada | Salida |
|---|---|
| `1 10` | `30` |
| `10 1` | `30` |
| `4 4` | `4` |
| `3 3` | `0` |

### B3.3 · Contar dígitos
Lee un entero y escribe cuántas cifras tiene, sin convertirlo a texto: divide entre 10 mientras sea distinto de 0.

| Entrada | Salida |
|---|---|
| `12345` | `5` |
| `0` | `1` |
| `-907` | `3` |

> El 0 es un caso especial: con `while (n != 0)` no se entra en el bucle.

### B3.4 · Centinela: positivos y negativos
Lee enteros hasta que se introduzca un `0`. Al final, escribe la media de los positivos (con 2 decimales) y cuántos negativos hubo. Si no hubo positivos, escribe `sin positivos`.

| Entrada | Salida |
|---|---|
| `4 -2 6 -1 5 0` | `media de positivos 5,00 · negativos: 2` |
| `-3 -3 0` | `sin positivos · negativos: 2` |
| `0` | `sin positivos · negativos: 0` |

> Patrón P4. Comprueba que el `0` final **no** se cuenta.

---

## ★★ Combinar ideas

### B3.5 · Máximo y su posición
Lee primero cuántos números vas a introducir (`n ≥ 1`) y después los `n` números. Escribe el máximo y la posición (empezando en 1) de su **primera** aparición.

| Entrada | Salida |
|---|---|
| `5` / `3 9 2 9 1` | `máximo 9 en la posición 2` |
| `3` / `-5 -2 -8` | `máximo -2 en la posición 2` |

> Si inicializas el máximo a 0, el segundo caso falla. Patrón P3.

### B3.6 · ¿Es primo?
Lee un entero y escribe si es primo. Sal del bucle **en cuanto** encuentres un divisor. Basta con probar los divisores hasta `√n`.

Casos: `1` → no · `2` → sí · `9` → no · `97` → sí · `0` → no · `-7` → no.

### B3.7 · Rachas de aciertos y fallos
Lee resultados de tiros (`1` = acierto, `0` = fallo) hasta un `-1`. Escribe la racha más larga de aciertos y la más larga de fallos.

| Entrada | Salida |
|---|---|
| `1 1 0 1 1 1 0 0 -1` | `aciertos: 3 · fallos: 2` |
| `0 0 0 -1` | `aciertos: 0 · fallos: 3` |
| `1 0 1 1 1 1 -1` | `aciertos: 4 · fallos: 1` |

> El tercer caso comprueba que la racha que llega **hasta el final** también cuenta. Patrón P5.

### B3.8 · PIN con tres intentos
El PIN correcto es `4321`. Pide el PIN hasta que se acierte o se fallen **3 veces seguidas**. Escribe `Acceso concedido` o `Tarjeta bloqueada`, y los intentos usados.

| Entradas | Salida |
|---|---|
| `1111 4321` | `Acceso concedido (2 intentos)` |
| `1 2 3` | `Tarjeta bloqueada (3 intentos)` |

> La condición del bucle tiene **dos** motivos para parar. Escríbela antes de escribir el cuerpo.

### B3.9 · Calculadora con menú
Con un `do-while`, muestra un menú (1 sumar, 2 restar, 3 multiplicar, 4 dividir, 0 salir). Pide dos números en cada operación y escribe el resultado. Si se intenta dividir entre 0, avisa sin terminar el programa. Si la opción no existe, avisa y vuelve a mostrar el menú.

---

## ★★★ Nivel examen

### B3.10 · Números perfectos
Un número es perfecto si es igual a la suma de sus divisores propios (6 = 1 + 2 + 3). Escribe todos los perfectos menores que 10 000.

Salida esperada: `6 28 496 8128`

### B3.11 · Adivina el número
El ordenador elige un número al azar entre 1 y 100 con `Random`. El jugador lo intenta adivinar y el programa responde `mayor`, `menor` o `¡correcto!`. Al final, escribe el número de intentos. Si el jugador escribe un número fuera de 1..100, el intento **no cuenta**.

### B3.12 · Tramo creciente más largo
Lee enteros hasta un `0`. Escribe la longitud del tramo **estrictamente creciente** más largo y su primer valor.

| Entrada | Salida |
|---|---|
| `3 5 7 2 4 6 8 1 0` | `longitud 4, empieza en 2` |
| `5 4 3 0` | `longitud 1, empieza en 5` |
| `1 2 2 3 4 0` | `longitud 3, empieza en 2` |
| `0` | `no hay datos` |

> Necesitas recordar el valor **anterior**, la longitud **actual** y la **mejor**, y el inicio del tramo actual y del mejor. Patrones P4 y P5.

### B3.13 · Pirámide de asteriscos
Lee `n` y dibuja una pirámide centrada de `n` filas. Para `n = 4`:
```
   *
  ***
 *****
*******
```
> En la fila `i` (empezando en 1) hay `n - i` espacios y `2 * i - 1` asteriscos. Dos bucles **dentro** de un bucle.
