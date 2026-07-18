package academy.devdojo.maratonajava.javacore.Fmodificadoresstatico.dominio;

import java.sql.SQLOutput;

public class Anime {
    private String nome;
    private static int[] episodios;

    //1 - Alocado espaço em memoria pro objeto
    //2 - Cada atributo de classe é criado e inicializado com velores default ou o quer for passado
    //3 - Bloco de inicialização é executado
    //4 Construtor é executado


    static {
        System.out.println("dentro do bloco de iniciliazacao estatico 1 ");
    }
    static {
        System.out.println("dentro do bloco de iniciliazacao estatico 2 ");
    }
    static {
        System.out.println("Dentro do bloco de inicializacao estatico 3");
        episodios = new int[100];
        for (int i = 0; i < episodios.length; i++) {
            episodios[i] = i+1;
        }

    }

    public Anime() {
        for (int episodios: Anime.episodios){

            System.out.print(episodios + " ");
        }
    }

    public Anime(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public int[] getEpisodios() {
        return episodios;
    }
}
