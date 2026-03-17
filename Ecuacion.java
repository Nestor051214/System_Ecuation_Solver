import java.util.*;

/**
 * Representa una ecuación lineal de la forma: (coef1 * var1) + (coef2 * var2) + ... = términoIndependiente.
 * Las incógnitas se almacenan ordenadas por variable y sin duplicados (términos semejantes reducidos).
 */
public class Ecuacion {
    private List<Incognita> ec;          // lista de términos (coeficiente * variable)
    private double variableInd;           // término independiente

    public Ecuacion(List<Incognita> ec, double variableInd) {
        this.ec = new ArrayList<>(ec);    // copia defensiva
        this.variableInd = variableInd;
        reducirTerminos();
        Collections.sort(this.ec);        // ordena por variable
    }

    /**
     * Determina si esta ecuación y otra tienen exactamente el mismo conjunto de variables.
     */
    public boolean esSemejante(Ecuacion otra) {
        Set<Character> varsThis = new HashSet<>();
        for (Incognita i : ec) varsThis.add(i.getVariable());

        Set<Character> varsOtra = new HashSet<>();
        for (Incognita i : otra.ec) varsOtra.add(i.getVariable());

        return varsThis.equals(varsOtra);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Ecuacion ecuacion = (Ecuacion) o;
        return ec.equals(ecuacion.ec); // compara listas completas (coeficientes y variables)
    }

    @Override
    public int hashCode() {
        return ec.hashCode();
    }

    /**
     * Convierte la ecuación en un arreglo de coeficientes según el orden de variables de esta misma ecuación.
     * Útil cuando se toma esta ecuación como modelo.
     */
    public double[] convertirSistema() {
        Collections.sort(ec);
        double[] res = new double[ec.size()];
        for (int i = 0; i < res.length; i++) {
            res[i] = ec.get(i).getParteLiteral();
        }
        return res;
    }

    /**
     * Convierte la ecuación en un arreglo de coeficientes alineado con el orden de variables de otra ecuación (modelo).
     * Las variables que no existen en esta ecuación se rellenan con cero.
     */
    public double[] convertirSistema(Ecuacion modelo) {
        Collections.sort(ec);
        double[] res = new double[modelo.ec.size()];
        int idxActual = 0;
        for (int i = 0; i < modelo.ec.size(); i++) {
            if (idxActual < ec.size() && ec.get(idxActual).equals(modelo.ec.get(i))) {
                res[i] = ec.get(idxActual).getParteLiteral();
                idxActual++;
            } else {
                res[i] = 0;
            }
        }
        return res;
    }

    /**
     * Combina términos con la misma variable (suma sus coeficientes).
     */
    private void reducirTerminos() {
        List<Incognita> reducida = new ArrayList<>();
        for (Incognita termino : ec) {
            int pos = reducida.indexOf(termino); // busca por variable (gracias a equals)
            if (pos == -1) {
                reducida.add(termino);
            } else {
                Incognita combinado = reducida.get(pos).suma(termino);
                reducida.set(pos, combinado);
            }
        }
        ec = reducida;
    }

    public int orden() {
        return ec.size();
    }

    public List<Incognita> getEc() {
        return Collections.unmodifiableList(ec); // vista inmutable
    }

    public double getVariableInd() {
        return variableInd;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("(").append(ec.get(0)).append(")");
        for (int i = 1; i < ec.size(); i++) {
            sb.append("+(").append(ec.get(i)).append(")");
        }
        sb.append("=").append(variableInd);
        return sb.toString();
    }
}