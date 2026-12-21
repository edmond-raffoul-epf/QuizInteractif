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

        String rejouer;

        do {
            quiz.lancer(scanner);

            System.out.print("Voulez-vous recommencer ? (oui/non) : ");
            rejouer = scanner.next();

        } while (rejouer.equalsIgnoreCase("oui"));

        System.out.println("Merci d'avoir joué !");

        scanner.close();
    }
}