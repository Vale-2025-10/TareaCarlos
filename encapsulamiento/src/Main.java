public static void main(String[] args) {
    CuentaBancaria cuenta = new CuentaBancaria(12345678, "Valeria Arcila", 1000.0);
    cuenta.mostrarDatos();
    System.out.println("\nDepositando 300.50...");
    cuenta.depositar(300.50);
    cuenta.mostrarDatos();
    System.out.println("\nIntentando retirar 2000.00...");
    cuenta.retirar(2000.00);
    cuenta.mostrarDatos();
    System.out.println("\nRetirando 500.25...");
    cuenta.retirar(500.25);
    cuenta.mostrarDatos();
    }



