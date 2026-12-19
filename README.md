# Banking Core Java

## Descripción
Aplicación de consola desarrollada en Java para simular la administración básica de cuentas bancarias.

## Funcionalidades
- Crear cuentas bancarias.
- Consultar saldos.
- Realizar depósitos y retiros.
- Buscar y listar cuentas.
- Validar cuentas duplicadas y operaciones inválidas.

## Persistencia de datos

Se implementó persistencia básica mediante archivos de texto utilizando Java.

### Funcionalidades
- Guardar información de las cuentas bancarias en el archivo `cuentas.txt`.
- Leer la información almacenada.
- Consultar los datos guardados.

### Tecnologías y conceptos
- `FileWriter`: escritura de archivos.
- `FileReader` y `BufferedReader`: lectura de archivos.
- Manejo de excepciones con `IOException`.
- `try-with-resources` para el cierre automático de archivos.

### Alcance
La persistencia se realiza mediante archivos locales. El proyecto todavía no utiliza una base de datos relacional.

## Tecnologías
- Java
- Visual Studio Code
- Git y GitHub

## Conceptos aplicados
- Programación orientada a objetos (POO).
- Clases, objetos y constructores.
- Encapsulamiento y métodos.
- Colecciones (`List`, `ArrayList`).
- Manejo de excepciones.
- Uso de `BigDecimal`.

## Ejecución

Desde la carpeta `src`:

```bash
javac *.java
java Main
```

## Alcance
Proyecto educativo para practicar fundamentos de Java y desarrollo backend. No procesa transacciones reales ni utiliza información bancaria de clientes.