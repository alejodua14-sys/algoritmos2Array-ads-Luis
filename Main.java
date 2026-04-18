// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
public class Main {
   public Main() {
   }

   public static void main(String[] var0) {
      GestorCalificaciones var1 = new GestorCalificaciones(10);
      double[] var2 = new double[]{(double)3.5F, 4.2, 2.8, (double)5.0F, (double)3.0F, 4.8, (double)2.5F, 3.7, (double)4.0F, 3.3};

      for(double var6 : var2) {
         var1.agregar(var6);
      }

      System.out.println("Calificaciones:");
      var1.mostrar();
      System.out.println("Promedio: " + var1.promedio());
      System.out.println("Mayor: " + var1.mayor());
      System.out.println("Menor: " + var1.menor());
      System.out.println("Aprobados (>= 3.0): " + var1.contarAprobados((double)3.0F));
      var1.ordenarBurbuja();
      System.out.println("Ordenadas:");
      var1.mostrar();
      System.out.println("Índice de 4.2: " + var1.buscarNota(4.2));
      double[] var11 = new double[]{(double)3.5F, (double)4.0F, (double)2.5F};
      double[] var12 = new double[]{(double)4.0F, (double)5.0F, (double)3.5F};
      double[] var13 = GestorCalificaciones.unirSinDuplicados(var11, var12);
      System.out.println("Unión sin duplicados:");

      for(double var9 : var13) {
         System.out.print(var9 + " ");
      }

   }
}
