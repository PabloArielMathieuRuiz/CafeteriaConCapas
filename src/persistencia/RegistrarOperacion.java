package persistencia;

import java.io.BufferedWriter;

import java.io.FileWriter;


import modelo.Pedido;
import vista.Mensaje;
import java.util.Map;


//Para poner los pedidos en un .txt
import java.io.IOException;

public class RegistrarOperacion {
	
    private Mensaje mensaje; 
    
    
    public RegistrarOperacion() {
    

    	mensaje = new Mensaje();
    }
    /**
     * Guarda un pedido atendido en un archivo de texto con formato estructurado.
     * 
     * El formato generado es:
     * PEDIDO|numPedido
     * CLIENTE|numPedido|Nombre Apellidos|Email|Telefono
     * PRODUCTO|NombreProducto|Precio
     * 
     * @param pedido Pedido que se desea guardar
     * @param menu   Mapa que contiene los productos disponibles con su precio
     */
    
    public void guardarPedidoEnTxt(Pedido pedido, Map<String, Double> menu) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("pedidosConCapas.txt", true))) {

            // Línea PEDIDO
            bw.write("PEDIDO|" + pedido.getNumPedido());
            bw.newLine();

            // Línea CLIENTE
            bw.write("CLIENTE|" 
                    + pedido.getNumPedido() + "|"
                    + pedido.getCliente().getNombreCliente() + " "
                    + pedido.getCliente().getApellidosCliente() + "|"
                    + pedido.getCliente().getEmail() + "|"
                    + pedido.getCliente().getTelefono());
            bw.newLine();

            // Líneas PRODUCTO
            for (String producto : pedido.getProductos()) {
            	 // Se obtiene el precio del producto desde el menú
                Double precio = menu.get(producto);

                bw.write("PRODUCTO|" + producto + "|" + precio);
                bw.newLine();
            }
         // Si ocurre un error al escribir el archivo
        } catch (IOException e) {
            mensaje.println("Error al guardar el pedido en el archivo");
        }
    }


}
