package modelo;

public class Animal {
    private int id;
    private String brinco;
    private String nome;
    private String raca;
    private int idade;

    public Animal(){}

    public Animal(int id, String brinco, String nome, String raca, int idade) {
        this.id = id;
        this.brinco = brinco;
        this.nome = nome;
        this.raca = raca;
        this.idade = idade;
    }



    public String getBrinco() {
        return brinco;
    }

    public String getNome() {
        return nome;
    }

    public String getRaca() {
        return raca;
    }

    public int getIdade() {
        return idade;
    }

    public void mostrarDados(){
        System.out.println("Brinco: " + getBrinco());
        System.out.println("Nome: " + getNome());
        System.out.println("Raça: " + getRaca());
        System.out.println("Idade: " + getIdade());
    }
}
