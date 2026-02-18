package modelo;

/**
 * Clase que representa un cliente de la cafetería.
 * 
 * Contiene los datos personales necesarios para realizar un pedido:
 * nombre, apellidos, teléfono y email.
 */

public class Cliente {
	
	// Atributos privados (encapsulación)
	private String nombreCliente;
	private String apellidosCliente;
	private String telefono;
	private String email;
	
	/**
	 * Constructor vacío.
	 * 
	 * Permite crear un objeto Cliente sin inicializar atributos.
	 * Puede ser útil si se usan setters posteriormente.
	 */
	public Cliente() {
	}
	/**
	 * Constructor parametrizado.
	 * 
	 * Permite crear un cliente con todos sus datos.
	 * 
	 * @param nombreCliente nombre del cliente
	 * @param apellidosCliente apellidos del cliente
	 * @param telefono teléfono del cliente
	 * @param email correo electrónico del cliente
	 */
	public Cliente(String nombreCliente, String apellidosCliente, String telefono, String email) {

        this.nombreCliente = nombreCliente;
        this.apellidosCliente = apellidosCliente;
        this.telefono = telefono;
        this.email = email;
        
    }

	public String getNombreCliente() {
		
		return nombreCliente;
	}

	public void setNombreCliente(String nombreCliente) {
		
		if(nombreCliente == null || nombreCliente.trim().isEmpty()) {
			throw new IllegalArgumentException("El nombre del cliente no puede ser nulo o vacio");
		}
		this.nombreCliente = nombreCliente;
	}

	public String getApellidosCliente() {
		return apellidosCliente;
	}

	public void setApellidosCliente(String apellidosCliente) {
		if(apellidosCliente == null || apellidosCliente.trim().isEmpty()) {
			throw new IllegalArgumentException("El apellido del cliente no puede ser nulo o vacio");
		}
		this.apellidosCliente = apellidosCliente;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		if(telefono == null || telefono.trim().isEmpty()|| telefono.length() <= 9)  {
			throw new IllegalArgumentException("El telefono no puede ser menor de 9 caracteres o vacio");
		}
		this.telefono = telefono;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		if(email == null || email.trim().isEmpty()) {
			throw new IllegalArgumentException("El email no puede ser nulo o vacio");
		}
		this.email = email;
	}
	
	@Override
	public String toString(){
		return nombreCliente + " " + apellidosCliente;
		
	}
	


}
