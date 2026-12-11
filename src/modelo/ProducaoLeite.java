package modelo;

public class ProducaoLeite {
    private String id;
    private double litros;
    private Animal animal;

    public ProducaoLeite(){

    }

    public ProducaoLeite(String id, double litros, Animal animal) {
        this.id = id;
        this.litros = litros;
        this.animal = animal;
    }

    public String getId() {
        return id;
    }

    public Animal getAnimal() {
        return animal;
    }

    public double getLitros() {
        return litros;
    }
    public void mostrarDados(){
        System.out.println("Id: " + getId());
        System.out.println("Quantidade litros de leite: " + getLitros());
        System.out.println("Animal: " + getAnimal());
    }
}
