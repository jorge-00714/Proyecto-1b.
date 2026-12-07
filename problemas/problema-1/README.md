# Problema 1: módulo financiero-lógico

## Enunciado y propósito

Determinar la tasa de impuesto aplicable a una compra de equipo informático a partir de dos proposiciones:

- `p`: el comprador es estudiante acreditado.
- `q`: el equipo pertenece al catálogo educativo.

La exención total se aplica cuando ambas condiciones son verdaderas. Si solo una es verdadera, la tasa es 8%; si ninguna es verdadera, la tasa general es 16%.

## Entradas y salidas

El programa solicita dos valores enteros, cada uno en una línea:

1. Condición de estudiante: `1` para verdadero o `0` para falso.
2. Catálogo educativo: `1` para verdadero o `0` para falso.

Se aceptan únicamente `1` y `0`. Otros valores muestran un aviso y se vuelven a solicitar. La salida es la tasa aplicable; no se calcula el precio final porque el problema no proporciona un precio de compra.

## Procedimiento de solución

La regla se expresa como:

| `p` | `q` | Tasa |
|---:|---:|---:|
| 0 | 0 | 16% |
| 0 | 1 | 8% |
| 1 | 0 | 8% |
| 1 | 1 | 0% |

El programa primero comprueba `p AND q`; si es verdadero, asigna 0%. Si no, comprueba `p OR q`; si es verdadero, asigna 8%. En el caso restante asigna 16%.

## Explicación del programa

`leerCondicion` valida cada entrada y la convierte a un valor booleano. `calcularTasa` aplica las tres reglas fiscales y devuelve el porcentaje como entero. `main` solicita ambas condiciones y muestra la tasa obtenida.

## Compilación y ejecución

Se requiere un JDK instalado. Desde la carpeta `problemas/problema-1`, ejecute:

```text
javac src/Problema1.java
java -cp src Problema1
```

Introduzca los dos valores cuando aparezcan las preguntas. Los archivos `.class` generados son temporales y no deben subirse al repositorio.

## Ejemplo

Entradas:

```text
1
0
```

El comprador es estudiante, pero el equipo no pertenece al catálogo educativo. Solo una condición es verdadera, así que la salida es:

```text
Tasa de impuesto aplicable: 8%
```

## Casos de prueba

Los diez casos manuales y sus resultados ejecutados están en [pruebas/casos-prueba.md](pruebas/casos-prueba.md).
