// exports java.util, which includes java.util.Date
// exports java.sql, which also includes java.sql.Date

import java.sql.Date;

void main() {
    // avant Java 25, il fallait utiliser le nom complet pour différencier les deux Dates
    // java.util.Date utilDate = new java.util.Date();
    // java.sql.Date sqlDate = new java.sql.Date(System.currentTimeMillis());
    java.util.Date utilDate = new java.util.Date();
    Date sqlDate = new Date(System.currentTimeMillis());

    IO.println("java.util.Date: " + utilDate);
    IO.println("java.sql.Date: " + sqlDate);

    // A partir de Java 25, on peut utiliser des déclarations d'importation de modules
    // pour importer des modules spécifiques et éviter les conflits de noms.
    // Cela améliore la lisibilité du code et facilite la gestion des dépendances.
    Date date = new Date(System.currentTimeMillis());
    IO.println("Imported java.sql.Date: " + date);
}
