# Enunciado del ejercicio - Compuesto Mixto

Se pide implementar tres tipos de elementos que representan proporciones de agua:

- `Tierra`: hoja que tiene proporción de agua 0.
- `Agua`: hoja que tiene proporción de agua 1.
- `Mixta`: compuesto que combina otros componentes (hojas o compuestos).

Reglas interpretadas a partir de los tests proporcionados:

- El método `getProporcionAgua()` devuelve la proporción de agua del elemento.
- Para `Mixta`, la proporción de agua se calcula multiplicando las proporciones de sus componentes (producto sucesivo), siguiendo los resultados esperados en los tests.
- El método `esIgualA(Object)` determina igualdad estructural: dos hojas son iguales si son del mismo tipo; dos `Mixta` son iguales si tienen el mismo número de componentes y cada componente es igual en orden.

Observaciones:

- Las clases se han dejado en el paquete por defecto para ser accesibles desde los tests existentes.
- Si se desea otra semántica (por ejemplo promedio en lugar de producto), actualizar `Mixta#getProporcionAgua()` y re-ejecutar tests.
