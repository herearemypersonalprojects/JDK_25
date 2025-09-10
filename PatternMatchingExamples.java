public class PatternMatchingExamples {
    static void example1(Object obj) {
        // Avant Java 25, on utilisait instanceof avec un cast explicite
        if (obj instanceof String) {
            String s = (String) obj;
            IO.println("String of length " + s.length());
        }

        // A partir de Java 25, on peut utiliser le pattern matching avec un cast implicite
        if (obj instanceof String s) {
            IO.println("String of length " + s.length());
        }

        /*
         Avantages :
            Pas de cast nécessaire.
            Le type primitif est directement extrait.
            Plus lisible et performant.
         */
    }

    static void example2withSwitch() {
        Object obj = 3.14;
        switch (obj) {
            case Integer i -> IO.println("Integer: " + i);
            case String s -> IO.println("String: " + s);
            case Double d -> IO.println("Double: " + d);
            default -> IO.println("Unknown type");
        }
        /*
            Avantages:
            Le switch devient plus puissant et expressif.
            On peut directement matcher des valeurs primitives
            sans les envelopper (Integer, Double, etc.).
         */
    }

    static void example3withRecord() {
        record Point(Object x, Object y) {}
        Object obj = new Point(1, 2.5);
        if (obj instanceof Point(int x, double y)) {
            IO.println("Point coordinates: (" + x + ", " + y + ")");
        }
        /*
            Avantages:
            Permet de décomposer facilement des objets complexes.
            Améliore la lisibilité du code.
         */
    }

    void main() {
        example1("Hello, Pattern Matching!");
        example2withSwitch();
        example3withRecord();
    }
}
