import  java.math.BigDecimal;

public class  CuentaBancaria {
    
    private String numeroCuenta;
    private String titular;
    private BigDecimal saldo;

    public CuentaBancaria(String numeroCuenta, String titular,BigDecimal saldoInicial) {

        if(saldoInicial == null || saldoInicial.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser nulo o negativo");
        }
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldoInicial;

}

public String getNumeroCuenta() {
    return numeroCuenta;
}

public String getTitular() {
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
    System.out.println("Depósito realizado");

}

public void retirar(BigDecimal monto){
    if (monto == null || monto.compareTo(BigDecimal.ZERO) <= 0) {
        System.out.println("Error: el monto a retirar debe ser mayor que cero.");
    }

    if (saldo.compareTo(monto) < 0) {
        System.out.println("Error: saldo insuficiente para realizar el retiro.");
        return;
    }
    saldo = saldo.subtract(monto);
    System.out.println("Retiro realizado.");
}
}

    
