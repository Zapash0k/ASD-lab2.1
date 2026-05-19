import java.util.Scanner;

public class Main {

    // ==============================
    // ФУНКЦІЯ ДЛЯ ІНТЕГРУВАННЯ
    // ==============================

    public static double f(double x) {

        return Math.sin(x)
                / Math.sqrt(x * x + 1);
    }

    // ==============================
    // ФУНКЦІЯ ДЛЯ РІВНЯННЯ
    // ==============================

    public static double equation(double x) {

        return x * x * x
                - 2 * x * x
                - 6 * x
                - 1;
    }

    // ==============================
    // МЕТОД ПРЯМОКУТНИКІВ
    // ==============================

    public static double rectangleMethod(
            double a,
            double b,
            double h
    ) {

        double sum = 0;

        for (double x = a; x < b; x += h) {

            sum += f(x) * h;
        }

        return sum;
    }

    // ==============================
    // МЕТОД ТРАПЕЦІЙ
    // ==============================

    public static double trapezoidMethod(
            double a,
            double b,
            double h
    ) {

        double sum = 0;

        for (double x = a; x < b; x += h) {

            sum += (
                    f(x)
                            + f(x + h)
            ) / 2 * h;
        }

        return sum;
    }

    // ==============================
    // МЕТОД СІМПСОНА
    // ==============================

    public static double simpsonMethod(
            double a,
            double b,
            double h
    ) {

        double sum = 0;

        for (
                double x = a;
                x < b;
                x += 2 * h
        ) {

            sum += (
                    f(x)
                            + 4 * f(x + h)
                            + f(x + 2 * h)
            ) * h / 3;
        }

        return sum;
    }

    // ==============================
    // МЕТОД ПОЛОВИНЧАСТОГО ДІЛЕННЯ
    // ==============================

    public static double bisectionMethod(
            double a,
            double b,
            double eps
    ) {

        if (
                equation(a)
                        * equation(b) > 0
        ) {

            throw new RuntimeException(
                    "На інтервалі немає кореня!"
            );
        }

        double c;

        while (
                Math.abs(b - a) > eps
        ) {

            c = (a + b) / 2;

            if (
                    equation(a)
                            * equation(c) < 0
            ) {

                b = c;
            }
            else {

                a = c;
            }
        }

        return (a + b) / 2;
    }

    // ==============================
    // МЕТОД ДОТИЧНИХ
    // ==============================

    public static double derivative(
            double x
    ) {

        return 3 * x * x
                - 4 * x
                - 6;
    }

    public static double newtonMethod(
            double x0,
            double eps
    ) {

        double x;

        do {

            x = x0
                    - equation(x0)
                    / derivative(x0);

            if (
                    Math.abs(x - x0)
                            < eps
            ) {
                break;
            }

            x0 = x;

        } while (true);

        return x;
    }

    // ==============================
    // МЕТОД ХОРД
    // ==============================

    public static double chordMethod(
            double a,
            double b,
            double eps
    ) {

        double x;

        do {

            x = a
                    - equation(a)
                    * (b - a)
                    / (
                    equation(b)
                            - equation(a)
            );

            if (
                    equation(a)
                            * equation(x) < 0
            ) {

                b = x;
            }
            else {

                a = x;
            }

        } while (
                Math.abs(equation(x)) > eps
        );

        return x;
    }

    // ==============================
    // MAIN
    // ==============================

    public static void main(String[] args) {

        Scanner scanner =
                new Scanner(System.in);

        // ==========================
        // ПЕРШИЙ РІВЕНЬ
        // ==========================

        System.out.println(
                "ОБЧИСЛЕННЯ ІНТЕГРАЛА"
        );

        System.out.print(
                "Введіть початок інтервалу a: "
        );

        double a =
                scanner.nextDouble();

        System.out.print(
                "Введіть кінець інтервалу b: "
        );

        double b =
                scanner.nextDouble();

        System.out.print(
                "Введіть крок h: "
        );

        double h =
                scanner.nextDouble();

        double rectangles =
                rectangleMethod(a, b, h);

        double trapezoids =
                trapezoidMethod(a, b, h);

        double simpson =
                simpsonMethod(a, b, h);

        System.out.printf(
                "\nМетод прямокутників: %.6f\n",
                rectangles
        );

        System.out.printf(
                "Метод трапецій: %.6f\n",
                trapezoids
        );

        System.out.printf(
                "Метод Сімпсона: %.6f\n",
                simpson
        );

        // ==========================
        // ДРУГИЙ РІВЕНЬ
        // ==========================

        System.out.println(
                "\nПОШУК КОРЕНІВ РІВНЯННЯ"
        );

        System.out.print(
                "Введіть ліву межу: "
        );

        double left =
                scanner.nextDouble();

        System.out.print(
                "Введіть праву межу: "
        );

        double right =
                scanner.nextDouble();

        double eps = 0.0001;

        try {

            double root1 =
                    bisectionMethod(
                            left,
                            right,
                            eps
                    );

            System.out.printf(
                    "\nМетод половинчастого ділення: %.6f\n",
                    root1
            );

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }

        double root2 =
                newtonMethod(
                        left,
                        eps
                );

        System.out.printf(
                "Метод дотичних: %.6f\n",
                root2
        );

        double root3 =
                chordMethod(
                        left,
                        right,
                        eps
                );

        System.out.printf(
                "Метод хорд: %.6f\n",
                root3
        );

        scanner.close();
    }
}