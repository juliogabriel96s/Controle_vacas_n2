package modelo;

public class Funcionario extends Pessoa {
    private String cpf;
    private String cargo;

    public Funcionario(int id, String nome, String email, String cpf, String cargo) {
        super(id, nome, email);
        this.cpf = cpf;
        this.cargo = cargo;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    @Override
    public void mostrarDados() {
        super.mostrarDados();
        System.out.println("Cpf: " + getCpf());
        System.out.println("Cargo: " + getCargo());
    }
}
