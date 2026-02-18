package vista;

import java.util.Scanner;
import java.util.List;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;



import java.util.Map;
import java.util.Random;

import validacion.ValidacionInt;
import modelo.Pedido;


/**
 * Clase VistaConsola.
 * 
 * Se encarga de toda la interacción con el usuario a través de la consola.
 * Forma parte de la capa Vista dentro del patrón MVC.
 */
public class VistaConsola {
    private Mensaje mensaje; 

    private Scanner sc;
    private ValidacionInt validacion;

   
    /**
     * Constructor.
     * Inicializa los objetos necesarios para la interacción por consola.
     */

    public VistaConsola() {
        sc = new Scanner(System.in);
        validacion = new ValidacionInt();
        mensaje = new Mensaje();
    }

    // --- MENÚ PRINCIPAL ---
    public int mostrarMenuPrincipal() {
        mensaje.println("\n== MENÚ ==");
        mensaje.println("1. Añadir pedido");
        mensaje.println("2. Mostrar pedidos pendientes");
        mensaje.println("3. Mostrar menú");
        mensaje.println("4. Atender pedido");
        mensaje.println("5. Eliminar pedido");
        mensaje.println("6. Ver pedidos atendidos");
        mensaje.println("0. Salir");
        mensaje.print("Introduzca su elección: ");

        int opcion = validacion.readInt(sc);
        sc.nextLine(); // limpiar buffer
        return opcion;
    }
    
    /**
     * Solicita el nombre del cliente.
     */
    public String pedirNombreCliente() {
    	
        mensaje.print("Nombre del cliente: ");
        String nombre = sc.nextLine().trim();
        return nombre;
        
    }
    
    /**
     * Solicita los apellidos del cliente.
     */
    public String pedirApellidosCliente() {
		// TODO Auto-generated method stub
		mensaje.print("Apellidos del cliente: ");
        String apellidos = sc.nextLine().trim();
        return apellidos;
        
	}
    
    /**
     * Solicita el teléfono del cliente.
     */
    public String pedirTelefono() {
    	
    	mensaje.print("Telefono del cliente: ");
        String telefono = sc.nextLine().trim();
        return telefono;
	}
    /**
     * Solicita el email del cliente.
     */
    public String pedirEmail() {
    	
        mensaje.print("Email del cliente: ");
        String email = sc.nextLine().trim();
        return email;
        
    }
   

    /**
     * Permite al usuario introducir productos hasta que escriba "fin".
     * 
     * @param productos lista donde se guardan los productos seleccionados
     * @param menu mapa con el nombre del producto y su precio
     */
    public void pedirProductos(ArrayList<String> productos, Map<String, Double> menu) {

        String producto = "";

        do {
        	//pide productos hasta que pones "fin" da igual el como lo pongas
            mensaje.print("¿Qué desea pedir? (fin para terminar): ");

            producto = sc.nextLine().toLowerCase().trim();

            if (!producto.equals("fin")) {
            	//coje el producto y lo añade
                if (menu.containsKey(producto)) {
                    productos.add(producto);
                } else {
                    mensaje.println("Producto no disponible.");
                    //mostramos el menu en caso de que no se sepa cual es
                    mostrarHashMap(menu);
                }
            }

        } while (!producto.equals("fin"));
    }


    // --- MOSTRAR PEDIDOS ---
    public void mostrarPedidos(List<Pedido> pedidos) {
        if (pedidos.isEmpty()) {
        	//si no hay pedidos atendidos no muestra nada
            mensaje.println("No hay pedidos.");
            return;
        }
        //muestra todos los pedidos no atendidos
        for (Pedido pedido : pedidos) {
            System.out.println(pedido);
        }
    }

    
    //recibe los menus como parametro
    public void mostrarHashMap(Map<String, Double> menuHashMap) {
    	
        mensaje.println("\nMenú (HashMap - sin ordenar):");
        for (Map.Entry<String, Double> entry : menuHashMap.entrySet()) {
            mensaje.println(entry.getKey() + " - " + entry.getValue() + "€");
        }
    }
    
    //recibe los menus como parametro
    public void mostrarTreeMap(Map<String, Double> menuTreeMap) {
        mensaje.println("\nMenú (TreeMap - ordenado alfabéticamente):");
        for (Map.Entry<String, Double> entry : menuTreeMap.entrySet()) {
            mensaje.println(entry.getKey() + " - " + entry.getValue() + "€");
        }
    }
    //--- LE DA UN CODIGO A LA OPERACION Y LE AÑADE LA HORA EN LA QUE SE ATENDIO ---
    public void registrarOperacion(String codigo) {
 		
 		// Fecha y hora actual
 		LocalDateTime ahora = LocalDateTime.now();
 		
        // Formato de fecha
 		DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

 		// Mostramos código y fecha
 		mensaje.println("Código de operación: " + codigo);
 		mensaje.println("Fecha y hora: " + ahora.format(formato));	
 	}

 	// --- GENERA UN CODIGO IDENTIFICATIVO Y UNICO ---
 	public String generarCodigoOperacion() {
 		
 		Random random = new Random();
 		String letras = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
 		String codigo = "";

 		// Genera 3 letras
 		for (int i = 0; i < 3; i++) {
 			int indiceLetra = random.nextInt(letras.length());
 			codigo += letras.charAt(indiceLetra);
 		}

 		// Genera 4 números
 		for (int i = 0; i < 4; i++) {
 			int numero = random.nextInt(10);
 			codigo += numero;
 		}

 		return codigo;
 	}

    // --- CERRAR RECURSOS ---
    public void cerrarRecursos() {
    	//cerramos el scanner una vez que se vaya a apagar la aplicacion
        mensaje.println("Gracias por usar el servicio");
        sc.close();
    }

	

	

	
}
