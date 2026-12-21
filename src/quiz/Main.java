/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package quiz;

/**
 *
 * @author edmon
 */
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Quiz quiz = new Quiz();

        quiz.ajouterQuestion(new Question(
                "Quelle est la capitale de la France ?",
                new String[]{"Lyon", "Paris", "Marseille"},
                2
        ));

        quiz.ajouterQuestion(new Question(
                "Combien font 5 x 5 ?",
                new String[]{"10", "20", "25"},
                3
        ));

        quiz.ajouterQuestion(new Question(
                "Quelle planete est surnommee la planete rouge ?",
                new String[]{"Mars", "Venus", "Jupiter"},
                1
        ));
        quiz.ajouterQuestion(new Question(
                "Quelle est la plus grande planete du système solaire ?",
                new String[]{"Terre", "Jupiter", "Saturne"},
                2
        ));

        quiz.ajouterQuestion(new Question(
                "Qui a peint la Joconde ?",
                new String[]{"Pablo Picasso", "Vincent van Gogh", "Leonard de Vinci"},
                3
        ));

        quiz.ajouterQuestion(new Question(
                "Combien de continents existe-t-il ?",
                new String[]{"5", "6", "7"},
                3
        ));

        quiz.ajouterQuestion(new Question(
                "Quel est le symbole chimique de l'or ?",
                new String[]{"Ag", "Au", "Fe"},
                2
        ));

        quiz.ajouterQuestion(new Question(
                "En quelle annee a eu lieu le premier pas sur la Lune ?",
                new String[]{"1969", "1972", "1965"},
                1
        ));

        quiz.ajouterQuestion(new Question(
                "Quel est le plus grand ocean du monde ?",
                new String[]{"Atlantique", "Indien", "Pacifique"},
                3
        ));

        quiz.ajouterQuestion(new Question(
                "Combien de cotes possede un hexagone ?",
                new String[]{"5", "6", "8"},
                2
        ));

        String rejouer;

        do {
            quiz.lancer(scanner);

            System.out.print("Voulez-vous recommencer ? (oui/non) : ");
            rejouer = scanner.next();

        } while (rejouer.equalsIgnoreCase("oui"));

        System.out.println("Merci d'avoir joue !");

        scanner.close();
    }
}
