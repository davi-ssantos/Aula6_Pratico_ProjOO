// Subsistema responsável pelo projetor
public class Projetor {

    public void ligar() {
        System.out.println("Projetor: ligando...");
    }

    public void desligar() {
        System.out.println("Projetor: desligando...");
    }

    public void definirModo(String modo) {
        System.out.println("Projetor: modo definido para " + modo);
    }
}
