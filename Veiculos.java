package aula09_2semestre;

public class Veiculos {

	public static void main(String[] args) {
		Automovel carro = new Automovel("Mitsubishi", "Lancer GT", 2014, "Branco", 4, "1.6");
		Moto moto = new Moto("Honda", "Biz", 2018, "Vermelha", 125);

		System.out.println("Dados do Automóvel");
		carro.exibirInfo();

		System.out.println("Dados da Moto");
		moto.exibirInfo();
	}
}
