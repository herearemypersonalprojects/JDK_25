static class Father {
    Father() {
        System.out.println("Father()");
    }
}

/*
 * 1. Constructeurs flexibles
 * Permet d'appeler explicitement le constructeur de la classe parente
 * à n'importe quel endroit dans le constructeur de la classe enfant.
 * 2. Améliore la lisibilité du code en rendant explicite l'appel au constructeur parent.
 * 3. Facilite la gestion des dépendances entre classes.
 * 4. Permet d'initialiser des variables avant l'appel au constructeur parent.
 */
static class Child extends Father {
    String name;
    Child(String name) {
        IO.println("Before super()");
        this.name = name; // Avant, interdit avant super()
        super(); // Appel explicite au constructeur de la classe parente
        IO.println("After super()");
    }
}

void main() {
    var _ = new Child("John");
}