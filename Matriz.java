import java.util.*;

/**
 * Representa una matriz de números reales y proporciona operaciones básicas,
 * incluyendo determinante, inversa y resolución de sistemas lineales.
 */
public class Matriz {
    private double[][] m; // datos de la matriz

    public Matriz(double[][] m) {
        // copia defensiva profunda
        this.m = new double[m.length][];
        for (int i = 0; i < m.length; i++) {
            this.m[i] = m[i].clone();
        }
    }

    public Matriz() {} // constructor vacío para matrices que se construirán por partes

    // ---------- Consultas básicas ----------
    public int getFilas() {
        return m.length;
    }

    public int getColumnas() {
        return m[0].length;
    }

    public boolean esRectangular() {
        for (double[] fila : m) {
            if (fila.length != m.length) {
                return true;
            }
        }
        return false;
    }

    // ---------- Operaciones matriciales ----------
    public Matriz suma(Matriz otra) {
        if (getFilas() != otra.getFilas() || getColumnas() != otra.getColumnas()) {
            throw new IllegalArgumentException("Las matrices deben tener las mismas dimensiones para sumarse.");
        }
        double[][] res = new double[getFilas()][getColumnas()];
        for (int i = 0; i < getFilas(); i++) {
            for (int j = 0; j < getColumnas(); j++) {
                res[i][j] = this.m[i][j] + otra.m[i][j];
            }
        }
        return new Matriz(res);
    }

    public Matriz resta(Matriz otra) {
        return suma(otra.multEscalar(-1));
    }

    public Matriz multEscalar(double escalar) {
        double[][] res = new double[getFilas()][getColumnas()];
        for (int i = 0; i < getFilas(); i++) {
            for (int j = 0; j < getColumnas(); j++) {
                res[i][j] = this.m[i][j] * escalar;
            }
        }
        return new Matriz(res);
    }

    public Matriz divEscalar(double divisor) {
        return multEscalar(1.0 / divisor);
    }

    public Matriz multiplicacion(Matriz otra) {
        if (getColumnas() != otra.getFilas()) {
            throw new IllegalArgumentException(
                    "Número de columnas de la primera debe coincidir con filas de la segunda.");
        }
        double[][] res = new double[getFilas()][otra.getColumnas()];
        for (int i = 0; i < getFilas(); i++) {
            for (int j = 0; j < otra.getColumnas(); j++) {
                double suma = 0;
                for (int k = 0; k < getColumnas(); k++) {
                    suma += this.m[i][k] * otra.m[k][j];
                }
                res[i][j] = suma;
            }
        }
        return new Matriz(res);
    }

    public Matriz traspuesta() {
        double[][] res = new double[getColumnas()][getFilas()];
        for (int i = 0; i < getFilas(); i++) {
            for (int j = 0; j < getColumnas(); j++) {
                res[j][i] = m[i][j];
            }
        }
        return new Matriz(res);
    }

    // ---------- Determinante e inversa ----------
    public double determinante() throws MatrizRectangularE {
        if (esRectangular()) {
            throw new MatrizRectangularE("Solo se puede calcular determinante de matrices cuadradas.");
        }
        return determinanteRec(m);
    }

    private double determinanteRec(double[][] a) {
        int n = a.length;
        if (n == 1) return a[0][0];
        if (n == 2) return a[0][0] * a[1][1] - a[0][1] * a[1][0];

        double det = 0;
        for (int i = 0; i < n; i++) {
            // expansión por primera columna (columna 0)
            det += a[i][0] * Math.pow(-1, i) * determinanteRec(menor(a, i, 0));
        }
        return det;
    }

    private double[][] menor(double[][] a, int fila, int col) {
        int n = a.length;
        double[][] menor = new double[n - 1][n - 1];
        for (int i = 0, iMenor = 0; i < n; i++) {
            if (i == fila) continue;
            for (int j = 0, jMenor = 0; j < n; j++) {
                if (j == col) continue;
                menor[iMenor][jMenor] = a[i][j];
                jMenor++;
            }
            iMenor++;
        }
        return menor;
    }

    public double cofactor(int fila, int col) {
        return Math.pow(-1, fila + col) * determinanteRec(menor(m, fila, col));
    }

    public Matriz inversa() throws MatrizRectangularE, MatrizSingularE {
        if (esRectangular()) {
            throw new MatrizRectangularE("Solo se puede calcular inversa de matrices cuadradas.");
        }
        double det = determinante();
        if (det == 0) {
            throw new MatrizSingularE("La matriz es singular (determinante cero), no tiene inversa.");
        }
        if (getFilas() == 1) {
            return new Matriz(new double[][]{{1}}).divEscalar(m[0][0]);
        }

        // Matriz de cofactores
        double[][] cof = new double[getFilas()][getColumnas()];
        for (int i = 0; i < getFilas(); i++) {
            for (int j = 0; j < getColumnas(); j++) {
                cof[i][j] = cofactor(i, j);
            }
        }
        Matriz adjunta = new Matriz(cof).traspuesta();
        return adjunta.divEscalar(det);
    }

    // ---------- Métodos de modificación (usados internamente) ----------
    public void setFila(int pos, double[] elem) {
        validarFila(pos, elem);
        double[][] nueva = new double[getFilas()][];
        for (int i = 0; i < getFilas(); i++) {
            nueva[i] = (i == pos) ? elem.clone() : m[i].clone();
        }
        this.m = nueva;
    }

