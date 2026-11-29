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
                        System.out.println("Número de cuenta: ");
                        String numeroCuenta = scanner.nextLine();

                        System.out.println("Nombre del titular: ");
                        String nombreTitular = scanner.nextLine();

                        System.out.println("Saldo inicial: ");
                        BigDecimal saldoInicial = new BigDecimal(scanner.nextLine());

                        CuentaBancaria nuevaCuenta = new CuentaBancaria(numeroCuenta, nombreTitular, saldoInicial);
                        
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
                            System.out.println("Cuenta no encontrada. ");
                        }
                        break;

                    case 3:
                        System.out.print("Número de cuenta: ");
                        numeroCuenta = scanner.nextLine();

                        CuentaBancaria cuentaDeposito = gestorCuentas.buscarCuenta(numeroCuenta);

                        if (cuentaDeposito != null) {
                            System.out.print("Valor a depositar: ");
                            BigDecimal valorDeposito = new BigDecimal(scanner.nextLine());

                            cuentaDeposito.depositar(valorDeposito);

                            System.out.println("Depósito realizado");
                        } else {
                            System.out.println("Cuenta no encontrada.");
                        }
                        break;

                    case 4:
                        System.out.print("Número de cuenta: ");
                        numeroCuenta = scanner.nextLine();

                        CuentaBancaria cuentaRetiro = gestorCuentas.buscarCuenta(numeroCuenta);

                        if (cuentaRetiro != null) {
                            System.out.print("Valor a retirar: ");
                            BigDecimal valorRetiro = new BigDecimal(scanner.nextLine());
                            cuentaRetiro.retirar(valorRetiro);
                            System.out.println("Retiro realizado.");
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
                                        + " | Titular: "  + cuenta.getTitular()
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
}