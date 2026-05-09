package br.edu.ifal;

public class Conta {
    private String nomeUsuario;
    private double saldo;
    private Integer pin;

    public Conta(String nomeUsuario, double saldo, Integer pin) {
        this.nomeUsuario = nomeUsuario;
        this.saldo = saldo;
        this.pin = pin;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public Integer getPin() {
        return pin;
    }

    public void setPin(Integer pin) {
        this.pin = pin;
    }



    public boolean validarSenha(Integer senhaInformada) {
        return this.pin.equals(senhaInformada);
    }

    public boolean sacar(double valor) {
        if(valor <= this.saldo) {
            this.saldo -= valor;
            return true;
        }
        return  false;
    }


}
