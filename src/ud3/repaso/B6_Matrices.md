# B6 · Matrices

Patrón útil: **P10**. Errores a vigilar: **3**, **4** y **7** (reiniciar al cambiar de fila) y **20** (orden `{fila, columna}`).

**Normas de este bloque:**
- En el bucle interior usa `m[i].length`, no `m[0].length`: así funciona también con matrices irregulares.
- Para mostrar una matriz al probar: `System.out.println(Arrays.deepToString(m));`.
- `null` o matriz vacía (`new int[0][0]`) → el valor que indique cada ejercicio, sin excepciones.

---

## ★ Práctica directa

### B6.1 · Matriz aleatoria
En `main`, lee el número de filas y de columnas, crea una matriz `int[][]` con valores aleatorios entre 0 y 9 (`Random`) y muéstrala **alineada**, una fila por línea. Al final, escribe la suma de todos los valores.

### B6.2 · Sumas por filas y por columnas
```java
static int[] sumaFilas(int[][] m)
static int[] sumaColumnas(int[][] m)   // m rectangular
```
Con `m = {{1, 2, 3}, {4, 5, 6}}`: `sumaFilas(m)` → `{6, 15}` · `sumaColumnas(m)` → `{5, 7, 9}`.

> ¿Cuántos elementos tiene cada resultado? Fíjate en que el de filas mide `m.length` y el de columnas, `m[0].length`.

### B6.3 · Traspuesta
```java
static int[][] traspuesta(int[][] m)   // m rectangular
```
Las filas pasan a ser columnas.

Casos: `{{1, 2, 3}, {4, 5, 6}}` → `{{1, 4}, {2, 5}, {3, 6}}` · `{{7}}` → `{{7}}`.

---

## ★★ Combinar ideas

### B6.4 · Diagonales y simetría
```java
static int sumaDiagonalPrincipal(int[][] m)   // m cuadrada
static int sumaDiagonalSecundaria(int[][] m)
static boolean esSimetrica(int[][] m)         // m[i][j] == m[j][i] para todo i, j
```
Con `m = {{1, 2, 3}, {2, 5, 4}, {3, 4, 9}}`: diagonal principal → `15` · secundaria → `11` · `esSimetrica(m)` → `true`. Con `{{1, 2}, {3, 1}}`, `esSimetrica` → `false`.

> En la diagonal secundaria, la columna de la fila `i` es `n - 1 - i`.

### B6.5 · Posición del máximo
```java
static int[] posicionMaximo(int[][] m)
```
Devuelve `{fila, columna}` de la **primera** aparición del máximo, recorriendo por filas. Si `m` es `null` o no tiene ningún elemento, devuelve `null`.

Casos: `{{3, 8}, {8, 1}}` → `{0, 1}` · `{{-5, -2}, {-9, -2}}` → `{0, 1}` · `{{}, {4}}` → `{1, 0}` · `{}` → `null`.

> El tercer caso tiene una fila vacía: no puedes inicializar el máximo con `m[0][0]`.

### B6.6 · Matrices irregulares
```java
static int[] longitudes(int[][] m)
static int sumaTotal(int[][] m)
```
Con `m = {{1, 2}, {}, {3, 4, 5}}`: `longitudes(m)` → `{2, 0, 3}` · `sumaTotal(m)` → `15`.

### B6.7 · Plazas de aparcamiento
Un aparcamiento se representa con `boolean[][] plazas`: cada fila es una planta, cada columna una plaza, y **`true` = ocupada**.
```java
static int[] libresPorPlanta(boolean[][] plazas)
static int[] primeraLibre(boolean[][] plazas)   // {planta, plaza} o null
```
Con
```java
boolean[][] p = {
    {true,  true,  true},
    {true,  false, false},
    {false, true,  true}
};
```
`libresPorPlanta(p)` → `{0, 2, 1}` · `primeraLibre(p)` → `{1, 1}`. Si todas las plazas están ocupadas, `primeraLibre` → `null`.

> Antes de escribir código, subraya qué significa `true`.

---

## ★★★ Nivel examen

### B6.8 · Tres en raya
```java
static char ganador(char[][] t)   // 3x3 con 'X', 'O' o ' '
```
Devuelve `'X'` u `'O'` si ese jugador tiene una fila, una columna o una diagonal completa, y `' '` si no hay ganador.

Casos:
- `{{'X','X','X'}, {'O','O',' '}, {' ',' ',' '}}` → `'X'`
- `{{'O','X',' '}, {'O','X',' '}, {'O',' ','X'}}` → `'O'`
- `{{'X','O',' '}, {' ','X','O'}, {' ',' ','X'}}` → `'X'`
- `{{'X','O','X'}, {'X','O','O'}, {'O','X','X'}}` → `' '`

> Cuidado con la casilla vacía: tres `' '` en línea **no** son una victoria.

### B6.9 · Sensores vecinos
Una rejilla `boolean[][] alarma` indica qué sensores han saltado (`true`).
```java
static int[][] vecinosActivos(boolean[][] alarma)
```
Devuelve una matriz del mismo tamaño en la que cada casilla contiene **cuántos de sus 8 vecinos** están activos (sin contarse a sí misma).

Con `{{true, false, false}, {false, false, true}}` el resultado es `{{0, 2, 1}, {1, 2, 0}}`.

> Los bordes son la trampa: recorre los desplazamientos `-1..1` en fila y columna y comprueba que la posición vecina existe antes de leerla.

### B6.10 · Recorrido en espiral
```java
static int[] espiral(int[][] m)   // m rectangular
```
Devuelve los elementos recorriendo la matriz en espiral, en el sentido de las agujas del reloj y empezando por `m[0][0]`.

Casos:
- `{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}` → `{1, 2, 3, 6, 9, 8, 7, 4, 5}`
- `{{1, 2, 3, 4}, {5, 6, 7, 8}}` → `{1, 2, 3, 4, 8, 7, 6, 5}`
- `{{1}, {2}, {3}}` → `{1, 2, 3}`

> Lleva cuatro límites (`arriba`, `abajo`, `izquierda`, `derecha`) y estréchalos después de recorrer cada lado.
