class Principal {
   Principal() {
   }

   public static void main(String[] var0) {
      Pilha var1 = new Pilha();
      var1.push(10);
      var1.push(20);
      var1.push(30);
      System.out.println("Topo atual: " + var1.top());

      Object[] v1 = {40, 50};
      var1.push(v1);
      var1.pop(4);
      System.out.println("Topo atual: " + var1.top());

      Pilha var2 = new Pilha();
      Object[] v2 = {"A", "B", "C"};
      var2.push(v2);
      System.out.println("Topo atual da pilha 2: " + var2.top());

      var1.push(var2);

      System.out.println("Topo atual da pilha 1: " + var1.top());
      var1.pop();
      System.out.println("Topo atual da pilha 1: " + var1.top());
      var2.push("Novo valor");
      System.out.println("Topo atual da pilha 2: " + var2.top());

   }
}
