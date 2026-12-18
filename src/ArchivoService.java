import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ArchivoService {

    private static final String RUTA_ARCHIVO = "cuentas.txt";

    // Guarda la lista de cuentas en cuentas.txt (una cuenta por  línea)
    public void guardar(List<CuentaBancaria> cuentas) {
        if (cuentas == null) {
            throw new IllegalArgumentException("La lista de cuentas no puede ser nula");
        }

        File archivo = new File(RUTA_ARCHIVO);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(RUTA_ARCHIVO))) {
            for (CuentaBancaria cuenta : cuentas){
                if(cuenta != null && cuenta.getTitular() != null) {
                    String linea = cuenta.getNumeroCuenta() + ";" 
                    + cuenta.getTitular().getId() + ";"
                    + cuenta.getTitular().getNombre() + ";"
                    + cuenta.consultarSaldo();
                    writer.write(linea);
                    writer.newLine();

                }

            }
           System.out.println("Guardado en: " + archivo.getAbsolutePath()); 
        } catch (IOException e) {
            System.out.println("Error al guardar en " + archivo.getAbsolutePath() + ": " + e.getMessage());
        }
    }

    // Lee cuentas.txt usando BufferedReader + FileReader y muestra el contenido en consola
    public void leerCuentas() {

        File archivo = new File(RUTA_ARCHIVO);

        if(!archivo.exists()){
            System.out.println("El archivo " + RUTA_ARCHIVO + " aún no existe.");
            System.out.println("Ruta buscada: " + archivo.getAbsolutePath());
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            boolean hayCuentas = false;

            System.out.println("\n--- CONTENIDO DE " + RUTA_ARCHIVO + " ---");
            while ((linea = reader.readLine()) != null) {
                if (linea.isBlank()) {
                    continue; // Ignorar líneas en blanco
                }
                hayCuentas = true;
                String[] partes = linea.split(";");

                if (partes.length == 4) {
                    System.out.println("Cuenta: " + partes[0]
                    + ", ID Cliente: " + partes[1]
                    + ", Titular: " + partes[2]
                    + ", Saldo: " + partes[3]); 
                } else {
                    System.out.println("Línea sin formato esperado: " + linea);
                }

            }

            if (!hayCuentas) {
                System.out.println("El archivo está vacío.");

            }
        } catch (IOException e) {
            System.out.println("Error al leer " + RUTA_ARCHIVO + ": " + e.getMessage());
        }
    }
}