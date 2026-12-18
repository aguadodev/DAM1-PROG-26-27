# B5 · Arrays

Es el bloque más importante del repaso. Patrones útiles: **P3**, **P5**, **P6**, **P7**, **P8** y **P9**. Errores a vigilar: **2** a **9**.

**Normas de este bloque:**
- Las funciones **no modifican** el array que reciben, salvo que el enunciado lo pida.
- Si el resultado es un array, debe tener el **tamaño exacto**: nada de ceros sobrantes.
- `null` → devuelve `null` (o el valor que indique el enunciado). Array vacío → resultado vacío.
- **No uses `java.util.Arrays`** salvo `Arrays.toString` para mostrar los resultados en `main`. Se trata de practicar los recorridos a mano.

---

## ★ Práctica directa

### B5.1 · Notas del grupo
En `main`, lee cuántos alumnos hay y sus notas (`double`) en un array. Escribe:
- la media con 2 decimales;
- cuántos aprobados hay (nota ≥ 5);
- las notas que están por encima de la media.

| Entrada | Salida |
|---|---|
| `4` / `3 7 8 6` | `media 6,00 · aprobados 3 · por encima: 7.0 8.0` |

### B5.2 · Array invertido
```java
static int[] invertido(int[] t)
```
Devuelve un array **nuevo** con los elementos en orden inverso. `t` no cambia.

Casos: `{1, 2, 3}` → `{3, 2, 1}` · `{7}` → `{7}` · `{}` → `{}` · `null` → `null`.

### B5.3 · Contar y buscar
```java
static int contar(int[] t, int valor)        // veces que aparece valor
static int primeraPosicion(int[] t, int valor) // -1 si no está
static int ultimaPosicion(int[] t, int valor)  // -1 si no está
```
Con `t = {4, 7, 4, 1, 4}`: `contar(t, 4)` → `3` · `primeraPosicion(t, 4)` → `0` · `ultimaPosicion(t, 4)` → `4` · `primeraPosicion(t, 9)` → `-1`.

> Para la última posición, recorre el array **de atrás hacia delante** y usa el patrón P7.

### B5.4 · Trazas
Sin ejecutarlo, escribe el contenido de `t` al final de cada fragmento. Después compruébalo.
```java
// a)
int[] t = new int[5];
for (int i = 0; i < t.length; i++) t[i] = i * i;

// b)
int[] t = {1, 1, 0, 0, 0};
for (int i = 2; i < t.length; i++) t[i] = t[i - 1] + t[i - 2];

// c)
int[] t = {5, 3, 8, 1};
for (int i = 0; i < t.length - 1; i++) {
    if (t[i] > t[i + 1]) {
        int aux = t[i]; t[i] = t[i + 1]; t[i + 1] = aux;
    }
}
```
> Para la c: ¿qué elemento queda siempre en la última posición? ¿Por qué el bucle llega solo hasta `t.length - 1`?

---

## ★★ Combinar ideas

### B5.5 · ¿Está ordenado?
```java
static boolean estaOrdenado(int[] t)   // de menor a mayor, admite iguales
```
Casos: `{1, 2, 2, 5}` → `true` · `{3, 1}` → `false` · `{7}` → `true` · `{}` → `true` · `{1, 2, 3, 0}` → `false`.

> En cuanto encuentres una pareja desordenada, `return false`. El `return true` va **después** del bucle (patrón P7).

### B5.6 · Filtrar pares
```java
static int[] pares(int[] t)
```
Devuelve un array con los números pares de `t`, en el mismo orden y con el **tamaño exacto**.

Casos: `{1, 2, 3, 4, 6}` → `{2, 4, 6}` · `{1, 3}` → `{}` · `{-2, 0, 5}` → `{-2, 0}`.

> Patrón P8: contar, crear y rellenar con un índice de escritura `j`.

### B5.7 · Quitar repetidos
```java
static int[] sinRepetidos(int[] t)
```
Devuelve los valores de `t` sin repetir, en el orden de su **primera** aparición.

Casos: `{3, 1, 3, 2, 1}` → `{3, 1, 2}` · `{5, 5, 5}` → `{5}` · `{}` → `{}`.

