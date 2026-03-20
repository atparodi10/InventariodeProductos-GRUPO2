package Program;

import javax.swing.*;

public class Productos {
    public static void main(String[] args) {
        String inventario = "";
        String nombre_producto;
        int i= 0;
       do{
           nombre_producto = JOptionPane.showInputDialog(null, "Ingresa el nombre del producto: ", "INVENTARIO DE PRODUCTOS", JOptionPane.INFORMATION_MESSAGE);

           if(nombre_producto.trim().isEmpty())
           {
               JOptionPane.showMessageDialog(null,"ERROR. CAMPO VÁCIO INTENTE NUEVAMENTE.", "ERROR AL INGRESAR PRODUCTO", JOptionPane.ERROR_MESSAGE);
               continue;
           }
           if(!nombre_producto.equalsIgnoreCase("fin"))
           {
               i++;
               inventario += i + ". " + nombre_producto + "\n";
           }

       }while(!nombre_producto.equalsIgnoreCase("fin"));

       inventario += "\n\n" + "TOTAL DE PRODUCTOS EN EL INVENTARIO: " + i;

       JOptionPane.showMessageDialog(null, inventario, "PRODUCTOS EN EL INVENTARIO", JOptionPane.INFORMATION_MESSAGE);

    }
}
