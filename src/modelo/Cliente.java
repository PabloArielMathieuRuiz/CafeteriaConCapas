package modelo;

public class Cliente {
	
	
	private String nombreCliente;
	private String apellidosCliente;
	private String telefono;
	private String email;
	
	//Constructor Vacio
	public Cliente() {
		this.nombreCliente = "sin asignar";
		this.apellidosCliente = "sin asignar" ;
		this.telefono = "sin asignar";
		this.email = "sin asignar";
	}
	//Constructor parametrizado
	public Cliente(String nombreCliente, String apellidosCliente, String telefono, String email) {

        if (nombreCliente == null || nombreCliente.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente no puede ser nulo o vacío");
        }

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
			throw new IllegalArgumentException("El nombre del producto no puede ser nulo o vacio");
		}
		this.nombreCliente = nombreCliente;
	}

	public String getApellidosCliente() {
		return apellidosCliente;
	}

	public void setApellidosCliente(String apellidosCliente) {
		if(apellidosCliente == null || apellidosCliente.trim().isEmpty()) {
			throw new IllegalArgumentException("El nombre del producto no puede ser nulo o vacio");
		}
		this.apellidosCliente = apellidosCliente;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		if(telefono == null || telefono.trim().isEmpty()|| telefono.length() <= 9)  {
			throw new IllegalArgumentException("El nombre del producto no puede ser nulo o vacio");
		}
		this.telefono = telefono;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		if(email == null || email.trim().isEmpty()) {
			throw new IllegalArgumentException("El nombre del producto no puede ser nulo o vacio");
		}
		this.email = email;
	}
	
	


}
