class Pilha {
   private static int TAM_MAX = 1000;
   private Object[] valores;
   private int topo;

   public Pilha() {
        this.valores = new Object[TAM_MAX];
        this.topo = -1;
   }

   public boolean empty() {
        return this.topo == -1;
   }

   public void push(Object x) {
        if (this.topo == TAM_MAX - 1) {
            System.out.println("pilha cheia, não é possível inserir");
        } else {
            this.topo++;
            this.valores[this.topo] = x;
        }
   }

   public Object top() {
        if (this.empty()) {
            System.out.println("Erro: pilha vazia!");
            return -1;
        } else {
            return this.valores[this.topo];
        }
   }

   public void push(Object[] valores) {
        for (Object i : valores) {
            this.push(i);
        }
   }

   public void push(Pilha outra) {
        for(int i = 0; i <= outra.topo; i++){
            this.push(outra.valores[i]);
        }
   }

   public Object pop() {
        if(this.empty()){
            System.out.println("Pilha vazia!");
            return -1;
        }
        else {
            Object retorno = this.valores[this.topo];
            this.topo--;
            return retorno;
        }
   }

   public void pop(int x) {
       int tamanho = this.topo + 1;
        if(x > tamanho){
            while (!empty()) {
                this.pop();
            }
        }
        else {
            for(int i=0; i < x; i++){
                this.pop();
            }
        }
   }

}
