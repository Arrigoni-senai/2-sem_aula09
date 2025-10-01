package aula09_2semestre;

public class Principal {

	public static void main(String[] args) {
		Pessoa pessoa = new Pessoa("Arrigoni", "(15)99999-9999");
		System.out.println("Pessoa: ");
		System.out.println("Nome: " + pessoa.getNome());
		System.out.println("Telefone: " + pessoa.getTelefone());

		PessoaFisica pessoaFisica = new PessoaFisica("Arrigoni", "(15)98989-8989", "123.456.789-10", "12.345.678-9");
		System.out.println("Pessoa Física: ");
		System.out.println("Nome: " + pessoaFisica.getNome());
		System.out.println("Telefone: " + pessoaFisica.getTelefone());
		System.out.println("CPF: " + pessoaFisica.getCpf());
		System.out.println("RG: " + pessoaFisica.getRg());

		PessoaJuridica pessoaJuridica = new PessoaJuridica("Empresa Antedegemon", "(15)12345-6789", "12.345.678-9101-23");
		System.out.println("Pessoa Jurídica: ");
		System.out.println("Nome: " + pessoaJuridica.getNome());
		System.out.println("Telefone: " + pessoaJuridica.getTelefone());
		System.out.println("CNPJ: " + pessoaJuridica.getCnpj());
	}

}