# B7 · Cadenas y `Character`

Patrones útiles: **P11** (recorrer palabras) y **P12** (construir con separadores). Errores a vigilar: **1** (los `String` son inmutables), **11** (`equals`), **15** (espacio final) y **16** (`replace` global).

**Recuerda:**
- Un `String` **no cambia nunca**. `trim()`, `toUpperCase()`, `replace()`, `substring()`… devuelven una cadena **nueva**: asígnala.
- `s.charAt(i)` devuelve un `char`. Para trabajar con letras: `Character.isLetter`, `isDigit`, `isUpperCase`, `toUpperCase`, `toLowerCase`…
- Al probar, muestra los resultados entre corchetes, `"[" + r + "]"`, para ver los espacios sobrantes.

---

## ★ Práctica directa

### B7.1 · Contar vocales
```java
static int contarVocales(String s)   // vocales sin tilde, mayúsculas o minúsculas
```
Casos: `"Programacion"` → `5` · `"AEIOU"` → `5` · `"xyz"` → `0` · `""` → `0` · `null` → `0`.

> Reutiliza `esVocal` del B4.2.

### B7.2 · Invertir
```java
static String invertir(String s)
```
Casos: `"hola"` → `"aloh"` · `"a"` → `"a"` · `""` → `""`.

### B7.3 · Palíndromo
```java
static boolean esPalindromo(String s)
```
Ignora mayúsculas y espacios.

Casos: `"Anita lava la tina"` → `true` · `"reconocer"` → `true` · `"Java"` → `false` · `""` → `true`.

> Puedes compararlo con su inverso (B7.2), o mejor: dos índices, uno desde cada extremo, que avanzan hacia el centro.

### B7.4 · Trazas de inmutabilidad
Sin ejecutarlo, escribe qué imprime cada línea. Después compruébalo y **corrige** las líneas que no hacen lo que parece que querían hacer.
```java
String s = "  Hola Mundo  ";
s.trim();
System.out.println("[" + s + "]");                 // 1
String t = s.trim().toLowerCase();
System.out.println("[" + t + "]");                 // 2
t.replace("o", "0");
System.out.println("[" + t + "]");                 // 3
char c = t.charAt(0);
Character.toUpperCase(c);
System.out.println(c);                             // 4
System.out.println(t.substring(0, 4) + "!");       // 5
System.out.println(t.equals("hola mundo") + " " + t.length());   // 6
```

---

## ★★ Combinar ideas

### B7.5 · Iniciales
```java
static String iniciales(String nombre)
```
Devuelve las iniciales en mayúscula, sin espacios. Tiene que funcionar con espacios al principio, al final y repetidos.

Casos: `"  ana   maría lópez "` → `"AML"` · `"José"` → `"J"` · `"   "` → `""` · `null` → `""`.

### B7.6 · Contar palabras
```java
static int contarPalabras(String s)
```
Casos: `"  hola   que tal "` → `3` · `"una"` → `1` · `""` → `0` · `"     "` → `0`.

> Hazlo de dos formas: con `split` (P11, saltando las vacías) y carácter a carácter, contando los **comienzos** de palabra.

### B7.7 · Capitalizar
```java
static String capitalizar(String palabra)
```
Devuelve la palabra con la primera letra en mayúscula y el resto en minúscula.

Casos: `"jAVA"` → `"Java"` · `"é"` → `"É"` · `"ÁLVARO"` → `"Álvaro"` · `""` → `""`.

> `substring(0, 1)` y `substring(1)`. ¿Qué pasa con `""`?

### B7.8 · Contraseña segura
```java
static boolean esSegura(String p)
```
Es segura si tiene al menos 8 caracteres, una mayúscula, una minúscula y un dígito.

Casos: `"Abc12345"` → `true` · `"abc12345"` → `false` · `"Abcdefgh"` → `false` · `"Ab1"` → `false` · `null` → `false`.

> Tres banderas `boolean` que se ponen a `true` dentro de un único recorrido.

### B7.9 · Quitar espacios sobrantes, sin `split` ni `trim`
```java
static String limpiarEspacios(String s)
```
Quita los espacios del principio y del final, y deja **uno** entre palabras. Recorre carácter a carácter.

Casos: `"  a   b  c "` → `"a b c"` · `"hola"` → `"hola"` · `"   "` → `""`.

> Añade el espacio **antes** de cada palabra salvo la primera (P12), y no después de cada palabra.

### B7.10 · Letra del DNI
```java
static char letraDNI(int numero)
```
La letra es la que ocupa la posición `numero % 23` en `"TRWAGMYFPDXBNJZSQVHLCKE"`.

Casos: `12345678` → `'Z'` · `0` → `'T'` · `23` → `'T'`.

Amplíalo con `static boolean dniValido(String dni)`: comprueba que tiene 8 dígitos y una letra, y que la letra es correcta.
Casos: `"12345678Z"` → `true` · `"12345678z"` → `true` · `"12345678A"` → `false` · `"1234567Z"` → `false` · `"1234567AZ"` → `false`.

---

## ★★★ Nivel examen

### B7.11 · Cifrado César
```java
static String cifrar(String s, int desplazamiento)
```
Desplaza cada letra (`a`–`z`, `A`–`Z`, sin `ñ` ni tildes) las posiciones indicadas, volviendo al principio después de la `z`. Los demás caracteres no cambian. Para descifrar, usa el desplazamiento contrario.

Casos: `("Hola, Zoe!", 3)` → `"Krod, Crh!"` · `("abc", 26)` → `"abc"` · `("Krod, Crh!", -3)` → `"Hola, Zoe!"`.

> `(char) ('a' + (c - 'a' + d) % 26)`. Con desplazamientos negativos, `%` puede dar un resultado negativo: súmale 26 antes.

### B7.12 · Comprimir texto
```java
static String comprimir(String s)
```
Cada grupo de letras **consecutivas** iguales se sustituye por la letra y el número de repeticiones.

Casos: `"aaabccdddd"` → `"a3b1c2d4"` · `"abab"` → `"a1b1a1b1"` · `"z"` → `"z1"` · `""` → `""`.

> Es el mismo patrón que el B5.13 (P9), con caracteres. El último grupo, otra vez.

### B7.13 · Anagramas
```java
static boolean sonAnagramas(String a, String b)
```
Dos textos son anagramas si tienen las mismas letras las mismas veces, sin contar mayúsculas ni espacios.

Casos: `("Roma", "amor")` → `true` · `("Hola", "Halo")` → `true` · `("abc", "abd")` → `false` · `("La cosa", "Saco la")` → `true` · `("aab", "abb")` → `false`.

> Un array de 26 contadores (como el B5.9): suma con las letras de `a` y resta con las de `b`. Al final, todos los contadores deben ser 0.
