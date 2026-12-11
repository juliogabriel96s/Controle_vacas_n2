package modelo;

public class Cliente extends Pessoa {
    private String cnpj;

    public Cliente(int id, String nome, String email, String cnpj) {
        super(id, nome, email);
        this.cnpj = cnpj;
    }

    public String getCnpj() {
        return cnpj;
    }

    @Override
    public void mostrarDados() {
        super.mostrarDados();
        System.out.println("Cnpj: " + getCnpj());
    }
}

