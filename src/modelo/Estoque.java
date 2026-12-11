package modelo;


public class Estoque {
    private int id;
    private double litros;

    public Estoque(int id, double litrs) {
        this.id = id;
        this.litros = litros;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getLitros() {
        return litros;
    }

    public void setLitros(double litros) {
        this.litros = litros;
    }

    public void receberProducao(ProducaoLeite producao) {

        litros += producao.getLitros();

        System.out.println("Leite adicionado ao estoque!");
    }

    public void registrarVenda(Vendas venda) {

        if (venda.getQtdLitros() > litros) {
            throw new IllegalArgumentException(
                    "Não existe leite suficiente no estoque!"
            );
        }

        litros -= venda.getQtdLitros();

        System.out.println("Estoque atualizado!");
    }
}
