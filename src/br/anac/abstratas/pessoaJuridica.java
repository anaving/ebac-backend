package br.anac.abstratas;

public class pessoaJuridica extends Pessoa {

    private String razaoSoc;
    private String cnpj;

    public String getRazaoSoc() {
        return razaoSoc;
    }

    public void setRazaoSoc(String razaoSoc) {
        this.razaoSoc = razaoSoc;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }
}
