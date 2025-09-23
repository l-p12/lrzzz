public class Fila <T> {
    //atributos
    private static final int TAM_DEFAULT = 100;
    private int inicio, fim, qtde;
    private T e[];

    //construtores
    public Fila(int tamanho){
        inicio = 0;
        fim = 0;
        qtde = 0;
        e = (T[]) new Object[tamanho];

        public Fila(){
            this(TAM_DEFAULT);
        }
    }
    public boolean isEmpty(){
        return qtde == 0;
    }

    public boolean isFull(){
        return qtde ==  e.length;
    }

    //add um no fim e usa mod pra confirmar
    public void enqueue(T elem){
        if(!IsFull()){
            e[fim++] = elem;
            fim = fim % e.length;
            qtde++;
        }else{
            System.out.println("Overflow - estouro de fila.");
        }
    }

    public T dequeue(){
        
        if(!isEmpty()){
            T aux;
            aux = e[inicio];
            inicio = ++inicio % e.length;
            qtde--;
            return aux;

        }else{
            System.out.println("Underflow - esvaziamento de fila.");
            return null;
        }
    }

    public int totalElementos() {
        return qtde;
    }
}