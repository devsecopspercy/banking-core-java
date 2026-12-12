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
        }
        
        if (existeCuenta(cuenta.getNumeroCuenta())) {
            throw new IllegalArgumentException("La cuenta ya existe");
        }
        cuentas.add(cuenta);

 }

 // Comprobar si una cuenta existe por su número
 public boolean existeCuenta(String numeroCuenta) {
    if (numeroCuenta == null || numeroCuenta.isBlank()) {
        return false;
    }
    return buscarCuenta(numeroCuenta.trim()) != null;
 }

    // Buscar una cuenta por su número
    public CuentaBancaria buscarCuenta(String numeroCuenta){

        if(numeroCuenta == null || numeroCuenta.isBlank()) {
            return null;
        }
            
        String objetivo = numeroCuenta.trim();
        for (CuentaBancaria cuenta : cuentas){
            if (cuenta != null  && objetivo.equals(cuenta.getNumeroCuenta())) {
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