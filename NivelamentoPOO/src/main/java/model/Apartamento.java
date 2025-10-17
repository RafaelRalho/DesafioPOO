package model;

public class Apartamento extends Imovel{
    protected String complemento;

    public Apartamento(boolean alugado, String endereco, String numero, String complemento,boolean mobiliado, Integer metragem, Proprietario proprietario) {
        super(alugado, numero, endereco, mobiliado, metragem, proprietario);
        this.complemento = complemento;
    }


    @Override
    public Integer calcular(Integer valorPorMetro, Integer condominio) {
        double valorFinal = metragem * valorPorMetro + condominio;

        if (mobiliado) {
            valorFinal *= 1.2;
        }

        return (int) Math.round(valorFinal);
    }


}
