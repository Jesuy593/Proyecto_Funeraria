
package modelo;

import javax.persistence.*;

@Entity
@Table(name = "clientes")
public class Cliente {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    private String nombre;
    private String documento;
    private String telefono;
    private String correo;
    private String contrasena;
    
    // Constructor vacio
    public Cliente(){} 
    
    // Getters y Setters
    public int getId() { return id;}   
    public void setId(int id) {this.id = id;}
    
    public String getNombre() { return nombre;}
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public String getDocumento() { return documento; }
    public void setDocumento(String documento) {this.documento = documento;}
    
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    
    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }
    
}

