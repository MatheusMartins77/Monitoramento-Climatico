import java.util.ArrayList;
import java.util.List;

public class Sensor {

    //Criar os atributos que irá verificar se são validas.
    private String id;
    private List<Double> leituras;

    //Sempre que trabalharmos com classe que tem sinal de maior ou menor so manipula OBJ.
    //Gerar uma excessão com isso adicionei aqui no final da linha de baixo o throws.
    public void registrarLeituras(List<Double> leituras) throws LeituraInvalidaExcepetion{
        if (leituras.size() != 100) {
        throw new IllegalArgumentException("É obrigatório ter 100 leituras");
        //Verificar os valores e as leituras
        }
        for (int i = 0; i < leituras.size(); i++){
            double temp = leituras.get(i);
            //para poder pegar o valor, quando for testar o código.
            if (temp < -60 || temp > 60) {
                throw new LeituraInvalidaExcepetion(i, temp);
            }
        }
        this.leituras = leituras;
    }

    public String getId() {
        return id;
    }

    public List<Double> getLeituras() {
        return leituras;
    }

    //Construtor Alt.../ add o this para ler os dados.
    public Sensor(String id) {
        this.id = id;
        this.leituras = new ArrayList<>();


    }
}

