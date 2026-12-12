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

    // Consultar cuenta de un cliente por su identificación
    public List<CuentaBancaria> buscarCuentasPorIdCliente(String idCliente) {
        List<CuentaBancaria> cuentasCliente = new ArrayList<>();

        if (idCliente == null || idCliente.isBlank()) {
            return cuentasCliente; // Retorna lista vacía si el ID es nulo o vacío
        }

        String idObjetivo = idCliente.trim();
        for (CuentaBancaria cuenta : cuentas) {
            if (cuenta != null && cuenta.getTitular() != null) {
                String idTitular = cuenta.getTitular().getId();
                if (idTitular != null && idObjetivo.equalsIgnoreCase(idTitular.trim())){
                    cuentasCliente.add(cuenta);
                }
            }
        }
        return cuentasCliente;
    }
    
    // Listar todas las cuentas
    public List<CuentaBancaria> listarCuentas() {
        return new ArrayList<>(cuentas);
    }

}