/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quiz;

/**
 *
 * @author edmon
 */
public class Question {

    private String enonce;
    private String[] reponses;
    private int bonneReponse;

    public Question(String enonce, String[] reponses, int bonneReponse) {
        this.enonce = enonce;
        this.reponses = reponses;
        this.bonneReponse = bonneReponse;
    }

    public void afficher() {
        System.out.println(enonce);

        for (int i = 0; i < reponses.length; i++) {
            System.out.println((i + 1) + ". " + reponses[i]);
        }
    }

    public boolean verifierReponse(int choix) {
        return choix == bonneReponse;
    }

    public int getNombreReponses() {
        return reponses.length;
    }
}
