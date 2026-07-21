package academy.devdojo.maratonajava.javacore.Csobrecargametodos.dominio;

public class Anime {

    private  String nome;
    private  int episodios;
    private String tipo;
    private String genero;

    public Anime(){

    }

    public void init(String nome, int episodios, String tipo){
        this.nome = nome;
        this.episodios = episodios;
        this.tipo = tipo;
    }

    public void init(String nome, int episodios, String tipo, String genero){
        this.init(nome, episodios, tipo);
        this.genero = genero;
    }

    public void imprime(){
        System.out.println(this.nome);
        System.out.println(this.episodios);
        System.out.println(this.tipo);
        System.out.println(this.genero);

    }

    public void setTipo(String tipo){
        this.tipo = tipo;
    }
    public String getTipo(){
        return this.tipo;
    }

    public void setEpisodios(int episodios){
        this.episodios = episodios;
    }
    public int getEpisodios(){
        return this.episodios;
    }

    public void setNome(String nome){
        this.nome = nome;
    }
    public String getNome(){
        return this.nome;
    }

    public void setGenero(String genero){
        this.genero = genero;
    }
    public String getGenero(){
        return this.genero;
    }

    }


