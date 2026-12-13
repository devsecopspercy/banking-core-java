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
    // Devuelve boolean (verdadero/falso): false significa que no existe o no es válida
    public boolean existeCuenta(long numeroCuenta) {
     if (numeroCuenta <= 0) {
        return false;
    }
    return buscarCuenta(numeroCuenta) != null;
 }

    // Buscar una cuenta por su número
    // Devuelve CuentaBancaria (objeto): null significa que no existe esa cuenta
    public CuentaBancaria buscarCuenta(long numeroCuenta){

        if(numeroCuenta <=0) {
            return null;
        }
            
        for (CuentaBancaria cuenta : cuentas){
            if (cuenta != null  &&  cuenta.getNumeroCuenta() == numeroCuenta){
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