import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter the number of equations (and variables): ");
            int n = Integer.parseInt(sc.nextLine().trim());

            if (n <= 0) {
                System.out.println("The number must be positive.");
                return;
            }

            if (n > 26) {
                System.out.println("This program supports up to 26 variables (a..z).");
                return;
            }
            char[] vars = new char[n];
            for (int i = 0; i < n; i++) {
                vars[i] = (char) ('a' + i);
            }

            List<Ecuacion> ecuaciones = new ArrayList<>();

            System.out.println("For each equation, enter the " + n + " coefficients followed by the constant term.");
            System.out.println("Example: 2 3 -1 5  (for 2x + 3y - z = 5)");

            for (int eq = 1; eq <= n; eq++) {
                System.out.print("Equation " + eq + ": ");
                String line = sc.nextLine().trim();
                String[] parts = line.split("\\s+");
                if (parts.length != n + 1) {
                    System.out.println("Error: Expected " + (n + 1) + " numbers. Try again.");
                    eq--;
                    continue;
                }

                double[] coefficients = new double[n];
                double constant = 0;
                try {
                    for (int i = 0; i < n; i++) {
                        coefficients[i] = Double.parseDouble(parts[i]);
                    }
                    constant = Double.parseDouble(parts[n]);
                } catch (NumberFormatException e) {
                    System.out.println("Error: Enter valid numbers.");
                    eq--;
                    continue;
                }

                List<Incognita> terms = new ArrayList<>();
                for (int i = 0; i < n; i++) {
                    if (coefficients[i] != 0) {
                        terms.add(new Incognita(coefficients[i], vars[i]));
                    }
                }

                ecuaciones.add(new Ecuacion(terms, constant));
            }

            HashMap<Character, Double> solution = Matriz.resSistemaInv(ecuaciones);

            System.out.println("\nSolution:");
            for (Map.Entry<Character, Double> entry : solution.entrySet()) {
                System.out.println(entry.getKey() + " = " + entry.getValue());
            }

        } catch (SistemaIncompatibleE e) {
            System.out.println("The system is not compatible determined: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Number format error.");
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}