public class SistemaDeSom {
    public void ligar() {
        System.out.println("Sistema de som: ligando...");
    }

    public void desligar() {
        System.out.println("Sistema de som: desligando...");
    }

    public void definirModoSurround(boolean ativo) {
        if (ativo) {
            System.out.println("Sistema de som: modo surround ativado.");
        } else {
            System.out.println("Sistema de som: modo surround desativado.");
        }
    }
}