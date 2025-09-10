
import java.util.function.Supplier;


public class StableValueExamples {
    static void example1_no_cache() {
        // avant Java 25, on utilisait souvent des variables pour stocker des valeurs stables
        // mais cela pouvait entraîner des problèmes de synchronisation dans les environnements multi-thread
        // ou des recomputations inutiles
        final Supplier<String> supplier = () -> {
            IO.println("Computing value...");
            return "Hello, Stable Value!";
        };

        // Chaque appel à supplier.get() recompute la valeur
        IO.println(supplier.get());
        IO.println(supplier.get());

        // A partir de Java 25, on peut utiliser StableValue pour créer des valeurs stables
        // qui sont computées une seule fois et mises en cache
        // Sécurité et performance accrues.
        // Compatible avec ScopedValue, virtual threads, et structured concurrency.

        var stableValue = StableValue.<String>of();
        var msg = stableValue.orElseSet(() -> {
            IO.println("Computing value..."); // Ceci ne s'affichera qu'une seule fois
            return "Hello, Stable Value!";
        });

        // La valeur est calculée une seule fois, puis mise en cache
        System.out.println(msg); // Affiche "Computing value..." puis "Hello, Stable Value!"
        System.out.println(msg); // Affiche seulement "Hello, Stable Value!" (pas de recalcul)


    }
    static void example2_with_virtual_thread() {
        // Exemple avec un virtual thread
        var stableValue = StableValue.<String>of();
        var msg = stableValue.orElseSet(() -> {
            IO.println("Computing value..."); // Ceci ne s'affichera qu'une seule fois
            return "Hello, Stable Value!";
        });

        Thread vt = Thread.startVirtualThread(() -> {
            IO.println(msg);
            IO.println(msg);
        });

        try {
            vt.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    void main() {
        example1_no_cache();
        example2_with_virtual_thread();
    }
}
