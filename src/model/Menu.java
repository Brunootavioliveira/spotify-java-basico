package model;

import Calculo.Recomendacao;

import java.util.Scanner;

public class Menu {
    public static void mostrarMenuCompleto() {
        System.out.println("""
                Qual conteúdo deseja escutar:
                1: Música
                2: Curso
                3: AudioBook
                4: Palestra
                5: Podcast
                6: Sair
                """);
    }

    public static void mostrarMenuConteudo(String m1, String m2) {
        System.out.printf("""
                            Opções:
                            1: %s
                            2: %s
                            """.formatted(m1,m2));
    }
    public static void mostrarMenuInformacoes() {
        System.out.printf("""
                            Opções:
                            1: Reproduzir
                            2: Informações do conteúdo
                            """);
    }

    public static void executarMenuInformacoes(Audio audio, Scanner leitura) {
        Recomendacao filtrar = new Recomendacao();
        mostrarMenuInformacoes();
        int opcoesFinais = leitura.nextInt();

        switch (opcoesFinais){
            case 1:
                audio.reproduzir();
                System.out.println("Reproduzindo...");
                System.out.println("""
                                Curtiu ?
                                1: Sim
                                2: Não
                                """);
                int opcao = leitura.nextInt();
                if (opcao == 1) {
                    audio.curtir();
                    System.out.println("Você curtiu esse conteúdo ❤️");
                } else if (opcao == 2) {
                    System.out.println("Ok, seguimos sem curtir.");
                } else {
                    System.out.println("Opção inválida.");
                }
                break;
            case 2:
                audio.mostrarInformacoes();
                filtrar.filtra(audio);
                break;
            default:
                System.out.println("Opção inválida");
                break;
        }
    }
    public static void menuFinalizar() {
        System.out.println("""
                1: Voltar
                2: Encerrar
                """);
    }
}
