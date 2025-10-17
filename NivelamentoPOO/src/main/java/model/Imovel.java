package model;

public abstract class Imovel {
    protected String endereco;
    protected String numero;
    protected boolean alugado;
    protected Proprietario proprietario;
    protected Integer metragem;
    protected boolean mobiliado;

    public String getEndereco() {
        return endereco;
    }

    public String getNumero() {
        return numero;
    }

    public boolean isAlugado() {
        return alugado;
    }

    public void setAlugado(boolean alugado) {
        this.alugado = alugado;
    }


    public Imovel(boolean alugado, String numero, String endereco, boolean mobiliado, Integer metragem, Proprietario proprietario) {
        this.alugado = alugado;
        this.numero = numero;
        this.endereco = endereco;
        this.mobiliado = mobiliado;
        this.metragem = metragem;
        this.proprietario = proprietario;
    }

    public boolean estaAlugado(){
        return alugado;
    }

    public String contatoProprietario() {
       return   "Nome: " + proprietario.getNome() +
                "\nTelefone: " + proprietario.getTelefone() +
                "\nCPF: " + proprietario.getCPF();

    }

    public Integer calcular(Integer valorPorMetro, Integer condominio) {
        double valorFinal = metragem * valorPorMetro;

        if (mobiliado) {
            valorFinal *= 1.2;
        }

        return (int) Math.round(valorFinal);
    }




}
