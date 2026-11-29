import  java.math.BigDecimal;

public class  CuentaBancaria {
    
    private String numeroCuenta;
    private String titular;
    private BigDecimal saldo;

    public CuentaBancaria(String numeroCuenta, String titular,BigDecimal saldoInicial) {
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

}

public void retirar(BigDecimal monto){
    saldo = saldo.subtract(monto);
}
}

    
