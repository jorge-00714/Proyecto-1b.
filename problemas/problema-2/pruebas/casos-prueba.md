# Casos de prueba manuales — Problema 2

Se ejecutó `Problema2` compilada con `javac src/Problema2.java`. Las coordenadas se ingresan en el orden `x1`, `y1`, `x2`, `y2`. Se comparan incrementos y distancias a seis cifras decimales, que es la precisión mostrada por el programa.

| Caso | Entradas `(x1, y1) → (x2, y2)` | Cálculo manual | Esperado `(Δx, Δy, d)` | Obtenido `(Δx, Δy, d)` | Coincide |
|---:|---|---|---|---|:---:|
| 1 | `(0, 0) → (3, 4)` | `Δx=3`, `Δy=4`, `d=√(9+16)=5` | `(3.000000, 4.000000, 5.000000)` | `(3.000000, 4.000000, 5.000000)` | Sí |
| 2 | `(0, 0) → (-3, 4)` | `Δx=-3`, `Δy=4`, `d=√(9+16)=5` | `(-3.000000, 4.000000, 5.000000)` | `(-3.000000, 4.000000, 5.000000)` | Sí |
| 3 | `(0, 0) → (3, -4)` | `Δx=3`, `Δy=-4`, `d=√(9+16)=5` | `(3.000000, -4.000000, 5.000000)` | `(3.000000, -4.000000, 5.000000)` | Sí |
| 4 | `(1, 2) → (1, 2)` | `Δx=0`, `Δy=0`, `d=0` | `(0.000000, 0.000000, 0.000000)` | `(0.000000, 0.000000, 0.000000)` | Sí |
| 5 | `(2, 7) → (8, 7)` | `Δx=6`, `Δy=0`, `d=√36=6` | `(6.000000, 0.000000, 6.000000)` | `(6.000000, 0.000000, 6.000000)` | Sí |
| 6 | `(5, -2) → (5, 3)` | `Δx=0`, `Δy=5`, `d=√25=5` | `(0.000000, 5.000000, 5.000000)` | `(0.000000, 5.000000, 5.000000)` | Sí |
| 7 | `(-1, -1) → (-4, -5)` | `Δx=-3`, `Δy=-4`, `d=√(9+16)=5` | `(-3.000000, -4.000000, 5.000000)` | `(-3.000000, -4.000000, 5.000000)` | Sí |
| 8 | `(0.5, -1.25) → (3.5, 2.75)` | `Δx=3`, `Δy=4`, `d=√(9+16)=5` | `(3.000000, 4.000000, 5.000000)` | `(3.000000, 4.000000, 5.000000)` | Sí |
| 9 | `(0, 0) → (1, 1)` | `Δx=1`, `Δy=1`, `d=√2≈1.414214` | `(1.000000, 1.000000, 1.414214)` | `(1.000000, 1.000000, 1.414214)` | Sí |
| 10 | `NaN`, luego `(0, 0) → (3, 4)` | Se rechaza `NaN`; después `Δx=3`, `Δy=4`, `d=5` | Mensaje de validación y `(3.000000, 4.000000, 5.000000)` | Mensaje de validación y `(3.000000, 4.000000, 5.000000)` | Sí |

Los casos cubren desplazamientos en ambos sentidos, puntos coincidentes, desplazamientos sobre cada eje, coordenadas negativas y decimales, una distancia irracional redondeada y una entrada no finita.
