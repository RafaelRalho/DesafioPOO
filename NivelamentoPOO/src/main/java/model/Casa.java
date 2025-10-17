package model;

public class Casa extends Imovel{
    public Casa(boolean alugado, String endereco, String numero, boolean mobiliado, Integer metragem, Proprietario proprietario) {
        super(alugado, numero, endereco, mobiliado, metragem, proprietario);
    }


}
