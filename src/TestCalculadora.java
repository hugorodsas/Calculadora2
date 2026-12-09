public class TestCalculadora {

    public static void main(String[] args) {
        //hacemos el main con sus respectivos trys-catchs
        Calculadora calculadora = new Calculadora();

        try {

            System.out.println(
                    "Suma: " + calculadora.calcular(10, 5, "suma")
            );

            System.out.println(
                    "Resta: " + calculadora.calcular(10, 5, "resta")
            );

            System.out.println(
                    "Multiplicación: " +
                            calculadora.calcular(10, 5, "multiplicacion")
            );

            System.out.println(
                    "División: " + calculadora.calcular(10, 5, "division")
            );

            System.out.println(
                    "Otra operación: " +
                            calculadora.calcular(10, 5, "potencia")
            );

        } catch (OperacionNoValidaException e) {

            System.out.println("Error: " + e.getMessage());
        }

        try {

            System.out.println(
                    calculadora.calcular(10, 0, "division")
            );

        } catch (OperacionNoValidaException e) {

            System.out.println(e.getMessage());

        } catch (ArithmeticException e) {

            System.out.println("No se puede dividir entre cero.");
        }
    }
}

/*
 * OperacionNoValidaException hereda de Exception
 * porque es una excepción comprobada.
 *
 * El compilador obliga a capturarla o declararla con throws.
 *
 * ArithmeticException no necesita declararse porque
 * es una excepción no comprobada (RuntimeException).
 *
 * throw sirve para lanzar una excepción.
 * throws sirve para declarar que un método puede propagarla.
 */