> Para cada elemento, ¿ya ha aparecido antes, en las posiciones `0..i-1`? Te sirve una función auxiliar `static boolean contiene(int[] t, int hasta, int valor)`.

### B5.8 · Racha más larga
```java
static int rachaMasLarga(int[] t)
```
Devuelve la longitud del grupo más largo de valores **consecutivos iguales**.

Casos: `{1, 1, 2, 2, 2, 1}` → `3` · `{4, 4, 1, 4}` → `2` · `{7}` → `1` · `{}` → `0` · `{2, 5, 5, 5, 5}` → `4`.

> El último caso comprueba la racha que acaba al final. El segundo, que no estás contando apariciones (el 4 aparece 3 veces).

### B5.9 · Frecuencias de dígitos
```java
static int[] frecuencias(int[] t)   // t contiene valores entre 0 y 9
```
Devuelve un array de **10 contadores**: la posición `d` guarda cuántas veces aparece `d` en `t`.

Casos: `{1, 3, 1, 9}` → `{0, 2, 0, 1, 0, 0, 0, 0, 0, 1}` · `{}` → diez ceros.

> No hacen falta 10 `if`: el propio valor es la posición del contador, `c[t[i]]++`.

### B5.10 · Rotar a la derecha
```java
static int[] rotarDerecha(int[] t, int k)
```
Devuelve un array nuevo con los elementos desplazados `k` posiciones a la derecha. Los que salen por el final entran por el principio.

Casos: `({1, 2, 3, 4}, 1)` → `{4, 1, 2, 3}` · `({1, 2, 3, 4}, 2)` → `{3, 4, 1, 2}` · `({1, 2, 3, 4}, 5)` → `{4, 1, 2, 3}` · `({}, 3)` → `{}`.

> El elemento `i` va a la posición `(i + k) % t.length`. ¿Qué pasa con `%` si el array está vacío?

---

## ★★★ Nivel examen

### B5.11 · Mezclar dos arrays ordenados
```java
static int[] mezclar(int[] a, int[] b)   // a y b ordenados de menor a mayor
```
Devuelve un array ordenado con todos los elementos de los dos. **No** se vale concatenar y ordenar después: recorre los dos a la vez con un índice para cada uno.

Casos: `({1, 4, 9}, {2, 3, 10, 11})` → `{1, 2, 3, 4, 9, 10, 11}` · `({}, {5})` → `{5}` · `({2, 2}, {2})` → `{2, 2, 2}`.

### B5.12 · Expandir (lo contrario de comprimir)
```java
static int[] expandir(int[] t)
```
`t` contiene parejas *valor, repeticiones*. Devuelve el array original.

Casos: `{5, 3, 2, 2}` → `{5, 5, 5, 2, 2}` · `{7, 1}` → `{7}` · `{}` → `{}` · `null` → `null` · `{4, 0, 1, 2}` → `{1, 1}`.

> Primero calcula el tamaño: la suma de las posiciones impares.

### B5.13 · Comprimir
```java
static int[] comprimir(int[] t)
```
Cada grupo de valores **consecutivos** iguales se sustituye por la pareja *valor, repeticiones*. Ahora que tienes el B5.12, comprueba que `expandir(comprimir(t))` devuelve un array igual a `t`.

Casos: `{5, 5, 5, 2, 2, 7, 5, 5}` → `{5, 3, 2, 2, 7, 1, 5, 2}` · `{3, 3, 1, 3}` → `{3, 2, 1, 1, 3, 1}` · `{9}` → `{9, 1}` · `{}` → `{}` · `null` → `null`.

> Patrones P8 y P9: cuenta primero los grupos (tamaño = 2 × grupos) y cierra el último grupo después del bucle.

### B5.14 · Segundo mayor
```java
static int segundoMayor(int[] t)
```
Devuelve el segundo valor **distinto** más grande. Si no existe, devuelve `Integer.MIN_VALUE`. Hazlo con un **solo recorrido** y sin ordenar.

Casos: `{4, 9, 2, 9, 7}` → `7` · `{5, 5}` → `Integer.MIN_VALUE` · `{-3, -1}` → `-3` · `{}` → `Integer.MIN_VALUE`.
