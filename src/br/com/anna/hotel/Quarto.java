package br.com.anna.hotel;

public class Quarto {
    private int numero;
    private String tipo;
    private float preco;
    private boolean status;
    private String descricao;

    public Quarto() {

    }


    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public float getPreco() {
        return preco;
    }

    public void setPreco(float preco) {
        this.preco = preco;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;

    }
    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return "Quarto número: " + numero + ", tipo: " + tipo + ", preço: " + preco + ", descrição: " + descricao;
    }

}
