public class Vetor {

    private String[] elementos;
    private int tamanho;

    public Vetor(int capacidade) {
        elementos = new String[capacidade];
        tamanho = 0;
    }

    public void adiciona(String elemento) {
        elementos[tamanho] = elemento;
        tamanho++;
    }

    public int tamanho() {
        return tamanho;
    }

    public boolean contem(String elemento) {

        for (int i = 0; i < tamanho; i++) {
            if (elementos[i].equals(elemento)) {
                return true;
            }
        }

        return false;
    }

    public String toString() {

        String resultado = "[";

        for (int i = 0; i < tamanho; i++) {

            resultado += elementos[i];

            if (i < tamanho - 1) {
                resultado += ", ";
            }

        }

        resultado += "]";
        return resultado;
    }


    public void remove(int posicao) {

        if (posicao < 0 || posicao >= tamanho) {
            throw new IllegalArgumentException("Posição inválida");
        }

        for (int i = posicao; i < tamanho - 1; i++) {
            elementos[i] = elementos[i + 1];
        }

        tamanho--;

        elementos[tamanho] = null;
    }


    public boolean remove(String elemento) {

        for (int i = 0; i < tamanho; i++) {

            if (elementos[i].equals(elemento)) {

                remove(i);
                return true;

            }

        }

        return false;
    }


    public int indiceUltimo(String elemento) {

        for (int i = tamanho - 1; i >= 0; i--) {

            if (elementos[i].equals(elemento)) {
                return i;
            }

        }

        return -1;
    }


    public void removerTodos(String elemento) {

        while (remove(elemento)) {
        }

    }


    public boolean adicionarSeNaoExiste(String elemento) {

        if (contem(elemento)) {
            return false;
        }

        adiciona(elemento);
        return true;
    }


    public boolean inserirDepois(String referencia, String novoElemento) {

        for (int i = 0; i < tamanho; i++) {

            if (elementos[i].equals(referencia)) {

                for (int j = tamanho; j > i + 1; j--) {
                    elementos[j] = elementos[j - 1];
                }

                elementos[i + 1] = novoElemento;
                tamanho++;

                return true;
            }

        }

        return false;
    }
}