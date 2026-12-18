# 1 · Patrones básicos y errores frecuentes

Casi todos los ejercicios de las UD1–UD3 se resuelven **combinando unos pocos esquemas**. Apréndelos de memoria, como se aprenden las tablas de multiplicar. Cuando leas un enunciado, la primera pregunta es: *¿qué patrones necesito?*

---

## Parte 1 · Los 12 patrones

### P1 · Leer un dato válido con `Scanner`
Se repite la petición mientras el dato no sea válido. Si se escribe texto en lugar de un número, hay que **vaciar** lo que se ha escrito con `nextLine()`.
```java
Scanner sc = new Scanner(System.in);
int edad = -1;
while (edad < 0 || edad > 120) {
    System.out.print("Edad (0-120): ");
    try {
        edad = sc.nextInt();
    } catch (InputMismatchException e) {
        sc.nextLine();          // descarta lo escrito; si no, el bucle no termina nunca
        System.out.println("Escribe un número entero.");
    }
}
```

### P2 · Contador y acumulador
Se inicializan **antes** del bucle y se actualizan **dentro**.
```java
int aprobados = 0;      // contador: +1
double suma = 0;        // acumulador: + valor
for (int i = 0; i < notas.length; i++) {
    suma += notas[i];
    if (notas[i] >= 5) aprobados++;
}
double media = suma / notas.length;   // fuera del bucle
```

### P3 · Máximo y mínimo
Se inicializa con el **primer elemento**, no con 0: si todos los valores son negativos, 0 sería un máximo falso.
```java
int max = t[0], posMax = 0;
for (int i = 1; i < t.length; i++) {
    if (t[i] > max) {   // > se queda con la primera aparición; >= con la última
        max = t[i];
        posMax = i;
    }
}
```

### P4 · Bucle con centinela
Se lee **antes** del bucle y **al final** de cada vuelta. El centinela nunca se procesa.
```java
int n = sc.nextInt();        // 1.ª lectura
while (n != 0) {             // ¿es el centinela?
    suma += n;               // procesar
    n = sc.nextInt();        // siguiente lectura, AL FINAL
}
```

### P5 · Racha de consecutivos (valor actual y mejor valor)
Dos variables: la racha **actual** y la **mejor**. La actual se **reinicia** cuando se rompe la racha, y la mejor se actualiza **en cada vuelta**, no solo al romperse. Si no, la racha que llega hasta el final se pierde.
```java
int actual = 0, mejor = 0;
for (int i = 0; i < t.length; i++) {
    if (t[i] == 1) actual++;
    else actual = 0;                 // reinicio
    if (actual > mejor) mejor = actual;
}
```

### P6 · Función con casos especiales primero (*early return*)
Los casos especiales se resuelven en las primeras líneas. El resto del código ya puede suponer que los datos son correctos.
```java
static double media(int[] t) {
    if (t == null || t.length == 0) return 0;   // == null, nunca equals(null)
    int suma = 0;
    for (int v : t) suma += v;
    return (double) suma / t.length;             // cast: evita la división entera
}
```

### P7 · Búsqueda con salida anticipada
Se sale con `return` **en cuanto se encuentra**. El `return` de «no encontrado» va **después** del bucle, nunca en un `else` dentro de él.
```java
static int posicion(int[] t, int buscado) {
    for (int i = 0; i < t.length; i++) {
        if (t[i] == buscado) return i;
    }
    return -1;          // solo se llega aquí si no estaba
}
```

### P8 · Construir un array resultado de tamaño exacto
Tres pasos: **contar** cuántos elementos tendrá, **crear** el array y **rellenarlo** con un índice de escritura propio (`j`), distinto del de lectura (`i`).
```java
static int[] positivos(int[] t) {
    int n = 0;
    for (int v : t) if (v > 0) n++;          // 1. contar
    int[] r = new int[n];                    // 2. crear
    int j = 0;
    for (int v : t) if (v > 0) r[j++] = v;   // 3. rellenar
    return r;
}
```
Alternativa: crear un array grande, rellenarlo y recortarlo al final con `Arrays.copyOf(r, j)`.

