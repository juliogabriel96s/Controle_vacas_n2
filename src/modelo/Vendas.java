package modelo;

public class Vendas {
    private int id;
    private double litros;
    private double valorTotal;
    private Cliente cliente;
    private Funcionario funcionario;

    public Vendas(){

    }

    public Vendas(int id, double litros, double valorTotal, Cliente cliente, Funcionario funcionario) {
        this.id = id;
        this.litros = litros;
        this.valorTotal = valorTotal;
        this.cliente = cliente;
        this.funcionario = funcionario;
    }

    public int getId() {
        return id;
    }

    public double getLitros() {
        return litros;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public void mostrarDados(){
        System.out.println("Id: " + getId());
        System.out.println("Quantidade de litros de leite: " + getLitros());
        System.out.println("Valor total: " + getValorTotal());
        System.out.println("Cliente: " + getCliente());
        System.out.println("Funcionario: " + getFuncionario());
    }
}

