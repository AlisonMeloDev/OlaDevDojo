package academy.devdojo.maratonajava.javacore.Gassociacao.test;

import academy.devdojo.maratonajava.javacore.Gassociacao.dominio.Jogador;
import academy.devdojo.maratonajava.javacore.Gassociacao.dominio.Time;

public class JogadorTest03 {
    public static void main(String[] args) {
        Jogador jogador = new Jogador("Alison");
        Time time = new Time ("Brasil");
        Jogador[] jopgadores = {jogador};

        jogador.setTime(time);
        time.setJogadores(jopgadores);

        System.out.println("---- Jogador -----");
        jogador.imprime();

        System.out.println("---- Time -----");
        time.imprime();

    }
}
