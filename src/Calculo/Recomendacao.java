package Calculo;

public class Recomendacao {
    public void filtra(Classificavel classificavel) {
        System.out.print(classificavel.getTitulo() + " - ");

        if (classificavel.getClassificavel() >= 4) {
            System.out.println("Preferidos");
        } else if(classificavel.getClassificavel() >= 2) {
            System.out.println("Bem avaliado");
        } else {
            System.out.println("Escute...");
        }
    }
}
