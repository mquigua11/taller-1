import java.util.Scanner;

public class main {
  public static void main (String[] args)   {
     Scanner sc = new Scanner (System.in);
      String[] ventas = new String[100];
      int totalventas = 0;
      int opcion = 0;

      while (opcion != 7){
           System.out.println("/n---Menú---");
           System.out.println("1. Crear nueva venta");
           System.out.println("2. Listar ventas");
           System.out.println("3. Buscar por ID");
           System.out.println("4. Modificar");
           System.out.println("5. Eliminar");
           System.out.println("6. Calcular totales");
           System.out.println("7. Salir");
           opcion = sc.nextInt();
           
           if (opcion == 1);{
             System.out.println("id: ");
              String id = sc.nextLine();
             System.out.println("Producto: ");
             String producto = sc.nextLine();
              System.out.println("Cantidad: ");
              String cantidad = sc.nextLine();
             System.out.println("Precio Unitario: ");
              String precio = sc.nextLine();
             
              ventas[total ventas] [0]= id;
              ventas[total ventas] [1]= Producto;
              ventas[total ventas] [2]= Cantidad;
              ventas[total ventas] [3]= precio;
              
              totalventas++;
              System.out.println("Venta agregada. ");
               
            
            
             



 

            } else if (opcion == 2) {
                             System.out.println("\n--- Ventas registradas ---");
                              for (int i = 0; i < totalVentas; i++) {
                             if (ventas[i][0] != null) {
                          System.out.println("ID: " + ventas[i][0] +
               " | Producto: " + ventas[i][1] +
                    " | Cantidad: " + ventas[i][2] +
                      " | Precio: " + ventas[i][3]);
}
}

} else if (opcion == 3) {
System.out.print("Buscar ID: ");
String buscarId = sc.nextLine();
boolean encontrado = false;
for (int i = 0; i < totalVentas; i++) {
if (ventas[i][0] != null && ventas[i][0].equals(buscarId)) {
System.out.println("ID: " + ventas[i][0] +
" | Producto: " + ventas[i][1] +
" | Cantidad: " + ventas[i][2] +
" | Precio: " + ventas[i][3]);
encontrado = true;
}
}
if (!encontrado) {
System.out.println("Venta no encontrada.");
}

} else if (opcion == 4) {
System.out.print("Modificar ID: ");
String modId = sc.nextLine();
boolean modificado = false;
for (int i = 0; i < totalVentas; i++) {
if (ventas[i][0] != null && ventas[i][0].equals(modId)) {
System.out.print("Nuevo producto: ");
ventas[i][1] = sc.nextLine();
System.out.print("Nueva cantidad: ");
ventas[i][2] = sc.nextLine();
System.out.print("Nuevo precio: ");
ventas[i][3] = sc.nextLine();
System.out.println("Venta modificada.");
modificado = true;
}
}
if (!modificado) {
System.out.println("No se encontró la venta.");
}

} else if (opcion == 5) {
double total = 0;
for (int i = 0; i < totalVentas; i++) {
if (ventas[i][0] != null) {
int cantidad = Integer.parseInt(ventas[i][2]);
double precio = Double.parseDouble(ventas[i][3]);
total += cantidad * precio;
}
}
System.out.println("Ingreso total: $" + total);

} else if (opcion == 6) {
System.out.println("Saliendo...");
} else {
System.out.println("Opción no válida.");




            






        }











    }










}
