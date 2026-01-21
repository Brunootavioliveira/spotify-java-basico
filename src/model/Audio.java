package model;

import Calculo.Classificavel;

public class Audio implements Classificavel {
    private String titulo;
    private String descricao;
    private String criadorConteudo;
    private int anoLancamento;
    private int duracaoEmMinutos;
    private int totalReproducao;
    private int curtidas;

    public Audio(String titulo, String descricao, String criadorConteudo, int anoLancamento, int duracaoEmMinutos) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.criadorConteudo = criadorConteudo;
        this.duracaoEmMinutos = duracaoEmMinutos;
        this.anoLancamento = anoLancamento;
    }

    public void mostrarInformacoes() {
        System.out.printf("""
                Titulo: %s
                Descrição: %s
                Criador conteudo: %s
                Ano de lançamento: %d
                Duração em Minutos: %d
                Total de reproduções: %d
                Total de Curtidas: %d
                """, titulo,descricao,criadorConteudo,anoLancamento,duracaoEmMinutos,totalReproducao,curtidas);
    }

    public String getTitulo() {
        return titulo;
    }

    public void reproduzir() {
        totalReproducao++;
    }

    public void curtir() {
        curtidas++;
    }

    @Override
    public int getClassificavel() {
        return curtidas;
    }
}
