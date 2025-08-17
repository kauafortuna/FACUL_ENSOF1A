package questao6;

public class Conta {

	private int numero;
	private String titular;
	private double saldo;
	public Conta(int numero, String titular, double saldoInicial) {
		this.numero = numero;
		this.titular = titular;
		this.saldo = saldoInicial;
	}
	
	public void depositar(double valor) {
		saldo += valor;
	}
	
	
	public void sacar(double valor) {
		if(valor<= saldo) {
			saldo -= valor;
		}
	}
	public double getSaldo() {
		return saldo;
	}
}
