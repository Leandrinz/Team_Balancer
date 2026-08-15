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
        System.out.println("1 - Adicionar Jogador");
        System.out.println("2 - Mostrar Jogadores");
        System.out.println("3 - Sortear times");
        System.out.println("4 - Sair");
        System.out.println("================================");
    }

    public void ordenar(Jogador[] jogadores, int jogadoresAdicionados){
        for (int i = 0; i < jogadoresAdicionados; i++){
            if (i == (jogadoresAdicionados - 1)){
                continue;
            }
            else if (jogadores[i].habilidade < jogadores[i+1].habilidade){
                    Jogador temporario = jogadores[i+1];
                    jogadores[i+1] = jogadores[i];
                    jogadores[i] = temporario;
            }
            else{
                continue;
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

    public void opcao3(Jogador[] jogadores, int JogadoresPorTime){
        int TotalDeTimes = jogadores.length / JogadoresPorTime;

        Jogador[][] Times = new Jogador[TotalDeTimes][JogadoresPorTime];


    }
}
