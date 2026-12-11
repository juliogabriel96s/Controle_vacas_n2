package modelo;

public abstract class Pessoa {
    private int id;
    private String nome;
    private String email;

    public Pessoa(){}

    public Pessoa(  String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    public Pessoa( int id, String nome, String email) {
        this.nome = nome;
        this.email = email;
    }



    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void mostrarDados(){
        System.out.println("Id: " + getId());
        System.out.println("Nome: " + getNome());
        System.out.println("email: " + getEmail());}
}
