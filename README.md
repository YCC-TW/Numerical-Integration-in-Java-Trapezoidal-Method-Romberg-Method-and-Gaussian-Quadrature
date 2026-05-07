# Numerical Integration in Java: Trapezoidal Method, Romberg Method, and Gaussian Quadrature

## Overview

This project was created for **Math-CS-143C Project 3** in Spring 2022. The assignment focuses on approximating the definite integral:

```text
Integral from -1 to 1 of sqrt(tan^2(x) + 2tan(x) + 2) dx
```

The project compares three numerical integration methods:

1. Composite Trapezoidal Method
2. Romberg Method
3. 5-point Gaussian Quadrature

The Java portion of the project implements the Composite Trapezoidal Method and allows the user to enter the lower limit, upper limit, and number of panels.

## Assignment Goals

The original project required the following tasks:

* Write a short program to compute the integral using the Trapezoidal Method.
* Run the program using 50, 100, and 200 panels.
* Use those three Trapezoidal estimates to complete a Romberg table.
* Explain why the final Romberg table entry has error order `O(h^6)`.
* Use 5-point Gaussian Quadrature to approximate the same integral.
* Print numerical answers with 6 decimal digits.

## Files

| File               | Description                                                                                                                           |
| ------------------ | ------------------------------------------------------------------------------------------------------------------------------------- |
| `Project3.java`    | Main driver program. It asks the user for the lower limit, upper limit, and panel size, then calls the Trapezoidal calculation class. |
| `Trapezoidal.java` | Helper class that defines the integrand and applies the Composite Trapezoidal Method.                                                 |

## Mathematical Function

The function being integrated is:

```text
f(x) = sqrt(tan^2(x) + 2tan(x) + 2)
```

In Java, this is implemented as:

```java
return Math.pow(Math.pow(Math.tan(x), 2) + 2 * Math.tan(x) + 2, 0.5);
```

## How the Program Works

`Project3.java` asks the user to enter:

```text
lower limit
upper limit
panel size
```

Then it creates a `Trapezoidal` object:

```java
Trapezoidal t = new Trapezoidal(lowerLimit, upperLimit, panel);
```

and prints the result of:

```java
t.trapezoidal();
```

`Trapezoidal.java` applies the Composite Trapezoidal Rule:

```text
h = (b - a) / n
Integral ≈ (h / 2) * [f(a) + 2f(x1) + 2f(x2) + ... + 2f(xn-1) + f(b)]
```

## Sample Results

For the interval:

```text
[-1, 1]
```

sample Trapezoidal estimates are:

| Number of Panels | Trapezoidal Estimate |
| ---------------: | -------------------: |
|               50 |             3.058073 |
|              100 |             3.057588 |
|              200 |             3.057466 |

## Romberg Table

Using the Trapezoidal results for 50, 100, and 200 panels, the Romberg table can be approximated as:

| Level |   R(k,1) |   R(k,2) |   R(k,3) |
| ----: | -------: | -------: | -------: |
|     1 | 3.058073 |          |          |
|     2 | 3.057588 | 3.057426 |          |
|     3 | 3.057466 | 3.057426 | 3.057426 |

The final Romberg estimate is approximately:

```text
3.057426
```

## Why the Final Romberg Error is O(h^6)

The Composite Trapezoidal Method has an error expansion involving even powers of `h`, such as:

```text
O(h^2), O(h^4), O(h^6), ...
```

Romberg extrapolation uses multiple Trapezoidal estimates with decreasing step sizes to cancel the lower-order error terms. After two extrapolation steps, the `O(h^2)` and `O(h^4)` terms are removed, leaving the final entry with error order:

```text
O(h^6)
```

## 5-Point Gaussian Quadrature

Using 5-point Gaussian Quadrature on the interval `[-1, 1]`, the integral can be approximated by:

```text
Integral ≈ sum of weight_i * f(node_i)
```

The 5-point Gaussian Quadrature estimate is approximately:

```text
3.057364
```

## How to Run

Compile the Java files:

```bash
javac Project3.java Trapezoidal.java
```

Run the program:

```bash
java Project3
```

Example input:

```text
Please enter lower limit:
-1
Please enter upper limit:
1
Please enter panel size:
100
```

Example output:

```text
Result is 3.0575875205723144
```

## Key Concepts Demonstrated

* Java programming fundamentals
* Object-oriented programming with classes and constructors
* User input with `Scanner`
* Function implementation in Java
* Composite Trapezoidal Method
* Numerical integration
* Romberg extrapolation
* Gaussian Quadrature
* Approximation accuracy and error-order comparison

## Possible Improvements

* Use `int` instead of `double` for the number of panels.
* Format the output to exactly 6 decimal places using `System.out.printf()`.
* Add automatic calculations for 50, 100, and 200 panels.
* Add a method to generate the Romberg table directly in Java.
* Add a method for 5-point Gaussian Quadrature.
* Rename `Project3.java` to `NumericalIntegrationApp.java` for clarity.
* Add input validation to prevent invalid panel sizes.

## Project Summary

This project demonstrates how Java can be used to approximate a definite integral using numerical integration methods. The implemented Java program focuses on the Composite Trapezoidal Method, while the full assignment also compares the result with Romberg extrapolation and Gaussian Quadrature. The project shows how increasing the number of panels and applying extrapolation can improve numerical accuracy.
