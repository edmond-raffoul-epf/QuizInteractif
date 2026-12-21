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

    public void lancer() {
        Scanner scanner = new Scanner(System.in);

        for (Question question : questions) {
            question.afficher();

            int choix;

            do {
                System.out.print("Votre réponse (numéro) : ");

                while (!scanner.hasNextInt()) {
                    System.out.println("Veuillez entrer un nombre.");
                    scanner.next();
                    System.out.print("Votre réponse : ");
                }

                choix = scanner.nextInt();

                if (choix < 1 || choix > 3) {
                    System.out.println("Choix invalide. Réessayez.");
                }

            } while (choix < 1 || choix > 3);

            if (question.verifierReponse(choix)) {
                System.out.println("Bonne réponse !");
                score++;
            } else {
                System.out.println("Mauvaise réponse !");
            }

            System.out.println();
        }

        System.out.println("Votre score : " + score + "/" + questions.size());
    }
}