### P9 · Grupos consecutivos (cerrar el último grupo)
Cuando el resultado se escribe **al cambiar de grupo**, el último grupo no cambia nunca: hay que escribirlo **después** del bucle.
```java
int valor = t[0], cuenta = 1;
for (int i = 1; i < t.length; i++) {
    if (t[i] == valor) {
        cuenta++;
    } else {
        System.out.println(valor + " x" + cuenta);  // cerrar el grupo anterior
        valor = t[i];
        cuenta = 1;
    }
}
System.out.println(valor + " x" + cuenta);          // ¡el último grupo!
```
**Apariciones no es lo mismo que consecutivos.** En `{3, 3, 1, 3}` el 3 **aparece** 3 veces, pero hay **tres grupos**: 3 x2, 1 x1, 3 x1.

### P10 · Recorrer una matriz
Por filas: `i` recorre las filas y `j` las columnas **de esa fila** (`m[i].length`, que funciona también con filas de distinto tamaño).
```java
for (int i = 0; i < m.length; i++) {
    int sumaFila = 0;                       // se reinicia en cada fila
    for (int j = 0; j < m[i].length; j++) {
        sumaFila += m[i][j];
    }
    System.out.println("Fila " + i + ": " + sumaFila);
}
// Por columnas (matriz rectangular): se intercambian los bucles
for (int j = 0; j < m[0].length; j++) {
    for (int i = 0; i < m.length; i++) { /* m[i][j] */ }
}
```

### P11 · Recorrer las palabras de un `String`
**Con `split`:** varios espacios seguidos generan palabras **vacías**, que hay que saltar.
```java
String[] palabras = texto.trim().split(" ");
for (String p : palabras) {
    if (p.isEmpty()) continue;   // espacios repetidos
    // procesar p
}
```
**Carácter a carácter**, con una bandera que indica si estamos al principio de una palabra:
```java
boolean inicio = true;
for (int i = 0; i < texto.length(); i++) {
    char c = texto.charAt(i);
    if (c == ' ') {
        inicio = true;
    } else {
        if (inicio) { /* c es la primera letra de una palabra */ }
        inicio = false;
    }
}
```

### P12 · Construir un `String` con separadores
El separador se pone **entre** elementos: antes de cada uno salvo el primero. Así no queda nada sobrante al final.
```java
String r = "";
for (int i = 0; i < t.length; i++) {
    if (i > 0) r += ", ";
    r += t[i];
}
// {4, 8, 15} -> "4, 8, 15"
```
Con muchos elementos es más eficiente `StringBuilder`: `sb.append(...)` y `sb.toString()` al final.

---

## Parte 2 · Errores más frecuentes

Todos aparecieron varias veces en los exámenes de las UD2 y UD3. **Antes de entregar un ejercicio, repasa esta lista.**

