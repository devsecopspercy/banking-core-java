import  java.math.BigDecimal;

public class  CuentaBancaria {
    
    private long numeroCuenta;
    private Cliente titular;
    private BigDecimal saldo;

    public CuentaBancaria(long numeroCuenta, Cliente titular,BigDecimal saldoInicial) {

        if (numeroCuenta <= 0) {
            throw new IllegalArgumentException("El número de cuenta debe ser mayor que cero");
        }

        if(saldoInicial == null || saldoInicial.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser nulo o negativo");
        }
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldoInicial;

}

public long getNumeroCuenta() {
    return numeroCuenta;
}

public Cliente getTitular() {
    return titular;
}

public BigDecimal consultarSaldo(){

    return saldo;
}

public void depositar(BigDecimal monto){

    if (monto == null || monto.compareTo(BigDecimal.ZERO) <= 0){
        System.out.println("El monto a depositar debe ser mayor que cero.");
        return;
    }
    saldo = saldo.add(monto);
    

}

public void retirar(BigDecimal monto){
    if (monto == null || monto.compareTo(BigDecimal.ZERO) <= 0) {
        System.out.println("Error: el monto a retirar debe ser mayor que cero.");
        return;
    }

    if (saldo.compareTo(monto) < 0) {
        System.out.println("Error: saldo insuficiente para realizar el retiro.");
        return;
    }
    saldo = saldo.subtract(monto);
    
}


}

    
