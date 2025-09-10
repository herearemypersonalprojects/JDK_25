static String fetchUser() {
    return "User: Quoc-Anh";
}

// avant Java 25, on utilisait des threads classiques pour exécuter des tâches en parallèle.
// Cela pouvait entraîner des problèmes de gestion des threads, de synchronisation et de performance.
// De plus, la création et la gestion des threads étaient coûteuses en termes de ressources.
static void beforeJdk25() throws InterruptedException {
    Thread t1 = new Thread(() -> {
        String user = fetchUser();
        IO.println(user);
    });
    Thread t2 = new Thread(() -> {
        String user = fetchUser();
        IO.println(user);
    });
    t1.start();
    t2.start();

    t1.join();
    t2.join();
}
    /*
     Limitations :
        Gestion manuelle des threads (start, join).
        Pas de propagation d’erreurs.
        Pas de timeout ou d’annulation intégrée.
        Difficile à maintenir et à observer.
     */

// A partir de Java 25, on peut utiliser la structured concurrency pour exécuter des tâches en parallèle de manière plus simple et plus efficace.
// La structured concurrency permet de regrouper plusieurs tâches dans un même contexte d'exécution,
// ce qui facilite la gestion des threads et améliore la performance.
static void withJdk25() throws InterruptedException {
    try (var scope = StructuredTaskScope.<String>open()) {
        var future1 = scope.fork(() -> fetchUser());
        var future2 = scope.fork(() -> fetchUser());

        scope.join();           // Attendre que toutes les tâches soient terminées

        IO.println(future1.get()); // Récupérer le résultat de la première tâche
        IO.println(future2.get()); // Récupérer le résultat de la deuxième tâche
    }
}
    /*
     Avantages :
        Gestion automatique des threads.
        Propagation des erreurs entre les tâches.
        Support intégré pour le timeout et l’annulation.
        Code plus lisible et maintenable.
     */

void main() throws InterruptedException {
    beforeJdk25();
    withJdk25();
}


