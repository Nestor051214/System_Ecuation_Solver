/**
 * Representa un término de una ecuación: coeficiente * variable.
 * La igualdad entre incógnitas se basa únicamente en la variable (no en el coeficiente).
 */
public class Incognita implements Comparable<Incognita> {
    private double parteLiteral; // coeficiente
    private char variable;

    public Incognita(double parteLiteral, char variable) {
        this.parteLiteral = parteLiteral;
        this.variable = variable;
    }

    public Incognita suma(Incognita b) {
        if (variable != b.variable) {
            throw new IllegalArgumentException("No se pueden sumar incógnitas de variables diferentes");
        }
        return new Incognita(parteLiteral + b.parteLiteral, variable);
    }

    public Incognita resta(Incognita b) {
        if (variable != b.variable) {
            throw new IllegalArgumentException("No se pueden restar incógnitas de variables diferentes");
        }
        return new Incognita(parteLiteral - b.parteLiteral, variable);
    }

    public Incognita multEscalar(double esc) {
        return new Incognita(parteLiteral * esc, variable);
    }

    public Incognita divEscalar(double esc) {
        return new Incognita(parteLiteral / esc, variable);
    }

    public boolean mismaVariable(Incognita aux) {
        return variable == aux.variable;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Incognita incognita = (Incognita) o;
        return variable == incognita.variable; // solo importa la variable
    }

    @Override
    public int hashCode() {
        return Character.hashCode(variable);
    }

    @Override
    public int compareTo(Incognita otra) {
        return Character.compare(this.variable, otra.variable);
    }

    public double getParteLiteral() {
        return parteLiteral;
    }

    public void setParteLiteral(double parteLiteral) {
        this.parteLiteral = parteLiteral;
    }

    public char getVariable() {
        return variable;
    }

    public void setVariable(char variable) {
        this.variable = variable;
    }

    @Override
    public String toString() {
        return parteLiteral + String.valueOf(variable);
    }
}