# Linear System Solver with Matrix Inversion (Java)

A Java program that reads a system of linear equations from the console, builds the coefficient matrix, and solves it using matrix inversion (via determinant and cofactor methods).  
This project demonstrates object‑oriented design, linear algebra concepts, robust input handling, and custom exceptions.

## 📌 Features

- Represent a linear equation as a list of terms (`Incognita` = coefficient + variable character).
- Automatically reduce like terms when creating an equation.
- Compare equations to verify they involve the same set of variables.
- Construct a coefficient matrix `A` and a constant vector `B` from a list of equations.
- Compute the determinant of a square matrix (recursive expansion by minors).
- Calculate the inverse of a matrix using the adjugate matrix (cofactors + transpose + determinant division).
- Multiply matrices and perform scalar operations.
- Solve `A·X = B` using `X = A⁻¹·B`.
- Fully interactive console input with validation.
- Custom exceptions for invalid matrix operations or incompatible systems.

## 🧮 How It Works

1. **Equation Representation**  
   Each `Ecuacion` contains a list of `Incognita` objects (coefficient + variable) and a constant term (`variableInd`).  
   Terms with the same variable are automatically summed when the equation is created.

2. **Input**  
   The user is prompted for the number of equations/variables (the system must be square and compatible determined).  
   For each equation, the user enters the coefficients (one per variable) followed by the constant term.  
   Variables are automatically assigned letters `a`, `b`, `c`, … in order of input.

3. **System Compatibility Checks**
   - All equations must involve the same set of variables.
   - The number of equations must equal the number of variables.
   - The determinant of the coefficient matrix must be non‑zero.  
     If any condition fails, a `SistemaIncompatibleE` exception is thrown.

4. **Matrix Construction**
   - A reference equation (the one with the most terms) is used as a template to order the variables.
   - Each equation is converted into a row of coefficients aligned with that template (missing variables become zero).
   - The constant terms form a column vector `B`.

5. **Solving**
   - Determinant of `A` is computed.
   - If non‑zero, the inverse `A⁻¹` is obtained via the adjugate matrix method:
      * For each element, compute its cofactor (determinant of the minor times sign).
      * Build the cofactor matrix, transpose it, and divide by the determinant.
   - The solution vector `X = A⁻¹ · B` gives the value for each variable.

6. **Output**  
   The results are displayed as `variable = value` for each variable.

## 🛠 Requirements

- Java 17 or higher (uses `List.getFirst()` and modern collection methods – can be adapted to older versions if needed)
- No external libraries – only standard Java.

## 🚀 Compilation and Execution

```bash
javac *.java
java Main
```

## Usage Example
Ingrese el número de ecuaciones (y variables): 3
Para cada ecuación, ingrese los 3 coeficientes seguidos del término independiente.
Ejemplo: 2 3 -1 5 
(para 2x + 3y - z = 5)
Ecuación 1: 2 1 -1 8
Ecuación 2: -3 -1 2 -11
Ecuación 3: -2 1 2 -3

Solución:
a = 2.0
b = 3.0
c = -1.0

```The sistem solved is:
2a + b - c = 8
-3a - b + 2c = -11
-2a + b + 2c = -3
```
whose solution is a=2, b=3, c=-1.

## 🔍 Possible Improvements
Implement Gaussian elimination for better numerical stability and performance.

Allow variables to be named arbitrarily (not just sequential letters).

Parse equations from a single line like 2x + y - z = 8.

Add support for systems with more equations than variables (least squares).

Provide a file input mode.

Add unit tests with JUnit.

Optimize determinant calculation (e.g., LU decomposition).

## Licence
This project is open source and available under the MIT License.

## 👥 Authors

- **Nestor Nuñez Díaz** – Computer Science student at the Central University "Marta Abreu" of Las Villas, Cuba.  
  [![GitHub](https://img.shields.io/badge/GitHub-100000?style=flat&logo=github&logoColor=white)](https://github.com/Nestor051214)  
  📧 nestor141205@gmail.com

- **Adriana Isabel Acosta González** – Computer Science student at the Central University "Marta Abreu" of Las Villas, Cuba.  
  [![GitHub](https://img.shields.io/badge/GitHub-100000?style=flat&logo=github&logoColor=white)](https://github.com/acostaAdriana-cyber)  
  📧 acostagonzalez3136@gmail.com

This project was developed as part of an academic exercise in linear algebra and object‑oriented programming. 
It demonstrates how mathematical concepts can be implemented in Java with clean code and user interaction