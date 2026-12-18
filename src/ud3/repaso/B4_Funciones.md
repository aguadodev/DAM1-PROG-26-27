# B4 · Funciones

A partir de este bloque, casi todos los ejercicios piden **una función con una firma concreta**. Normas:
- **No cambies la firma**: ni el nombre, ni el tipo de los parámetros, ni el tipo de retorno.
- La función **no lee de teclado ni escribe en pantalla**. Recibe los datos por parámetro y devuelve el resultado con `return`. Para probarla, llámala desde `main`.
- Los casos especiales van primero, con `return` inmediato (patrón **P6**).

Errores a vigilar: **17** (`println` en lugar de `return`), **18** (`Scanner` dentro de la función) y **19** (no compila).

---

## ★ Práctica directa

### B4.1 · Área del círculo
```java
static double areaCirculo(double radio)
```
Devuelve el área. Si el radio es negativo, devuelve `-1`.

Casos: `areaCirculo(1)` → `3.141592653589793` · `areaCirculo(0)` → `0.0` · `areaCirculo(-2)` → `-1.0`.

### B4.2 · ¿Es vocal?
```java
static boolean esVocal(char c)
```
Devuelve `true` si `c` es una vocal sin tilde, mayúscula o minúscula.

Casos: `'a'` → `true` · `'E'` → `true` · `'b'` → `false` · `'?'` → `false`.

> Puedes pasar `c` a minúscula y compararla con las cinco vocales, o usar `"aeiouAEIOU".indexOf(c) >= 0`.

### B4.3 · Máximo de tres
```java
static int maximo(int a, int b, int c)
```
Escribe primero `static int maximo(int a, int b)` y **reutilízala** para la de tres parámetros. Las dos funciones pueden llamarse igual (sobrecarga).

Casos: `maximo(3, 9, 5)` → `9` · `maximo(-1, -5, -2)` → `-1` · `maximo(4, 4, 4)` → `4`.

---

## ★★ Combinar ideas

### B4.4 · Suma de dígitos
```java
static int sumaDigitos(int n)
```
Casos: `sumaDigitos(1234)` → `10` · `sumaDigitos(0)` → `0` · `sumaDigitos(-56)` → `11`.

### B4.5 · Primos en un intervalo
```java
static boolean esPrimo(int n)
static int contarPrimos(int desde, int hasta)
```
`contarPrimos` debe **usar** `esPrimo`, no repetir su código.

Casos: `contarPrimos(1, 20)` → `8` · `contarPrimos(20, 1)` → `0` · `contarPrimos(13, 13)` → `1`.

### B4.6 · Revisión: cuatro funciones con un error cada una
Cada función tiene **un** error, distinto en cada una. Para cada función:
1. Di qué devuelve (o qué pasa) con la llamada indicada.
2. Explica el error.
3. Corrígela y comprueba la corrección.

```java
// a) esMultiplo(10, 5) debería devolver true
static boolean esMultiplo(int n, int d) {
    if (n % d == 0) {
        return true;
    }
}

// b) hipotenusa(3, 4) debería devolver 5.0
static double hipotenusa(double a, double b) {
    double h = a * a + b * b;
    Math.sqrt(h);
    return h;
}

// c) media(new int[] {1, 2}) debería devolver 1.5
static double media(int[] t) {
    int suma = 0;
    for (int i = 0; i < t.length; i++) suma += t[i];
    return suma / t.length;
}

// d) contarMayores(new int[] {5, 8, 2, 9}, 4) debería devolver 3
static int contarMayores(int[] t, int limite) {
    int cuenta = 0;
    for (int i = 0; i < t.length; i++) {
        if (t[i] > limite) cuenta++;
        System.out.println(cuenta);
    }
    return 0;
}
```

---

## ★★★ Nivel examen

### B4.7 · Máximo común divisor y mínimo común múltiplo
```java
static int mcd(int a, int b)
static int mcm(int a, int b)
```
Calcula el MCD con el **algoritmo de Euclides**: mientras `b != 0`, `(a, b) ← (b, a % b)`; el resultado es `a`. Calcula el MCM a partir del MCD: `a / mcd(a, b) * b`.

Casos: `mcd(12, 18)` → `6` · `mcm(12, 18)` → `36` · `mcd(7, 5)` → `1` · `mcd(0, 9)` → `9`.

### B4.8 · Números romanos
```java
static String aRomano(int n)
```
Para `n` entre 1 y 3999; fuera de ese rango, devuelve `""`. Usa dos arrays paralelos:
```java
int[]    valores = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
String[] simbolos = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
```
Casos: `4` → `"IV"` · `9` → `"IX"` · `14` → `"XIV"` · `1994` → `"MCMXCIV"` · `2026` → `"MMXXVI"` · `0` → `""`.
