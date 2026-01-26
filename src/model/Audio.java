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

    public String getDescricao() {
        return descricao;
    }

    public String getCriadorConteudo() {
        return criadorConteudo;
    }

    public int getAnoLancamento() {
        return anoLancamento;
    }

    public int getDuracaoEmMinutos() {
        return duracaoEmMinutos;
    }

    public int getTotalReproducao() {
        return totalReproducao;
    }

    public int getCurtidas() {
        return curtidas;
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

    @Override
    public String toString() {
        return "Nome: " + getTitulo() + " (" + this.getAnoLancamento() + ")";
    }
}
