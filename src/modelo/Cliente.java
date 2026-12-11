package modelo;

public class Cliente extends Pessoa {

    private int id;

    private String cnpj;



    public Cliente(String nome, String email, String cnpj) {
        super(nome, email);
        this.cnpj = cnpj;
    }

    public Cliente(int id, String nome, String email, String cnpj) {
        super(nome, email);
        this.cnpj = cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getCnpj() {
        return cnpj;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public void setId(int id) {
        this.id = id;
    }

    @Override
    public void mostrarDados() {
        super.mostrarDados();
        System.out.println("Cnpj: " + getCnpj());
    }
}

