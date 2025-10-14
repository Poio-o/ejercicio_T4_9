public class App {
    public static void main(String[] args) throws Exception {
        try {
            System.out.println(
                    """
                            Este programa resuelve ecuaciones de segundo grado.
                            ax^2 + bx + c = 0
                            Por favor, introduzca los valores.
                                    """);
            double a = Double.parseDouble(System.console().readLine("a = "));
            double b = Double.parseDouble(System.console().readLine("b = "));
            double c = Double.parseDouble(System.console().readLine("c = "));
            double x;

            if (a == 0 && b == 0) {
                if (c == 0) {
                    System.out.println("La ecuación tiene infinitas soluciones");
                } else {
                    System.out.println("La ecuación no tiene solución");
                }
            } else if (a == 0) {
                x = -c / b;
                System.out.printf("x = %f", x);
            } else {
                double disc = Math.pow(b, 2) - 4.0 * a * c;
                if (disc < 0) {
                    System.out.println("No tiene soluciones reales");
                } else if (disc == 0) {
                    x = -b / (2.0 * a);
                    System.out.printf("""
                            x1 = %f
                            x2 = %f
                                """, x, x);
                } else {
                    x = (-b + Math.sqrt(disc)) / (2.0 * a);
                    double x2 = (-b - Math.sqrt(disc)) / (2.0 * a);
                    System.out.printf("""
                            x1 = %f
                            x2 = %f
                                """, x, x2);
                }
            }
        } catch (NullPointerException e) {
            System.out.println("Introduce un valor");
        } catch (NumberFormatException e) {
            System.out.println("Introduce un número válido");
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error inesperado");
        }
    }
}
