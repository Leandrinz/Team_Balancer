package Dominio;

public class Times {
    public Jogador[][] equipes;

    public double calculoOverrallTime(Jogador[] jogadoresTime, int jogadoresNoTime){
        double totalOverrall = 0;
        for (int i = 0; i < jogadoresNoTime; i++){
            totalOverrall += jogadoresTime[i].habilidade;
        }
        return totalOverrall;
    }
}

