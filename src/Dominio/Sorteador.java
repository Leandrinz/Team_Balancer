package Dominio;

public class Sorteador {
    public Times sorteio (Jogador[] jogadores, int totalTimes, int numeroTotalJogadores){
        Times times = new Times();
        int jogadorAtual = 0;

        // =========================================
        // INICIALIZAÇÃO DA MATRIZ
        //==========================================
        times.equipes = new Jogador[totalTimes][];
        int jogadoresBase = numeroTotalJogadores  / totalTimes;
        int resto = numeroTotalJogadores % totalTimes;
        for (int i = 0; i < totalTimes; i++){
            if (i < resto){
                times.equipes[i] = new Jogador[jogadoresBase+1];
            }
            else{
                times.equipes[i] = new Jogador[jogadoresBase];
            }
        }

        // =========================================
        // Distribuição dos times
        //==========================================

        for (int posicao = 0; jogadorAtual < numeroTotalJogadores; posicao++){ // 0 a 2
            for (int timeX = 0; timeX < totalTimes; timeX++){
                if (jogadorAtual >= numeroTotalJogadores){
                    break;
                }
                int timeDestino;
                if (posicao % 2 == 0){
                    timeDestino = timeX;
                }
                else{
                    timeDestino = totalTimes - 1 - timeX;
                }
                if (posicao < times.equipes[timeDestino].length){
                    times.equipes[timeDestino][posicao] = jogadores[jogadorAtual];
                    jogadorAtual++;
                }
            }
        }
        return times;
    }
}
