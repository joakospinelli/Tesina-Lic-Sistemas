# Evaluación comparativo del desempeño de modelos de lenguaje en la resolución de problemas de Programación Orientada a Objetos

Tesina de grado para la carrera Licenciatura en Sistemas de la Universidad Nacional de La Plata.

Este proyecto contiene los artefactos producidos por los autores durante la investigación y elaboración de la tesina.

# Autores

Alumnos: Guadalupe Evequoz, Joaquín Spinelli.

Director: Dr. Federico Balaguer.

# Estructura del proyecto

El proyecto separa cada uno de los enunciados propuestos por su nombre. Cada enunciado contiene:
* Archivo `Test.java`, donde se implementó el test manual para dicho enunciado.
* Carpetas para cada LLM que implementó una solución para ese enunciado. Se incluyeron tanto las clases generadas como el enunciado interpretado por el LLM.

Además, se dispone del proyecto Maven `testsuite`, el cual se utilizó para realizar las pruebas.

```text
.
├── testsuite/
│   ├── src/main/java/
│   ├── src/test/java/
│   ├── target/
│   └── pom.xml
│
├── Topografias/
│   └── GPT-5 Mini
│       ├── Clases/
│       └── ENUNCIADO.md
│
└── README.md

```