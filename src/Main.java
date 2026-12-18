import java.util.Scanner;
import java.math.BigDecimal;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        GestorCuentas gestorCuentas = new GestorCuentas();
        ArchivoService archivoService = new ArchivoService();

        int opcion  = 0;

        do {
            System.out.println("\n=======SISTEMA BANCARIO======");
            System.out.println("1. Crear cuenta");
            System.out.println("2. Consultar saldo");
            System.out.println("3. Depositar dinero");
            System.out.println("4. Retirar dinero");
            System.out.println("5. Listar cuentas");
            System.out.println("6. Buscar cuentas por ID de titular");
            System.out.println("7. Consultar archivo cuentas.txt");
            System.out.println("8. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine().trim());
                switch (opcion) {
                    case 1:
                        
                        long numeroCuenta = leerLongObligatorio(scanner, "Número de cuenta: ", "número de cuenta");

                        // Comprobación de existencia de la cuenta antes de crearla
                        if (gestorCuentas.existeCuenta(numeroCuenta)) {
                            System.out.println("Ya existe una cuenta con ese número");
                            break;
                        }

                        String nombreTitular = leerTextoObligatorio(scanner, "Nombre del titular: ", "nombre del titular");
                        String id = leerTextoObligatorio(scanner, "Identificación del titular: ", "identificación del titular");
                        String correo = leerTextoObligatorio(scanner, "Correo del titular: ", "correo del titular");
                        BigDecimal saldoInicial = leerBigDecimalObligatorio(scanner, "Saldo inicial: ", "saldo inicial");
                        
                        Cliente titular = new Cliente(id, nombreTitular, correo);
                        CuentaBancaria nuevaCuenta = new CuentaBancaria(numeroCuenta, titular, saldoInicial);
                        
                        gestorCuentas.agregarCuenta(nuevaCuenta);
                        archivoService.guardar(gestorCuentas.listarCuentas());

                        System.out.println("Cuenta creada exitosamente.");
                        break;

                    case 2:
                        numeroCuenta = leerLongObligatorio(scanner, "Número de cuenta: ", "número de cuenta");

                        if (!gestorCuentas.existeCuenta(numeroCuenta)) {
                            System.out.println("Cuenta no encontrada.");
                            break;
                        }

                        CuentaBancaria cuentaConsulta = gestorCuentas.buscarCuenta(numeroCuenta);
                        System.out.println("Saldo : " + cuentaConsulta.consultarSaldo());
                        break;

                    case 3:
                        numeroCuenta = leerLongObligatorio(scanner, "Número de cuenta: ", "número de cuenta");

                        if (!gestorCuentas.existeCuenta(numeroCuenta)) {
                            System.out.println("Cuenta no encontrada.");
                            break;
                        }

                        CuentaBancaria cuentaDeposito = gestorCuentas.buscarCuenta(numeroCuenta);
                        BigDecimal valorDeposito = leerBigDecimalObligatorio(scanner, "Valor a depositar: ", "valor a depositar");
                        cuentaDeposito.depositar(valorDeposito); 
                        archivoService.guardar(gestorCuentas.listarCuentas());  
                        System.out.println("Depósito realizado y guardado.");
                        break;

                    case 4:
                        numeroCuenta = leerLongObligatorio(scanner, "Número de cuenta: ", "número de cuenta");

                        if (!gestorCuentas.existeCuenta(numeroCuenta)) {
                            System.out.println("Cuenta no encontrada.");
                            break;
                        }

                        CuentaBancaria cuentaRetiro = gestorCuentas.buscarCuenta(numeroCuenta);
                        BigDecimal valorRetiro = leerBigDecimalObligatorio(scanner, "Valor a retirar: ", "valor a retirar");
                        cuentaRetiro.retirar(valorRetiro);
                        archivoService.guardar(gestorCuentas.listarCuentas());
                        System.out.println("Retiro realizado exitosamente.");
                        break;

                    case 5:
                        List<CuentaBancaria> cuentas = gestorCuentas.listarCuentas();

                        if (cuentas.isEmpty()) {
                            System.out.println("No hay cuentas registradas.");
                        } else {
                            for (CuentaBancaria cuenta : cuentas) {
                                System.out.println("Cuenta: " + cuenta.getNumeroCuenta()
                                        + " | ID Titular: " + cuenta.getTitular().getId()
                                        + " | Nombre Titular: " + cuenta.getTitular().getNombre()
                                        + " | Correo Titular: " + cuenta.getTitular().getCorreo()
                                        + " | Saldo: " + cuenta.consultarSaldo());
                            }
                        }
                        break;
                    
                    case 6: 
                        String idBuscado = leerTextoObligatorio(scanner, "Identificación del titular: ", "identificación del titular");
                        List<CuentaBancaria> cuentasCliente = gestorCuentas.buscarCuentasPorIdCliente(idBuscado);

                        if (cuentasCliente.isEmpty()) {
                            System.out.println("No se encontraron cuentas para el ID proporcionado: " + idBuscado);
                        } else {
                            System.out.println("Cuentas encontradas (" + cuentasCliente.size() + "):");
                            for (CuentaBancaria cuenta : cuentasCliente) {
                                System.out.println("Cuenta: " + cuenta.getNumeroCuenta()
                                        + " | Nombre Titular: " + cuenta.getTitular().getNombre()
                                        + " | Correo Titular: " + cuenta.getTitular().getCorreo()
                                        + " | Saldo: " + cuenta.consultarSaldo());
                            }
                        }
                    break;
                        

                    case 7:

                        archivoService.leerCuentas();
                        break;
                        

                    case 8:
                        archivoService.guardar(gestorCuentas.listarCuentas());
                       System.out.println("Datos guardados. Gracias por utilizar el sistema");
                        break;

                    default:
                        System.out.println("Opción no válida");

                }

            } catch (NumberFormatException e) {
                System.out.println("Error: ingrese un número válido.");
            } catch (IllegalArgumentException e){
                System.out.println("Error: " + e.getMessage());
            }
        } while (opcion != 7);

        scanner.close();

    }
    
    private static String leerTextoObligatorio (Scanner scanner, String mensaje, String nombreCampo) {
        System.out.println(mensaje);
        String valor = scanner.nextLine().trim();
        if (valor.isEmpty()) {
            throw new IllegalArgumentException("El campo " + nombreCampo + " no puede estar vacío.");
        }
        return valor;
    }

    private static long leerLongObligatorio (Scanner scanner, String mensaje, String nombreCampo) {
        System.out.println(mensaje);
        String entrada = scanner.nextLine().trim();
        if (entrada.isEmpty()) {
            throw new IllegalArgumentException("El campo " + nombreCampo + " no puede estar vacío.");
        }
        long valor = Long.parseLong(entrada);
        if (valor <= 0){
            throw new IllegalArgumentException("El campo " + nombreCampo + " debe ser mayor que cero.");
        }
        return valor;
    }

    private static BigDecimal  leerBigDecimalObligatorio (Scanner scanner, String mensaje, String nombreCampo) {
        System.out.println(mensaje);
        String entrada = scanner.nextLine().trim();
        if (entrada.isEmpty()){
            throw new IllegalArgumentException("El campo " + nombreCampo + " no puede estar vacío.");
        }
        return new BigDecimal(entrada);
    }
}