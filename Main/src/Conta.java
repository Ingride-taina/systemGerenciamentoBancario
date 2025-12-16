public class Conta {
    private int numero;
    private int agencia;
    private double saldo;


    public Conta (int numero, int agencia, double saldo){
        this.agencia=agencia;
        this.numero= numero;
        this.saldo= saldo;
    }

    public void Depositar(double valorDeposito) { //so permite deppositar valores positivos
        if (valorDeposito < 0) {
            System.out.println(" apenas valores positivos são aceitos");
        } else {
            this.saldo += valorDeposito;
        }
    }

    public void Sacar (double valorSaque) { //so permite sacar valores positivos, menores ou iguais ao saldo
        if (valorSaque >0 && valorSaque <= getSaldo()) {
            this.saldo-=valorSaque;
        }else {
            System.out.println("Saldo insuficiente");
        }

    }
    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getAgencia() {
        return agencia;
    }

    public void setAgencia(int agencia) {
        this.agencia = agencia;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
}
