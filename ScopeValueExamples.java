
void main() {
    // Avant Java 25, on utilisait des ThreadLocal pour créer des variables spécifiques à un thread.
    // Cependant, cela pouvait entraîner des fuites de mémoire si les variables n'étaient pas correctement supprimées.

    ThreadLocal<String> value =  new ThreadLocal<>(); // value est mutable
    value.set("Hello, ThreadLocal !"); // moins adapté aux virtual threads
    IO.println(value.get());
    value.remove(); // nécessaire pour éviter les fuites de mémoire


    // A partir de Java 25, on peut utiliser ScopedValue pour créer des variables de portée limitée.
    // Cela permet de définir des variables qui ne sont accessibles que dans un certain contexte,
    ScopedValue<String> sv = ScopedValue.newInstance(); // sv est immutable

    ScopedValue.where(sv, "Hello, Scoped Value!").run(() -> {
        IO.println(sv.get());
    });
    // Pas besoin de remove, la variable est automatiquement nettoyée en dehors du contexte
}