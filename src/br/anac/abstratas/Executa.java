package br.anac.abstratas;

public class Executa {

    public static void main (String args[]){
        System.out.println("======== PESSOA FISICA =========");
        pessoaFisica pessoa = new pessoaFisica();
        pessoa.setSobrenome("Ruiz");
        pessoa.setCpf("52464664644");
        pessoa.setDataNascimento("14/08/1998");
        System.out.println("Pessoa Física: " + pessoa.getSobrenome() + " CPF: " + pessoa.getCpf() + " Data de nascimento: " + pessoa.getDataNascimento());

        System.out.println("====== PESSOA JURIDICA ======");
        pessoaJuridica pessoajuri = new pessoaJuridica();
        pessoajuri.setRazaoSoc("Transoma LTDA");
        pessoajuri.setCnpj("52464664644-1000");
        System.out.println("Pessoa Juridica: " + pessoajuri.getRazaoSoc() + " Cnpj: " + pessoajuri.getCnpj());
    }
}
