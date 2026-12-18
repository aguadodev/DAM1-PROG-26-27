# B2 · Condicionales

Errores a vigilar: **12** (`||` frente a `&&`) y **14** (`>` frente a `>=`). En cada ejercicio, **prueba el valor exacto de cada límite**: es donde están casi todos los fallos.

---

## ★ Práctica directa

### B2.1 · Par, impar y signo
Lee un entero y escribe si es par o impar y si es positivo, negativo o cero.

| Entrada | Salida |
|---|---|
| `7` | `impar y positivo` |
| `-4` | `par y negativo` |
| `0` | `par y cero` |
| `-3` | `impar y negativo` |

> Ojo: `-3 % 2` vale `-1`, no `1`. ¿Tu condición de impar funciona con negativos?

### B2.2 · El mayor de tres
Lee tres enteros y escribe el mayor, **sin usar `Math.max`**. Si hay empate en el máximo, indícalo.

| Entrada | Salida |
|---|---|
| `3 9 5` | `9` |
| `9 9 1` | `9 (empate)` |
| `-1 -5 -2` | `-1` |

### B2.3 · Calificación
Lee una nota (`double`) y escribe la calificación:

| Nota | Calificación |
|---|---|
| menor que 5 | Suspenso |
| de 5 a menos de 6 | Aprobado |
| de 6 a menos de 7 | Bien |
| de 7 a menos de 9 | Notable |
| de 9 a 10 | Sobresaliente |
| menor que 0 o mayor que 10 | Nota no válida |

Casos: `4.99` → Suspenso · `5` → Aprobado · `6.5` → Bien · `9` → Sobresaliente · `10` → Sobresaliente · `10.5` → Nota no válida · `-1` → Nota no válida.

> Con `else if` ordenados de menor a mayor, cada condición solo necesita **un** límite.

---

## ★★ Combinar ideas

### B2.4 · Año bisiesto
Un año es bisiesto si es divisible entre 4 y no entre 100, **o** si es divisible entre 400. Escribe una sola expresión booleana.

| Entrada | Salida |
|---|---|
| `2024` | `bisiesto` |
| `1900` | `no bisiesto` |
| `2000` | `bisiesto` |
| `2026` | `no bisiesto` |

### B2.5 · Aparcamiento
Lee los minutos de estancia (> 0) y calcula el importe:
- la primera hora (o fracción) cuesta 2,00 €;
- cada hora o fracción siguiente, 1,50 €;
- el máximo diario es de 15,00 €.

| Minutos | Importe |
|---|---|
| `45` | `2,00 €` |
| `60` | `2,00 €` |
| `61` | `3,50 €` |
| `150` | `5,00 €` |
| `600` | `15,00 €` |

> «Hora o fracción» significa redondear hacia arriba: con enteros, `(minutos + 59) / 60`, o con `Math.ceil`.

### B2.6 · Descuentos
Una tienda aplica un 5 % de descuento a las compras **a partir de** 50 € y un 10 % a las que **superan** 100 €. Escribe el porcentaje de descuento que corresponde a un importe.

| Importe | Descuento |
|---|---|
| `49.99` | `0 %` |
| `50` | `5 %` |
| `100` | `5 %` |
| `100.01` | `10 %` |

> «A partir de» es `>=` y «superan» es `>`. Este ejercicio solo sale bien si pruebas el 50 y el 100.

---

## ★★★ Nivel examen

### B2.7 · ¿Fecha válida?
Lee día, mes y año y escribe si la fecha existe, **sin usar `LocalDate`**. Usa un `switch` para los días de cada mes y la condición del B2.4 para febrero.

| Entrada | Salida |
|---|---|
| `29 2 2024` | `válida` |
| `29 2 2026` | `no válida` |
| `31 4 2026` | `no válida` |
| `31 12 2026` | `válida` |
| `0 5 2026` | `no válida` |
| `15 13 2026` | `no válida` |

### B2.8 · Piedra, papel o tijera
El jugador escribe `piedra`, `papel` o `tijera` (en mayúsculas o minúsculas). El ordenador elige al azar con `Random`. Escribe las dos jugadas y el resultado: gana el jugador, gana el ordenador o empate.
- Si el jugador escribe otra cosa, escribe `jugada no válida`.
- Resuelve quién gana con un `switch` o con una tabla, **sin** escribir los 9 casos con `if` encadenados.

> Pista: si numeras las jugadas 0 = piedra, 1 = papel, 2 = tijera, el jugador A gana cuando `(a - b + 3) % 3 == 1`. Compruébalo en una tabla de 3×3.
