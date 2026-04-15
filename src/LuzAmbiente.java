// Subsistema responsável pelas luzes do ambiente
public class LuzAmbiente {

    public void ligar() {
        System.out.println("Luz ambiente: ligando...");
    }

    public void desligar() {
        System.out.println("Luz ambiente: desligando...");
    }

    public void definirIntensidade(int porcentagem) {
        System.out.println("Luz ambiente: intensidade definida para " + porcentagem + "%");
    }
}
