import Calculo.Recomendacao;
import model.*;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        Recomendacao filtrar = new Recomendacao();

        Music music1 = new Music("Back to Black",
                "Back to Black é uma música intensa e emocional de Amy Winehouse.",
                "Amy Winehouse",
                2006,
                4);
        Music music2 = new Music(
                "Bohemian Rhapsody",
                "Bohemian Rhapsody é uma música icônica da banda Queen, lançada em 1975. A canção mistura rock, ópera e balada em uma estrutura única, contando uma história dramática e emocional que marcou a história da música.",
                "Queen",
                1975,
                6
        );

        Curso curso1 = new Curso(
                "Java: Orientação a Objetos",
                "Curso focado nos fundamentos de Orientação a Objetos em Java, abordando classes, atributos, métodos, herança, polimorfismo e boas práticas para desenvolvimento de aplicações.",
                "Paulo Silveira",
                2023,
                20
        );
        Curso curso2 = new Curso(
                "Spring Boot: criando uma API REST",
                "Curso prático sobre desenvolvimento de APIs REST com Spring Boot, ensinando criação de endpoints, boas práticas, organização de projetos e integração com banco de dados.",
                "Rodrigo Ferreira",
                2024,
                18
        );

        AudioBook audioBook1 = new AudioBook(
                "Uma Breve História do Tempo",
                "Audiobook científico escrito por Stephen Hawking que explica conceitos complexos da física, como o Big Bang, buracos negros, tempo e a origem do universo, de forma acessível ao público geral.",
                "Stephen Hawking",
                1988,
                8
        );
        AudioBook audiobook2 = new AudioBook(
                "O Gene Egoísta",
                "Audiobook científico de Richard Dawkins que apresenta a teoria da evolução sob a perspectiva dos genes, explicando de forma clara como a seleção natural atua e influencia o comportamento dos seres vivos.",
                "Richard Dawkins",
                1976,
                9
        );

        Palestra palestra1 = new Palestra(
                "Inteligência Artificial e o Futuro do Trabalho",
                "Palestra que discute como a inteligência artificial está transformando o mercado de trabalho, abordando automação, novas profissões e as habilidades mais valorizadas no futuro.",
                "Andrew Ng",
                2022,
                60
        );
        Palestra palestra2 = new Palestra(
                "Como Pensar Melhor com Ciência",
                "Palestra focada no desenvolvimento do pensamento crítico, explicando como usar o método científico para tomar decisões melhores e evitar vieses cognitivos no dia a dia.",
                "Neil deGrasse Tyson",
                2021,
                50
        );

        Podcast podcast1 = new Podcast(
                "Hipsters Ponto Tech",
                "Podcast sobre tecnologia, inovação e desenvolvimento de software, com conversas descontraídas sobre programação, carreira em TI e tendências do mercado.",
                "Paulo Silveira",
                2023,
                "Desenvolvedores",
                90
        );
        Podcast podcast2 = new Podcast(
                "Ciência Sem Fim",
                "Podcast que aborda temas científicos de forma acessível, discutindo ciência, tecnologia, história e curiosidades com convidados especialistas.",
                "Átila Iamarino",
                2022,
                "Sérgio Sacani",
                120
        );

        ArrayList<Audio> listaDeMusic = new ArrayList<>();
        listaDeMusic.add(music1);
        listaDeMusic.add(music2);
        listaDeMusic.add(palestra1);
        System.out.println(listaDeMusic.size());
        System.out.println(listaDeMusic.get(0).getTitulo());
        System.out.println(listaDeMusic);

        for (Audio audio : listaDeMusic) {
            System.out.println(audio);
        }

        boolean escolha = true;
        int escolhaItem = 0;

        while(escolha) {
            Menu.mostrarMenuCompleto();
            int conteudo = leitura.nextInt();
            switch (conteudo) {
                case 1:
                    Menu.mostrarMenuConteudo(music1.getTitulo(), music2.getTitulo());
                    escolhaItem = leitura.nextInt();
                    if (escolhaItem == 1) {
                        Menu.executarMenuInformacoes(music1, leitura);
                    } else if (escolhaItem == 2) {
                        Menu.executarMenuInformacoes(music2, leitura);
                    }
                    break;
                case 2:
                    Menu.mostrarMenuConteudo(curso1.getTitulo(), curso2.getTitulo());
                    escolhaItem = leitura.nextInt();
                    if (escolhaItem == 1) {
                        Menu.executarMenuInformacoes(curso1, leitura);
                    } else if (escolhaItem == 2) {
                        Menu.executarMenuInformacoes(curso2, leitura);
                    }
                    break;
                case 3:
                    Menu.mostrarMenuConteudo(audioBook1.getTitulo(), audiobook2.getTitulo());
                    escolhaItem = leitura.nextInt();
                    if (escolhaItem == 1) {
                        Menu.executarMenuInformacoes(audioBook1, leitura);
                    } else if (escolhaItem == 2) {
                        Menu.executarMenuInformacoes(audiobook2, leitura);
                    }
                    break;
                case 4:
                    Menu.mostrarMenuConteudo(palestra1.getTitulo(), palestra2.getTitulo());
                    escolhaItem = leitura.nextInt();
                    if (escolhaItem == 1) {
                        Menu.executarMenuInformacoes(palestra1, leitura);
                    } else if (escolhaItem == 2) {
                        Menu.executarMenuInformacoes(palestra2, leitura);
                    }
                    break;
                case 5:
                    Menu.mostrarMenuConteudo(podcast1.getTitulo(), podcast2.getTitulo());
                    escolhaItem = leitura.nextInt();
                    if (escolhaItem == 1) {
                        Menu.executarMenuInformacoes(podcast1, leitura);
                    } else if (escolhaItem == 2) {
                        Menu.executarMenuInformacoes(podcast2, leitura);
                    }
                    break;
                case 6:
                    escolha = false;
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida.");
                    break;
            }
            Menu.menuFinalizar();
            escolhaItem = leitura.nextInt();
            switch (escolhaItem){
                case 1 -> escolha = true;
                case 2 -> escolha = false;
                default -> System.out.println("Opção invalida");
            }
        }
    }
}