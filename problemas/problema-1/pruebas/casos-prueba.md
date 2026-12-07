# Casos de prueba manuales — Problema 1

Se ejecutó `Problema1` compilada con `javac src/Problema1.java`. Las entradas en una misma celda se proporcionan en el orden de las preguntas; en los casos de validación, primero se incluye el valor no válido y después la respuesta correcta. No hay un precio de compra en el enunciado, por lo que se compara la tasa calculada.

| Caso | Entradas (p, q) | Cálculo manual | Esperado | Obtenido | Coincide |
|---:|---|---|---|---|:---:|
| 1 | `1`, `1` | `p AND q` es verdadero; exención total. | 0% | 0% | Sí |
| 2 | `1`, `0` | Solo `p` es verdadero; tasa reducida. | 8% | 8% | Sí |
| 3 | `0`, `1` | Solo `q` es verdadero; tasa reducida. | 8% | 8% | Sí |
| 4 | `0`, `0` | Ninguna condición es verdadera; tasa general. | 16% | 16% | Sí |
| 5 | `2`, `1`, `1` | Se rechaza `2`; con `p=1`, `q=1`, ambas son verdaderas. | Mensaje de validación y 0% | Mensaje de validación y 0% | Sí |
| 6 | `-1`, `0`, `0` | Se rechaza `-1`; con `p=0`, `q=0`, ninguna es verdadera. | Mensaje de validación y 16% | Mensaje de validación y 16% | Sí |
| 7 | ` 1 `, `0` | Se eliminan espacios; solo `p` es verdadero. | 8% | 8% | Sí |
| 8 | `x`, `1`, `0` | Se rechaza `x`; solo `p` es verdadero. | Mensaje de validación y 8% | Mensaje de validación y 8% | Sí |
| 9 | línea vacía, `0`, `1` | Se rechaza la línea vacía; solo `q` es verdadero. | Mensaje de validación y 8% | Mensaje de validación y 8% | Sí |
| 10 | `1`, `3`, `0` | Se rechaza `3`; solo `p` es verdadero. | Mensaje de validación y 8% | Mensaje de validación y 8% | Sí |

Los cuatro primeros casos cubren todas las combinaciones posibles de las dos proposiciones. Los restantes comprueban valores fuera del dominio y el recorte de espacios; después de cada entrada inválida se introdujo una respuesta válida.