    public void setColumna(int pos, double[] elem) {
        validarColumna(pos, elem);
        double[][] nueva = new double[getFilas()][getColumnas()];
        for (int i = 0; i < getFilas(); i++) {
            for (int j = 0; j < getColumnas(); j++) {
                nueva[i][j] = (j == pos) ? elem[i] : m[i][j];
            }
        }
        this.m = nueva;
    }

    public void addFila(double[] elem) {
        if (elem.length != getColumnas()) {
            throw new IllegalArgumentException("La nueva fila debe tener " + getColumnas() + " columnas.");
        }
        double[][] nueva = new double[getFilas() + 1][];
        for (int i = 0; i < getFilas(); i++) {
            nueva[i] = m[i].clone();
        }
        nueva[getFilas()] = elem.clone();
        this.m = nueva;
    }

    public void addColumna(double[] elem) {
        if (elem.length != getFilas()) {
            throw new IllegalArgumentException("La nueva columna debe tener " + getFilas() + " elementos.");
        }
        double[][] nueva = new double[getFilas()][getColumnas() + 1];
        for (int i = 0; i < getFilas(); i++) {
            System.arraycopy(m[i], 0, nueva[i], 0, getColumnas());
            nueva[i][getColumnas()] = elem[i];
        }
        this.m = nueva;
    }

    private void validarFila(int pos, double[] elem) {
        if (pos < 0 || pos >= getFilas()) {
            throw new IllegalArgumentException("Posición de fila inválida.");
        }
        if (elem.length != getColumnas()) {
            throw new IllegalArgumentException("La fila debe tener " + getColumnas() + " elementos.");
        }
    }

    private void validarColumna(int pos, double[] elem) {
        if (pos < 0 || pos >= getColumnas()) {
            throw new IllegalArgumentException("Posición de columna inválida.");
        }
        if (elem.length != getFilas()) {
            throw new IllegalArgumentException("La columna debe tener " + getFilas() + " elementos.");
        }
    }

    // ---------- Métodos estáticos para resolver sistemas ----------
    public static HashMap<Character, Double> resSistemaInv(List<Ecuacion> ecuaciones)
            throws SistemaIncompatibleE {
        if (ecuaciones == null || ecuaciones.isEmpty()) {
            throw new IllegalArgumentException("La lista de ecuaciones no puede estar vacía.");
        }

        // Verificar que todas tengan el mismo conjunto de variables
        Ecuacion primera = ecuaciones.get(0);
        for (int i = 1; i < ecuaciones.size(); i++) {
            if (!primera.esSemejante(ecuaciones.get(i))) {
                throw new SistemaIncompatibleE(
                        "Las ecuaciones no tienen el mismo conjunto de variables.");
            }
        }

        // Determinar el modelo (el de mayor orden, aunque todos deberían tener el mismo)
        Ecuacion modelo = primera;
        int maxOrden = primera.orden();
        for (Ecuacion e : ecuaciones) {
            if (e.orden() > maxOrden) {
                maxOrden = e.orden();
                modelo = e;
            }
        }

        if (ecuaciones.size() != maxOrden) {
            throw new SistemaIncompatibleE(
                    "El número de ecuaciones (" + ecuaciones.size() +
                            ") no coincide con el número de variables (" + maxOrden + ").");
        }

        // Construir matriz de coeficientes A y vector de términos independientes B
        Matriz A = formarMatriz(ecuaciones, modelo);
        if (A.determinante() == 0) {
            throw new SistemaIncompatibleE(
                    "El determinante de la matriz de coeficientes es cero. Sistema sin solución única.");
        }

        Matriz Ainv = A.inversa();
        Matriz B = formarMatrizInd(ecuaciones);
        Matriz X = Ainv.multiplicacion(B);

        // Mapear resultados a variables
        HashMap<Character, Double> resultados = new HashMap<>();
        List<Incognita> varsModelo = modelo.getEc();
        for (int i = 0; i < varsModelo.size(); i++) {
            resultados.put(varsModelo.get(i).getVariable(), X.m[i][0]);
        }
        return resultados;
    }

    private static Matriz formarMatriz(List<Ecuacion> ecuaciones, Ecuacion modelo) {
        double[][] coefs = new double[ecuaciones.size()][modelo.orden()];
        Matriz A = new Matriz(coefs);
        for (int i = 0; i < ecuaciones.size(); i++) {
            A.setFila(i, ecuaciones.get(i).convertirSistema(modelo));
        }
        return A;
    }

    private static Matriz formarMatrizInd(List<Ecuacion> ecuaciones) {
        double[][] ind = new double[ecuaciones.size()][1];
        Matriz B = new Matriz(ind);
        for (int i = 0; i < ecuaciones.size(); i++) {
            B.setFila(i, new double[]{ecuaciones.get(i).getVariableInd()});
        }
        return B;
    }

    // ---------- Métodos auxiliares para matrices especiales ----------
    public Matriz getIdentidad(int orden) {
        double[][] id = new double[orden][orden];
        for (int i = 0; i < orden; i++) {
            id[i][i] = 1;
        }
        return new Matriz(id);
    }

    public Matriz getNulo(int orden) {
        return new Matriz(new double[orden][orden]);
    }

    @Override
    public String toString() {
        return Arrays.deepToString(m);
    }

    public double[][] getM() {
        return m.clone(); // copia superficial (las filas son arreglos, pero se clonan en el constructor)
    }
}