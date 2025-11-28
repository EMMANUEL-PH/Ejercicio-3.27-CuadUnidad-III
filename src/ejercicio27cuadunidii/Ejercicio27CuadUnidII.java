package ejercicio27cuadunidii;

/**
 * Ejercicio 3.27 
 * Main de pruebas
 * @author Emmanuel Ponce Humildad
 */
public class Ejercicio27CuadUnidII 
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        // Crear un objeto Cliente
        Cliente cliente1 = new Cliente("Juan Perez", "Masculino", "Calle Falsa 123", "555-1234", "CL001", true);

        // Crear un objeto Empleado
        Empleado empleado1 = new Empleado("Ana Lopez", "Femenino", "Avenida Siempre Viva 42", "555-9876", "EMP05", 35000.00);

        // Llamar al método general (imprimirDatos) en cada objeto
        // El polimorfismo asegura que se llame a la versión correcta
        cliente1.imprimirDatos();
        empleado1.imprimirDatos();
    }
    
}
