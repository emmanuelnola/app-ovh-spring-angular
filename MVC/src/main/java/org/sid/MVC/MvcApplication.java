package org.sid.MVC;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class MvcApplication {

    public static void main(String[] args) {
        System.out.println("🚀 Démarrage de l'application...");

        try {
            Class.forName("org.mariadb.jdbc.Driver");
            System.out.println("✅ Driver MariaDB chargé");
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Driver MariaDB non trouvé - Vérifiez le pom.xml");
            System.exit(1);
        }

        SpringApplication.run(MvcApplication.class, args);
        System.out.println("🎉 Application démarrée avec succès !");
    }
}