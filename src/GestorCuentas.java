import java.util.ArrayList;
import java.util.List;

public class GestorCuentas {

    // Lista para almacenar las cuentas bancarias
    private List<CuentaBancaria> cuentas;
    
    
    //Constructor
    public GestorCuentas() {
        this.cuentas = new ArrayList<>();
    }

    // Agregar una  cuenta
    public void agregarCuenta(CuentaBancaria cuenta) {
        if (cuenta == null) {
            throw new IllegalArgumentException("La cuenta no puede ser nula");
        } else if (buscarCuenta(cuenta.getNumeroCuenta()) != null) {
            throw new IllegalArgumentException("La cuenta ya existe");
        } else {
            cuentas.add(cuenta);
        }

 }

    // Buscar una cuenta por su número
    public CuentaBancaria buscarCuenta(String numeroCuenta){

        if(numeroCuenta == null) {
            return null;
        }
        for (CuentaBancaria cuenta : cuentas){
            if (cuenta.getNumeroCuenta().equals(numeroCuenta)) {
                return cuenta;
            } 
        }
        return null;
    }
    
    // Listar todas las cuentas
    public List<CuentaBancaria> listarCuentas() {
        return new ArrayList<>(cuentas);
    }

}