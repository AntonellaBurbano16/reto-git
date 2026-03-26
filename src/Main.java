public class Main {

    public static void main(String[] args) {
        
        CuentaBancaria ctaBan = new CuentaBancaria("Zoe", 100);

        ctaBan.depositar(50);
        ctaBan.retirar(30);
        System.out.println("Saldo actual de la cuenta " + ctaBan.getSaldo());

    }
    

}

