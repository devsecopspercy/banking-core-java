import java.util.Scanner;
import java.math.BigDecimal;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        GestorCuentas gestorCuentas = new GestorCuentas();

        int opcion  = 0;

        do {
            System.out.println("\n=======SISTEMA BANCARIO======");
            System.out.println("1. Crear cuenta");
            System.out.println("2. Consultar saldo");
            System.out.println("3. Depositar dinero");
            System.out.println("4. Retirar dinero");
            System.out.println("5. Listar cuentas");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
                switch (opcion) {
                    case 1:
                        
                        String numeroCuenta = leerTextoObligatorio(scanner, "Número de cuenta: ", "número de cuenta");
                        String nombreTitular = leerTextoObligatorio(scanner, "Nombre del titular: ", "nombre del titular");
                        String id = leerTextoObligatorio(scanner, "Identificación del titular: ", "identificación del titular");
                        String correo = leerTextoObligatorio(scanner, "Correo del titular: ", "correo del titular");
                        BigDecimal saldoInicial = leerBigDecimalObligatorio(scanner, "Saldo inicial: ", "saldo inicial");
                        
                        Cliente titular = new Cliente(id, nombreTitular, correo);
                        CuentaBancaria nuevaCuenta = new CuentaBancaria(numeroCuenta, titular, saldoInicial);
                        
                        gestorCuentas.agregarCuenta(nuevaCuenta);

                        System.out.println("Cuenta creada exitosamente.");
                        break;

                    case 2:
                        System.out.println("Número de cuenta: ");
                        numeroCuenta = scanner.nextLine();

                        CuentaBancaria cuentaConsulta = gestorCuentas.buscarCuenta(numeroCuenta);

                        if (cuentaConsulta != null){
                            System.out.println("Saldo : " + cuentaConsulta.consultarSaldo());
                        } else {
                            System.out.println("Cuenta no encontrada.");
                        }
                        break;

                    case 3:
                        System.out.print("Número de cuenta: ");
                        numeroCuenta = scanner.nextLine();

                        CuentaBancaria cuentaDeposito = gestorCuentas.buscarCuenta(numeroCuenta);

                        if (cuentaDeposito != null) {
                            BigDecimal valorDeposito = leerBigDecimalObligatorio(scanner, "Valor a depositar: ", "valor a depositar");
                            
                            cuentaDeposito.depositar(valorDeposito);   
                        } else {
                            System.out.println("Cuenta no encontrada.");
                        }
                        break;

                    case 4:
                        System.out.print("Número de cuenta: ");
                        numeroCuenta = scanner.nextLine();

                        CuentaBancaria cuentaRetiro = gestorCuentas.buscarCuenta(numeroCuenta);

                        if (cuentaRetiro != null) {
                            BigDecimal valorRetiro = leerBigDecimalObligatorio(scanner, "Valor a retirar: ", "valor a retirar");
                            cuentaRetiro.retirar(valorRetiro);
                            
                        } else {
                            System.out.println("Cuenta no encontrada.");
                        }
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
                        System.out.println("Gracias por utilizar el sistema.");
                        break;

                    default:
                        System.out.println("Opción no válida");

                }

            } catch (NumberFormatException e) {
                System.out.println("Error: ingrese un número válido.");
            } catch (IllegalArgumentException e){
                System.out.println("Error: " + e.getMessage());
            }
        } while (opcion != 6);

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

    private static BigDecimal  leerBigDecimalObligatorio (Scanner scanner, String mensaje, String nombreCampo) {
        System.out.println(mensaje);
        String entrada = scanner.nextLine().trim();
        if (entrada.isEmpty()){
            throw new IllegalArgumentException("El campo " + nombreCampo + " no puede estar vacío.");
        }
        return new BigDecimal(entrada);
    }
}