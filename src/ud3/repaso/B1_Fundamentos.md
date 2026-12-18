# B1 · Fundamentos: tipos, operadores, entrada y salida, `Math`

Patrones útiles: **P1** (leer un dato válido). Errores a vigilar: **13** (división entera) y **19** (no compila). Puedes consultarlos en [01_Patrones_y_errores.md](01_Patrones_y_errores.md).

---

## ★ Práctica directa

### B1.1 · Conversor de temperatura
Lee una temperatura en grados Celsius (`double`) y escríbela en Fahrenheit con **un decimal**: `F = C · 9/5 + 32`.

| Entrada | Salida |
|---|---|
| `0` | `32,0 ºF` |
| `36.6` | `97,9 ºF` |
| `-40` | `-40,0 ºF` |

> Ojo: en Java `9 / 5` vale `1`. Comprueba que tu fórmula no tiene una división entera escondida.

### B1.2 · Desglose de segundos
Lee una cantidad de segundos y escríbela en horas, minutos y segundos. Usa solo `/` y `%`.

| Entrada | Salida |
|---|---|
| `3725` | `1 h 2 min 5 s` |
| `59` | `0 h 0 min 59 s` |
| `86399` | `23 h 59 min 59 s` |

### B1.3 · Cambio en monedas
Lee un importe en **céntimos** (`int`) y calcula cuántas monedas de cada tipo se necesitan, usando siempre la mayor posible: 200, 100, 50, 20, 10, 5, 2 y 1 céntimos.

| Entrada | Salida |
|---|---|
| `388` | una moneda de cada tipo |
| `40` | 2 de 20 céntimos |
| `0` | ninguna moneda |

> Para pensar: ¿por qué se trabaja en céntimos (`int`) y no en euros (`double`)? Prueba `System.out.println(0.1 + 0.2);`.

---

## ★★ Combinar ideas

### B1.4 · División y porcentaje
Lee dos enteros `a` y `b` (`b ≠ 0`) y escribe con `printf`:
- el cociente entero y el resto;
- la división real con 2 decimales;
- qué porcentaje es `a` de `b`, con 1 decimal y el símbolo `%`.

| Entrada | Salida |
|---|---|
| `3 8` | `cociente 0, resto 3, división 0,38, porcentaje 37,5 %` |
| `7 2` | `cociente 3, resto 1, división 3,50, porcentaje 350,0 %` |

> Ojo: en `printf`, el símbolo `%` se escribe `%%`.

### B1.5 · Distancia entre dos puntos
Lee las coordenadas de dos puntos `(x1, y1)` y `(x2, y2)` y escribe la distancia entre ellos con 2 decimales: `√((x2−x1)² + (y2−y1)²)`. Usa `Math.sqrt` y `Math.pow`.

| Entrada | Salida |
|---|---|
| `0 0 3 4` | `5,00` |
| `1 2 2 3` | `1,41` |
| `-2 3 2 0` | `5,00` |

### B1.6 · Traducir fórmulas
Escribe en Java cada fórmula, guardando el resultado en una variable `double`, y compruébala con `a = 4`, `b = 2` y `r = 1`:

| Fórmula | Resultado con a = 4, b = 2, r = 1 |
|---|---|
| media de a y b | `3.0` |
| la mitad de la diferencia: (a − b) / 2 | `1.0` |
| área del círculo de radio r | `3.141592653589793` |
| hipotenusa de los catetos a y b | `4.47213595499958` |
| (a² + b²) / 2a | `2.5` |

> Ojo: `a - b / 2` no es `(a - b) / 2`, y `a² + b² / 2 * a` no es la última fórmula. La precedencia es la de las matemáticas, y los paréntesis no sobran nunca.

---

## ★★★ Nivel examen

### B1.7 · Ticket con IVA
Lee el nombre de un producto (puede tener espacios), su precio sin IVA y las unidades. Escribe un ticket **alineado** con `printf`:
```
Producto             Uds   Precio     Base
Cuaderno A4            3    10,00    30,00
                            IVA 21 %  6,30
                            TOTAL    36,30
```
> Ojo: después de `nextInt()` o `nextDouble()`, un `nextLine()` devuelve el resto de la línea anterior, que está vacío. Lee primero el nombre o vacía el buffer.

### B1.8 · Lectura robusta
Pide una edad entera entre 0 y 120 hasta que el dato sea válido.
- Si se escribe texto (`"veinte"`), captura `InputMismatchException`, avisa y vuelve a pedir.
- Si el número está fuera del rango, avisa y vuelve a pedir.
- Al final, escribe si es menor de edad, adulto (de 18 a 64) o jubilado (65 o más).

| Entradas sucesivas | Salida final |
|---|---|
| `veinte`, `-3`, `17` | `menor de edad` |
| `18` | `adulto` |
| `abc`, `150`, `65` | `jubilado` |

> Patrón P1. Comprueba que con `abc` el programa **no** entra en un bucle infinito.
