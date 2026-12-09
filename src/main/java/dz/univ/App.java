package dz.univ;

/**
 * Point d'entree : affiche la classification de quelques triangles.
 */
public class App {

    public static void main(String[] args) {
        Triangle triangle = new Triangle();
        int[][] exemples = {
            {5, 5, 5}, {5, 5, 3}, {4, 5, 6}, {0, 4, 5}, {2, 3, 5},
            {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE}
        };
        for (int[] t : exemples) {
            System.out.println("(" + t[0] + ", " + t[1] + ", " + t[2] + ") -> "
                    + triangle.classify(t[0], t[1], t[2]));
        }
    }
}