| # | Error | Cómo se nota | Corrección |
|:-:|---|---|---|
| 1 | No asignar el resultado: `s.trim();`, `s.replace(...)`, `Character.toUpperCase(c);`, `Math.sqrt(x);`, `Arrays.copyOf(t, n);` | El programa «no hace nada» en ese paso | `s = s.trim();`, `c = Character.toUpperCase(c);`… |
| 2 | Comprobar `null` con `x.equals(null)` o usar el objeto antes de comprobarlo (`t[0]`, `s.strip()`) | `NullPointerException` | `if (x == null) return ...;` **en la primera línea** |
| 3 | Salirse del array: `i <= t.length`, `t[i + 1]` en la última vuelta, `t[i - 1]` en la primera | `ArrayIndexOutOfBoundsException` | `i < t.length`; si usas `t[i + 1]`, `i < t.length - 1`; si usas `t[i - 1]`, empieza en `i = 1` |
| 4 | Saltarse el último elemento o fila: `i < t.length - 1` sin necesidad | Falla solo cuando lo importante está al final | Revisa el límite con un caso en el que la respuesta sea el último |
| 5 | Contar **apariciones** cuando se piden **consecutivos** | `{3,3,1,3}` da «3 aparece 3 veces» | Patrón P9: comparar con el anterior y reiniciar |
| 6 | Olvidar el **último grupo** o la **última racha** | Falta el final del resultado | Patrones P5 y P9 |
| 7 | No reiniciar el contador (al cambiar de fila, al romperse la racha) | Las cuentas «se arrastran» | Reinicia **dentro** del bucle exterior o en el `else` |
| 8 | Array resultado de tamaño `t.length` o `2 * t.length` | Ceros sobrantes al final | Patrón P8 |
| 9 | Modificar el parámetro (`Arrays.sort(t)`, `t[i] = ...`) | El array de quien llama cambia | Trabaja sobre una copia o crea uno nuevo |
| 10 | `=` en lugar de `==` en una condición: `if (ocupado = true)` | La condición siempre es cierta y además cambia el valor | Con booleanos: `if (ocupado)` o `if (!ocupado)` |
| 11 | Comparar cadenas con `==` o `!=` | Falla «sin motivo» con textos iguales | `a.equals(b)`, `a.equalsIgnoreCase(b)` |
| 12 | `\|\|` donde hace falta `&&` (y al revés), sobre todo con `!=` | `x != "a" \|\| x != "b"` es **siempre** cierto | Di la condición en voz alta, o usa `!(x.equals("a") \|\| x.equals("b"))` |
| 13 | División entera: `aprobados / total * 100` | Porcentajes que salen 0 | `aprobados * 100.0 / total` o un *cast* a `double` |
| 14 | `>` frente a `>=` en los límites («supera», «a partir de», «como mínimo») | Falla justo en el valor límite | Prueba **siempre** el valor exacto del límite |
| 15 | Espacio o separador sobrante al final al concatenar | `"Ana López "` en lugar de `"Ana López"` | Patrón P12 |
| 16 | `replace` sobre toda la cadena para cambiar **una** letra o palabra | `"Delia"` → `"delia"` al cambiar `"De"` | Trabaja palabra a palabra (P11) |
| 17 | Escribir con `println` dentro de una función que debe **devolver** el valor | El test no recibe nada | `return valor;`. El `println` va en el `main` |
| 18 | Leer con `Scanner` dentro de una función que recibe los datos por parámetro | El programa se queda esperando | Los datos ya llegan en los parámetros |
| 19 | Entregar código que **no compila** | Nota 0 en ese ejercicio | Compila cada pocas líneas. Si al final algo no funciona, coméntalo para que el resto compile |
| 20 | Leer mal el enunciado (qué significa `true`, el orden `{fila, columna}`, qué devolver si no hay resultado) | Todo «parece» bien, pero falla con los ejemplos | Hábito 1: subrayar la firma y el significado de cada dato |

---

## Parte 3 · Cómo probar un ejercicio

Para cada función, prepara una tabla como esta **antes de programar** y ejecuta cada fila desde `main`:

| Caso | Entrada | Esperado | Obtenido | ✔ |
|---|---|---|---|:-:|
| ejemplo del enunciado | `{5,5,5,2}` | `{5,3,2,1}` | | |
| vacío | `{}` | `{}` | | |
| `null` | `null` | `null` | | |
| un elemento | `{9}` | `{9,1}` | | |
| lo importante al final | `{1,2,2}` | `{1,1,2,2}` | | |
| caso trampa | `{3,3,1,3}` | `{3,2,1,1,3,1}` | | |

Para mostrar un array en pantalla: `System.out.println(Arrays.toString(t));`. Para una matriz: `Arrays.deepToString(m)`. Para ver los espacios de un texto: `System.out.println("[" + s + "]");`.
