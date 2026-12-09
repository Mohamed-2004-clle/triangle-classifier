package dz.univ;

/**
 * Classe un triangle a partir de la longueur de ses trois cotes.
 */
public class Triangle {

    public static final String EQUILATERAL = "EQUILATERAL";
    public static final String ISOSCELES = "ISOSCELES";
    public static final String SCALENE = "SCALENE";
    public static final String NOT_A_TRIANGLE = "NOT_A_TRIANGLE";
    public static final String INVALID = "INVALID";

    /**
     * Ordre des verifications : validite des cotes, puis existence du triangle,
     * puis categorie.
     */
    public String classify(int a, int b, int c) {
        if (hasNonPositiveSide(a, b, c)) {
            return INVALID;
        }
        if (!respectsTriangleInequality(a, b, c)) {
            return NOT_A_TRIANGLE;
        }
        if (a == b && b == c) {
            return EQUILATERAL;
        }
        if (a == b || b == c || a == c) {
            return ISOSCELES;
        }
        return SCALENE;
    }

    private static boolean hasNonPositiveSide(int a, int b, int c) {
        return a <= 0 || b <= 0 || c <= 0;
    }

    /**
     * Inegalite stricte : chaque somme de deux cotes doit depasser le troisieme.
     * Calcul en long pour eviter le depassement d'entier (CWE-190).
     */
    private static boolean respectsTriangleInequality(int a, int b, int c) {
        return (long) a + b > c
                && (long) a + c > b
                && (long) b + c > a;
    }
}
