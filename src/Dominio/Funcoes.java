package Dominio;

import java.util.Scanner;

public class Funcoes {
    public void boas_vindas(){
        System.out.println("================================");
        System.out.println("Bem vindo ao Sorteador de times");
        System.out.println("================================");
        System.out.print("Por favor, digite quantos Jogadores Deseja cadastrar: ");
    }

    public void menu(){
        System.out.println("================================");
        System.out.println("Escolha uma das opções abaixo: ");
        System.out.println("1 - Adicionar Jogadores");
        System.out.println("2 - Mostrar Jogadores");
        System.out.println("3 - Sortear times");
        System.out.println("4 - Sair");
        System.out.println("================================");
    }

    public void ordenar(Jogador[] jogadores, int jogadoresAdicionados){
        for (int i = 0; i < jogadoresAdicionados - 1; i++){
            for (int j = 0; j < jogadoresAdicionados - 1 - i; j++){
                if (jogadores[j].habilidade < jogadores[j + 1].habilidade){
                    Jogador temporario = jogadores[j];
                    jogadores[j] = jogadores[j +1];
                    jogadores[j + 1] = temporario;
                }
            }
        }
    }

    public void opcao1(Jogador[] jogadores, int numeroJogadoresAdicionados){
        Scanner input = new Scanner(System.in);
        Jogador jogador = new Jogador();

        System.out.println("Digite o Nome do Jogador(a): ");
        jogador.nome = input.nextLine();

        System.out.println("Digite a Habilidade de "+jogador.nome+": ");
        jogador.habilidade = input.nextDouble();

        jogadores[numeroJogadoresAdicionados] = jogador;

    }

    public void opcao2(Jogador[] jogadores, int numeroJogadoresAdicionados){
        for (int i = 0; i < numeroJogadoresAdicionados; i++){
            System.out.println();
            System.out.println("Jogador "+(i+1));
            System.out.println("Nome: "+jogadores[i].nome);
            System.out.println("Habilidade: "+jogadores[i].habilidade);
            System.out.println();
        }
    }

    public void opcao3(Jogador[] jogadores, int jogadoresPorTime, int numeroTotalJogadores){
        Times times = new Times();
        int totalTimes = (int) Math.ceil((double) numeroTotalJogadores / jogadoresPorTime);
        Sorteador sorteio = new Sorteador();

        times = sorteio.sorteio(jogadores, totalTimes, numeroTotalJogadores);

        System.out.println("TIMES SORTEADOS");
        // Exibição dos times e seu Overrall
        for(int timeX = 0; timeX < totalTimes; timeX++){
            double forcaTime = times.calculoOverrallTime(times.equipes[timeX], times.equipes[timeX].length);

            System.out.println("TIME "+(timeX+1)+":");
            System.out.println("Overrall: "+forcaTime);

            for (int posicao = 0; posicao < times.equipes[timeX].length; posicao++){
                System.out.println(times.equipes[timeX][posicao].nome + " - "+times.equipes[timeX][posicao].habilidade);
            }

            System.out.println(" ");
        }
    }
}
