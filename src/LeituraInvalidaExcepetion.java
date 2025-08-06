public class LeituraInvalidaExcepetion extends Exception {
    public LeituraInvalidaExcepetion(int posicao, double temperatura) {
        super("Leitura inválida na posição " + posicao + ":" + temperatura + "ºC");

    }

}
