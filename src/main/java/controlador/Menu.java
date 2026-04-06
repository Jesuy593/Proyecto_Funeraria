
package controlador;

import dao.ClienteDAO;
import modelo.Cliente;

import java.util.List;
import java.util.Scanner;

public class Menu {
    
    Scanner sc = new Scanner(System.in);
    ClienteDAO dao = new ClienteDAO();
    
    public void iniciar() {
        
        int opcion;
        
        do{
            System.out.println("========SISTEMA FUNERARIA ========");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Listar clientes");
            System.out.println("3. Actualizar cliente");
            System.out.println("4. Eliminar Cliente");
            System.out.println("5. Salir");
            System.out.println("Selecciona una opcion: ");
            
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer
            
            switch (opcion) {
                case 1:
                    registrarCliente();
                    break;
                    
                case 2:
                    listarClientes();
                    break;
                    
                case 3:
                    actualizarCliente();
                    break;
                    
                case 4:
                    eliminarCliente();
                    break;
                    
                case 5:
                    System.out.println("Saliendo....");
                    break;
                    
                default:
                    System.out.println("Opcion invalida");
            }
        } while (opcion != 5);
    }
    
    // =====================
    // REGISTRAR
    // =====================
    private void registrarCliente() {
        
        Cliente c = new Cliente();
        
        System.out.print("Nombre: ");
        c.setNombre(sc.nextLine());
        
        System.out.print("Documento: ");
        c.setDocumento(sc.nextLine());
        
        System.out.print("Telefono: ");
        c.setTelefono(sc.nextLine());
        
        System.out.print("Correo: ");
        c.setCorreo(sc.nextLine());
        
        System.out.print("Contraseña: ");
        c.setContrasena(sc.nextLine());
        
        dao.guardar(c);
        
        System.out.println("Cliente registrado");
      
    }
    
    // ==================
    // LISTAR
    // ==================
    private void listarClientes() {
        
        List<Cliente> lista = dao.listar();
        
        System.out.println("CLIENTES:");
        for (Cliente c : lista) {
            System.out.println(
                    c.getId() + " | " +
                    c.getNombre() + " | " +
                    c.getDocumento()
            );
        }
    }
    
    // ==========================
    // ACTUALIZAR
    // ==========================
    private void actualizarCliente() {
        
        System.out.print("Ingrese ID del cliente: ");
        int id = sc.nextInt();
        sc.nextLine();
        
        List<Cliente> lista = dao.listar(); 
        
        for (Cliente c : lista) {
            if (c.getId() == id) {
                System.out.print("Nuevo nombre: ");
                c.setNombre(sc.nextLine());
                
                dao.actualizar(c);
                
                System.out.println("Cliente actualizado");
                return;
            }
        }
        
        System.out.println("Cliente no encontrado");
    }
    
    // ========================
    // ELIMINAR
    // ========================
    private void eliminarCliente() {
        
        System.out.print("Ingrese ID a eliminar: ");
        int id = sc.nextInt();
        
        dao.eliminar(id);
        
        System.out.println("Cliente eliminado");
    }
}
