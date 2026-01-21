package model;

public class Podcast extends Audio{
    private String convidado;


    public Podcast(String titulo, String descricao, String criadorConteudo, int anoLancamento,String convidado, int duracaoEmMinutos) {
        super(titulo, descricao, criadorConteudo, anoLancamento, duracaoEmMinutos);
        this.convidado = convidado;
    }

    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("Convidado: " + convidado);
    }
}
