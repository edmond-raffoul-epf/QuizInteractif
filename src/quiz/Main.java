/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package quiz;

/**
 *
 * @author edmon
 */
public class Main {

    public static void main(String[] args) {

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
                "Quelle planète est surnommée la planète rouge ?",
                new String[]{"Mars", "Vénus", "Jupiter"},
                1
        ));

        quiz.lancer();
    }
}
