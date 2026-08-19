package Test;
import java.util.Scanner;
import Dominio.Funcoes;
import Dominio.Jogador;

public class Main {
    public static void main(String[] args) {
        Funcoes funcoes = new Funcoes();
        Scanner input = new Scanner(System.in);
        boolean adicaoDeJogadoresFeita = false;
        boolean sorteioFeito = false;

        funcoes.boas_vindas();
        int jogadoresAdicionados = 0;
        int numeroTotalJogadores = 0;

        // Recebe o numero total de jogadores (a partir de 3)
        while (true) {
            if (input.hasNextInt()){
                numeroTotalJogadores = input.nextInt();
                if (numeroTotalJogadores < 3){
                System.out.println("Erro!!! Digite um número válido a partir de 3 para que o sorteio seja possível!");
                System.out.print("Por favor, digite quantos Jogadores Deseja cadastrar: ");
                continue;
                }
                else{
                    break;
                }
            }
            else{
                System.out.println("Erro! digite um número INTEIRO!!!");
                input.next();
                System.out.print("Por favor, digite quantos Jogadores Deseja cadastrar: ");
            }
        }

        // Recebe Pessoas por time
        System.out.println("Quantas Pessoas terão em cada time: ");
        int JogadoresPorTime = 0;
        while (true) {
            if (input.hasNextInt()){
                JogadoresPorTime = input.nextInt();
                if (JogadoresPorTime >= numeroTotalJogadores){
                System.out.println("Número inválido!!! O número de Jogadores por time não pode ser MAIOR ou IGUAL ao número de jogadores a serem adicionados");
                System.out.println("Quantas Pessoas terão em cada time: ");
                }
                else{
                    break;
                }
            }
            else{
                System.out.println("Erro! digite um número INTEIRO!!!");
                input.next();
                System.out.println("Quantas Pessoas terão em cada time: ");
            }
        }

        // Criação do array do tipo Jogador com tamanho do numero total de Jogadores
        Jogador[] jogadores = new Jogador[numeroTotalJogadores];

        while (true) {
            System.out.println();
            funcoes.menu();
            int opcao = 0;
            while (true) {
                if (input.hasNextInt()){
                    opcao = input.nextInt();
                    break;
                }
                else{
                    System.out.println("Erro! digite um número INTEIRO!!!");
                    input.next();
                    funcoes.menu();
                }
            }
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
                        adicaoDeJogadoresFeita = true;
                        for (int i = 0; i < numeroTotalJogadores; i++){
                        funcoes.opcao1(jogadores, jogadoresAdicionados);
                        jogadoresAdicionados++;
                        System.out.println("Jogadores adicionados: "+jogadoresAdicionados+"/"+numeroTotalJogadores);
                        }
                        funcoes.ordenar(jogadores, jogadoresAdicionados);
                        break;
                    }
                case 2:
                    if (adicaoDeJogadoresFeita == false){
                        System.out.println("Erro! Você ainda não adicionou os jogadores!!!");
                    }
                    else{
                    funcoes.opcao2(jogadores, jogadoresAdicionados);
                    }
                    break;
                case 3:
                    if (sorteioFeito == false){
                        if (adicaoDeJogadoresFeita == false){
                        System.out.println("Erro! Você ainda não adicionou os jogadores!!!");
                        }
                        else{
                            funcoes.opcao3(jogadores, JogadoresPorTime, numeroTotalJogadores);
                            sorteioFeito = true;
                        }
                    }
                    else{
                        System.out.println("Sorteio já foi realizado");
                    }
                    break;
                case 4:
                    System.out.println(" ");
                    System.out.println("===============================");
                    System.out.println("Finalizando Programa...");
                    System.out.println("===============================");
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
