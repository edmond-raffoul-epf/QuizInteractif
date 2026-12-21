/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quiz;

/**
 *
 * @author edmon
 */
import java.util.ArrayList;
import java.util.Scanner;

public class Quiz {

    private ArrayList<Question> questions;
    private int score;

    public Quiz() {
        questions = new ArrayList<>();
        score = 0;
    }

    public void ajouterQuestion(Question question) {
        questions.add(question);
    }

    public void lancer(Scanner scanner) {
        score = 0;

        System.out.println("\n================================");
        System.out.println("       BIENVENUE AU QUIZ");
        System.out.println("================================");

        for (int i = 0; i < questions.size(); i++) {

            System.out.println("\nQuestion " + (i + 1) + "/" + questions.size());
            System.out.println("--------------------------------");

            Question question = questions.get(i);
            question.afficher();

            int choix;

            do {
                System.out.print("\nVotre reponse : ");

                while (!scanner.hasNextInt()) {
                    System.out.println("Veuillez entrer un nombre.");
                    scanner.next();
                    System.out.print("Votre reponse : ");
                }

                choix = scanner.nextInt();

                if (choix < 1 || choix > question.getNombreReponses()) {
                    System.out.println("Choix invalide. Réessayez.");
                }

            } while (choix < 1 || choix > 3);

            if (question.verifierReponse(choix)) {
                System.out.println("Bonne reponse !");
                score++;
            } else {
                System.out.println("Mauvaise reponse !");
            }
        }

        System.out.println("\n================================");
        System.out.println("          RESULTAT FINAL");
        System.out.println("================================");
        System.out.println("Votre score : " + score + "/" + questions.size());
        double pourcentage = (double) score / questions.size() * 100;

        System.out.println("Pourcentage de reussite : " + pourcentage + "%");
        System.out.println("================================\n");
    }
}
