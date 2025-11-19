public class CuentaBancaria {


        private int numeroCuenta;
        private String titular;
        private double saldo;

        public CuentaBancaria(int numeroCuenta, String titular, double saldoInicial) {
            this.numeroCuenta = numeroCuenta;
            this.titular = titular;
            this.saldo = saldoInicial;
        }



        public int getNumeroCuenta() {
            return numeroCuenta;
        }

        public String getTitular() {
            return titular;
        }

        public double getSaldo() {
            return saldo;
        }

        // Setters
        public void setNumeroCuenta(int numeroCuenta) {
            this.numeroCuenta = numeroCuenta;
        }

        public void setTitular(String titular) {
            this.titular = titular;
        }

        public void setSaldo(double saldo) {
            this.saldo = saldo;
        }


        public boolean depositar(double monto) {
            if (monto <= 0) {
                System.out.println("El monto a depositar debe ser mayor que cero.");
                return false;
            }
            saldo += monto;
            return true;
        }


        public boolean retirar(double monto) {
            if (monto <= 0) {
                System.out.println("El monto a retirar debe ser mayor que cero.");
                return false;
            }
            if (monto > saldo) {
                System.out.println("Fondos insuficientes. Retiro cancelado.");
                return false;
            }
            saldo -= monto;
            return true;
        }


        public void mostrarDatos() {
            System.out.println("----- Datos de la Cuenta Bancaria -----");
            System.out.println("Número de cuenta: " + numeroCuenta);
            System.out.println("Titular: " + titular);
            System.out.printf("Saldo: %.2f\n", saldo);

        }
}
