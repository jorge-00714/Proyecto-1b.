# Problema 2: módulo geométrico-vectorial

## Enunciado y propósito

Dados el punto inicial `P1(x1, y1)` y el punto final `P2(x2, y2)` en un plano cartesiano, calcular los incrementos de posición en los ejes y la magnitud del vector de desplazamiento entre ambos puntos.

## Entradas y salidas

El programa solicita cuatro coordenadas reales finitas, en este orden: `x1`, `y1`, `x2` y `y2`. Se aceptan coordenadas negativas, decimales y cero. Una entrada que no sea un número finito se rechaza y se vuelve a solicitar.

La salida contiene `Δx`, `Δy` y la distancia, con seis cifras decimales. Para las pruebas se comparan los resultados a esa precisión.

## Procedimiento de solución

Se calculan los incrementos desde el punto inicial hasta el final:

```text
Δx = x2 - x1
Δy = y2 - y1
d = √(Δx² + Δy²)
```

La distancia es la magnitud del vector `(Δx, Δy)`. El programa usa `Math.hypot(Δx, Δy)`, que calcula esa magnitud de forma estable.

## Explicación del programa

`leerCoordenada` convierte cada línea a `double` y solo acepta valores finitos. `main` lee las cuatro coordenadas, calcula los dos incrementos y la distancia, y muestra los resultados con seis decimales.

## Compilación y ejecución

Se requiere un JDK instalado. Desde la carpeta `problemas/problema-2`, ejecute:

```text
javac src/Problema2.java
java -cp src Problema2
```

Introduzca `x1`, `y1`, `x2` y `y2` cuando aparezcan las preguntas. Los archivos `.class` generados son temporales y no deben subirse al repositorio.

## Ejemplo

Para `P1(1, 2)` y `P2(4, 6)`:

```text
Δx = 4 - 1 = 3
Δy = 6 - 2 = 4
d = √(3² + 4²) = 5
```

La salida es:

```text
Incremento en x: 3.000000
Incremento en y: 4.000000
Distancia: 5.000000
```

## Casos de prueba

Los diez casos manuales y sus resultados ejecutados están en [pruebas/casos-prueba.md](pruebas/casos-prueba.md).
