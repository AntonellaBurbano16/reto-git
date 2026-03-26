public class CuentaBancaria {
    
    private String titular;
    private double saldo;

    public CuentaBancaria(String t, double s) {
        titular = t;
        saldo = s;
    }

    public void depositar(double cantidad) {
        saldo += cantidad;
    }

    public void retirar(double cantidad) {
        if (cantidad <= saldo) {
            saldo -= cantidad;
        } else {
            System.out.println("Saldo insuficiente");
        }
    }

    public double getSaldo() {
        return saldo;
    }
}