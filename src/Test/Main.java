package Test;
import java.util.Scanner;
import java.util.random.*;

import Dominio.Funcoes;
import Dominio.Jogador;

public class Main {
    public static void main(String[] args) {
        Funcoes funcoes = new Funcoes();
        Scanner input = new Scanner(System.in);

        // Introdução
        funcoes.boas_vindas();
        int numeroTotalJogadores = input.nextInt();

        System.out.println("Quantas Pessoas terão em cada time: ");
        int JogadoresPorTime = input.nextInt();

        Jogador[] jogadores = new Jogador[numeroTotalJogadores];

        int jogadoresAdicionados = 0;
        // Chamar Menu com Opções
        while (true) {
            System.out.println();
            funcoes.menu();
            int opcao = input.nextInt();
            switch (opcao) {
                case 1:
                    if (jogadoresAdicionados == numeroTotalJogadores){
                        System.out.println(" ");
                        System.out.println("Número máximo de Jogadores atingidos!!!");
                        System.out.println("Jogadores adicionados: "+jogadoresAdicionados+"/"+numeroTotalJogadores);
                        System.out.println(" ");
                        break;
                    }
                    else{
                        for (int i = 0; i < numeroTotalJogadores; i++){
                        funcoes.opcao1(jogadores, jogadoresAdicionados);
                        jogadoresAdicionados++;
                        System.out.println("Jogadores adicionados: "+jogadoresAdicionados+"/"+numeroTotalJogadores);
                        }
                        funcoes.ordenar(jogadores, jogadoresAdicionados);
                        break;
                    }
                case 2:
                    funcoes.opcao2(jogadores, jogadoresAdicionados);
                    break;
                case 3:
                    funcoes.opcao3(jogadores, JogadoresPorTime, numeroTotalJogadores);
                    break;
                case 4:
                    break;
                default:
                    System.out.println("Opção Inválida");
                    break;
            }
            if (opcao == 4){
                input.close();
                break;
            }
        }
    }
}
