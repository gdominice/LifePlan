package LifePlan;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Estrutura {

	static Scanner sc = new Scanner(System.in);

	static String reset = "\u001B[0m";
	static String mensagem = "\u001B[38;5;150m";
	static String setaSimbolo = "\u001B[38;5;172m";
	static String resposta = "\u001B[38;5;229m";
	static String correcao = "\u001B[38;5;203m";
	static String destaque = "\u001B[38;5;222m";
	static String atencao = "\u001B[38;5;228m";
	static String sucesso = "\u001B[38;5;40m";

	static String Nome;
	static double Saldo;
	static double Renda;

	public static void main(String[] args) throws IOException {

		nomeUsuario();
		boasVindas();
		Saldo();
		rendaMensal();
		Menu();
	}

	static void printCentralizado(String cor, String texto, int larguraTela) {

		if (texto.length() >= larguraTela) {
			System.out.println(cor + texto + reset);
			return;
		}

		int espacos = (larguraTela - texto.length()) / 2;

		for (int i = 0; i < espacos; i++) {
			System.out.print(" ");
		}

		System.out.println(cor + texto + reset);
	}

	static void nomeUsuario() throws IOException {

		File arquivoNome = new File("Nome.txt");

		if (!arquivoNome.exists() || arquivoNome.length() == 0) {

			String entradaNome;

			do {
				printCentralizado(mensagem, "Antes de começarmos, me diga, como posso te chamar?", 62);
				System.out.print(setaSimbolo + "     ➙ " + resposta);
				entradaNome = sc.nextLine();
				System.out.println();

			} while (entradaNome.isEmpty());

			FileWriter textoNome = new FileWriter(arquivoNome);
			textoNome.write(String.valueOf(entradaNome));
			textoNome.close();
		}
		Scanner leitorNome = new Scanner(arquivoNome);
		Nome = leitorNome.nextLine();
		leitorNome.close();
	}

	static void boasVindas() {

		printCentralizado(mensagem, "Olá, " + Nome + ".", 59);
		printCentralizado(mensagem, "Tudo bem?", 60);
		System.out.println();

		printCentralizado(mensagem, "⊹˚₊ Seja bem-vinda ao LifePlan. ₊˚⊹", 60);
		System.out.println();

		printCentralizado(setaSimbolo, "𓍢ִ🍃", 59);
		printCentralizado(destaque, "Programa criado especialmente para você", 60);
		printCentralizado(destaque, "que deseja trazer conforto financeiro para a sua vida.", 60);
		printCentralizado(setaSimbolo, "𓍢ִ🍃", 59);
		System.out.println();

		printCentralizado(mensagem, "Podemos começar?", 59);
		System.out.println();
	}

	static void Saldo() throws IOException {

		File arquivoSaldo = new File("Saldo.txt");

		if (!arquivoSaldo.exists() || arquivoSaldo.length() == 0) {
			printCentralizado(mensagem, "Para iniciarmos, determine o saldo", 60);
			printCentralizado(mensagem, "com o qual deseja iniciar as operações: ", 60);

			String saldoInicial;

			do {
				System.out.print(setaSimbolo + "           ➙ " + resposta);
				saldoInicial = sc.nextLine();
				saldoInicial = saldoInicial.replace(",", ".");
				System.out.println();

				if (!saldoInicial.matches("\\d+(\\.\\d+)?")) {
					printCentralizado(correcao, "Digite apenas o valor do saldo inicial.", 60);
				}

			} while (!saldoInicial.matches("\\d+(\\.\\d+)?"));

			printCentralizado(sucesso, "Saldo registrado com sucesso.", 60);
			System.out.println();

			FileWriter textoSaldo = new FileWriter(arquivoSaldo);
			textoSaldo.write(String.valueOf(saldoInicial));
			textoSaldo.close();
		}

		Scanner leitorSaldo = new Scanner(arquivoSaldo);
		String textoSaldo = leitorSaldo.nextLine().trim().replace(",", ".");
		leitorSaldo.close();

		if (!textoSaldo.matches("\\d+(\\.\\d+)?")) {
			Saldo = 0;
		} else {
			Saldo = Double.parseDouble(textoSaldo);
		}
	}

	static void salvarSaldo() throws IOException {
		FileWriter writer = new FileWriter("Saldo.txt");
		writer.write(String.valueOf(Saldo));
		writer.close();
	}

	static void rendaMensal() throws IOException {

		File arquivoRenda = new File("Renda.txt");

		if (!arquivoRenda.exists() || arquivoRenda.length() == 0) {

			String decisao;

			do {
				printCentralizado(mensagem, "Deseja estabelecer uma renda mensal?", 60);
				System.out.print(setaSimbolo + "             ➙ " + resposta);
				decisao = sc.nextLine();
				System.out.println();

				if (decisao.equalsIgnoreCase("sim")) {

					String entradaRenda;

					do {
						printCentralizado(mensagem, "Determine o valor de sua renda mensal:", 61);
						System.out.print(setaSimbolo + "            ➙ " + resposta);
						entradaRenda = sc.nextLine();
						entradaRenda = entradaRenda.replace(",", ".");
						System.out.println();

						if (!entradaRenda.matches("\\d+(\\.\\d+)?")) {
							printCentralizado(correcao, "Digite apenas o valor da renda.", 60);
							System.out.println();
						}

						else if (Double.parseDouble(entradaRenda) == 0) {
							printCentralizado(correcao, "Digite um valor válido.", 60);
							System.out.println();
						}

					} while (!entradaRenda.matches("\\d+(\\.\\d+)?") || Double.parseDouble(entradaRenda) == 0);

					FileWriter textoRenda = new FileWriter(arquivoRenda);
					textoRenda.write(String.valueOf(entradaRenda));
					textoRenda.close();

					printCentralizado(sucesso, "Renda registrada com sucesso.", 60);
					System.out.println();
					break;
				}

				else if (decisao.equalsIgnoreCase("nao") || decisao.equalsIgnoreCase("não")) {

					Renda = 0;

					FileWriter textoRenda = new FileWriter(arquivoRenda);
					textoRenda.write("0");
					textoRenda.close();

					printCentralizado(destaque, "Prosseguindo sem uma renda estabelecida.", 61);
					System.out.println();
					break;
				}

				else {
					printCentralizado(correcao, "Digite sim ou não.", 60);
					System.out.println();
				}

			} while (true);
		}
		Scanner leitorArquivo = new Scanner(arquivoRenda);
		String textoRenda = leitorArquivo.nextLine();
		Renda = Double.parseDouble(textoRenda);
		leitorArquivo.close();
	}

	static void salvarRenda() throws IOException {
		FileWriter writer = new FileWriter("Renda.txt");
		writer.write(String.valueOf(Renda));
		writer.close();
	}

	static void Menu() throws IOException {

		printCentralizado(setaSimbolo, "⊱🪷⊰", 58);
		printCentralizado(destaque, "Menu", 58);
		printCentralizado(setaSimbolo, "⊱🪷⊰", 58);
		System.out.println();

		printCentralizado(destaque, "𝟏 - Consultar saldo.", 58);
		printCentralizado(destaque, "𝟐 - Plano de compra.", 58);
		printCentralizado(destaque, "𝟑 - Registrar entrada.", 60);
		printCentralizado(destaque, "𝟒 - Registrar saída.", 58);
		printCentralizado(destaque, "𝟓 - Avançar mês (receber renda mensal).", 76);
		printCentralizado(destaque, "𝟔 - Alterar renda.", 55);
		printCentralizado(destaque, "7 - Restaurar dados.", 56);
		printCentralizado(destaque, "8 - Finalizar sessão.", 58);
		System.out.println();

		String operacao;

		do {
			printCentralizado(mensagem, "Qual operação deseja realizar?", 60);
			System.out.print(setaSimbolo + "                ➙ " + resposta);
			operacao = sc.nextLine();
			System.out.println();

			if (!operacao.equals("1") && !operacao.equals("2") && !operacao.equals("3") && !operacao.equals("4")
					&& !operacao.equals("5") && !operacao.equals("6") && !operacao.equals("7")
					&& !operacao.equals("8")) {
				printCentralizado(correcao, "Digite opções de 1 a 8.", 61);
				System.out.println();
			}

		} while (!operacao.equals("1") && !operacao.equals("2") && !operacao.equals("3") && !operacao.equals("4")
				&& !operacao.equals("5") && !operacao.equals("6") && !operacao.equals("7") && !operacao.equals("8"));

		switch (operacao) {
		case "1":
			Consultarsaldo();
			return;
		case "2":
			planoCompra();
			return;
		case "3":
			Entradas();
			return;
		case "4":
			Saída();
			return;
		case "5":
			avancarMes();
			return;
		case "6":
			alterarRenda();
			return;
		case "7":
			restaurarDados();
			return;
		case "8":
			printCentralizado(mensagem, "Encerrando...", 61);
			printCentralizado(mensagem, "Até a próxima!", 60);
			return;
		}
	}

	static void Consultarsaldo() throws IOException {

		LocalDate dataAtual = LocalDate.now();
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		String dataFormatada = dataAtual.format(formato);

		printCentralizado(setaSimbolo, "ʚ──────────────────────────────ɞ", 61);
		printCentralizado(mensagem, "CONSULTA DE SALDO", 61);
		printCentralizado(setaSimbolo, "ʚ──────────────────────────────ɞ", 61);

		printCentralizado(mensagem, "Data: " + dataFormatada, 47);
		System.out.println();

		printCentralizado(mensagem, "Saldo disponível.... R$ " + Saldo, 58);
		System.out.println();

		printCentralizado(mensagem, "Renda base........ R$ " + Renda, 56);
		printCentralizado(setaSimbolo, "ʚ──────────────────────────────ɞ", 61);
		System.out.println();

		retornoMenu();
	}

	static void planoCompra() throws IOException {

		printCentralizado(setaSimbolo, "ʚ─────────────────────────────────ɞ", 61);
		printCentralizado(mensagem, "PLANO DE COMPRA", 61);
		printCentralizado(setaSimbolo, "ʚ─────────────────────────────────ɞ", 61);

		String planoValor;

		do {
			printCentralizado(mensagem, "Insira o valor total da compra:", 61);
			System.out.print(setaSimbolo + "                ➙ " + resposta);
			planoValor = sc.nextLine();
			planoValor = planoValor.replace(",", ".");
			System.out.println();

			if (!planoValor.matches("\\d+(\\.\\d+)?")) {
				printCentralizado(correcao, "Digite apenas o valor.", 63);
				System.out.println();
			}

			else if (Double.parseDouble(planoValor) == 0) {
				printCentralizado(correcao, "Digite um valor válido.", 64);
				System.out.println();
			}

		} while (!planoValor.matches("\\d+(\\.\\d+)?") || Double.parseDouble(planoValor) == 0);

		double valor = Double.parseDouble(planoValor);

		String entradaParcela;

		do {
			printCentralizado(mensagem, "Em quantos meses deseja parcelar?", 62);
			System.out.print(setaSimbolo + "               ➙ " + resposta);
			entradaParcela = sc.nextLine();
			System.out.println();

			if (!entradaParcela.matches("\\d+")) {
				printCentralizado(correcao, "Digite os meses numericamente.", 62);
				System.out.println();
			}

			else if (Double.parseDouble(entradaParcela) == 0) {
				printCentralizado(correcao, "insira um mês válido", 60);
				System.out.println();
			}

		} while (!entradaParcela.matches("\\d+") || Double.parseDouble(entradaParcela) == 0);

		double parcela = Double.parseDouble(entradaParcela);
		double valorParcela = valor / parcela;
		double posPagamento = Saldo - valorParcela;

		if (posPagamento > 200) {
			printCentralizado(setaSimbolo, "ʚ────────────────────────────────────────ɞ", 63);
			printCentralizado(mensagem, "RESULTADO", 60);
			printCentralizado(setaSimbolo, "ʚ────────────────────────────────────────ɞ", 63);
			System.out.printf(mensagem + "           Valor da parcela.............. R$ %.2f%n", valorParcela);
			System.out.printf(mensagem + "           Saldo atual................... R$ %.2f%n", Saldo);
			System.out.printf(mensagem + "           Saldo após pagamento mensal... R$ %.2f%n", posPagamento);
			printCentralizado(setaSimbolo, "ʚ────────────────────────────────────────ɞ", 63);
			System.out.println();

			printCentralizado(sucesso, "✔ Este plano é viável!", 60);
			System.out.println();
		}

		else if (posPagamento <= 200) {
			printCentralizado(setaSimbolo, "ʚ────────────────────────────────────────ɞ", 63);
			printCentralizado(mensagem, "RESULTADO", 60);
			printCentralizado(setaSimbolo, "ʚ────────────────────────────────────────ɞ", 63);
			System.out.printf(mensagem + "           Valor da parcela.............. R$ %.2f%n", valorParcela);
			System.out.printf(mensagem + "           Saldo atual................... R$ %.2f%n", Saldo);
			System.out.printf(mensagem + "           Saldo após pagamento mensal... R$ %.2f%n", posPagamento);
			printCentralizado(setaSimbolo, "ʚ────────────────────────────────────────ɞ", 63);
			System.out.println();

			printCentralizado(atencao, "⚠ Atenção: este plano compromete todo", 61);
			printCentralizado(atencao, "ou grande parte do seu saldo.", 63);
			System.out.println();
		}

		retornoMenu();
	}

	static void Entradas() throws IOException {

		printCentralizado(setaSimbolo, "ʚ────────────────────────────────ɞ", 61);
		printCentralizado(mensagem, "ENTRADAS", 60);
		printCentralizado(setaSimbolo, "ʚ────────────────────────────────ɞ", 61);

		String quantidade;

		do {
			printCentralizado(mensagem, "Quantas entradas deseja inserir?", 61);
			System.out.print(setaSimbolo + "               ➙ " + resposta);
			quantidade = sc.nextLine();

			if (!quantidade.matches("\\d+")) {
				System.out.println();
				printCentralizado(correcao, "Digite em quantidades.", 62);
				System.out.println();
			}

			else if (Double.parseDouble(quantidade) == 0) {
				System.out.println();
				printCentralizado(correcao, "Digite uma quantidade válida.", 63);
				System.out.println();
			}

		} while (!quantidade.matches("\\d+") || Double.parseDouble(quantidade) == 0);
		System.out.println();

		String entradaValor = " ";

		for (int i = 1; i <= Integer.parseInt(quantidade); i++) {

			printCentralizado(setaSimbolo, "ʚ─────────────────────ɞ", 61);
			printCentralizado(mensagem, "Entrada " + i, 61);
			printCentralizado(setaSimbolo, "ʚ─────────────────────ɞ", 61);
			printCentralizado(mensagem, "Descrição da entrada:", 61);
			System.out.print(setaSimbolo + "                     ➙ " + resposta);
			String categoria = sc.nextLine();

			do {
				printCentralizado(mensagem, "Valor:", 47);
				System.out.print(setaSimbolo + "                     ➙ " + resposta);
				entradaValor = sc.nextLine();
				entradaValor = entradaValor.replace(",", ".");

				if (!entradaValor.matches("\\d+(\\.\\d+)?")) {
					System.out.println();
					printCentralizado(correcao, "Digite apenas o valor.", 63);
					System.out.println();
				}

				else if (Double.parseDouble(entradaValor) == 0) {
					System.out.println();
					printCentralizado(correcao, "Digite um valor válido.", 63);
					System.out.println();
				}

			} while (!entradaValor.matches("\\d+(\\.\\d+)?") || Double.parseDouble(entradaValor) == 0);

			printCentralizado(setaSimbolo, "ʚ─────────────────────ɞ", 61);
			System.out.println();

			printCentralizado(sucesso, "✔ Entrada registrada!", 60);
			System.out.println();

			Double valor = Double.parseDouble(entradaValor);

			Saldo += valor;
			salvarSaldo();
		}

		retornoMenu();
	}

	static void Saída() throws IOException {

		printCentralizado(setaSimbolo, "ʚ────────────────────────────────ɞ", 60);
		printCentralizado(mensagem, "SAÍDAS", 60);
		printCentralizado(setaSimbolo, "ʚ────────────────────────────────ɞ", 60);

		String quantidade;

		do {
			printCentralizado(mensagem, "Quantas saídas deseja registrar?", 61);
			System.out.print(setaSimbolo + "               ➙ " + resposta);
			quantidade = sc.nextLine();

			if (!quantidade.matches("\\d+")) {
				System.out.println();
				printCentralizado(correcao, "Digite em quantidades.", 64);
				System.out.println();
			}

			else if (Double.parseDouble(quantidade) == 0) {
				System.out.println();
				printCentralizado(correcao, "Digite uma quantidade válida.", 64);
				System.out.println();
			}

		} while (!quantidade.matches("\\d+") || Double.parseDouble(quantidade) == 0);
		System.out.println();

		String saidaValor = " ";

		for (int i = 1; i <= Integer.parseInt(quantidade); i++) {

			printCentralizado(setaSimbolo, "ʚ───────────────────ɞ", 61);
			printCentralizado(mensagem, "Saída " + i, 61);
			printCentralizado(setaSimbolo, "ʚ───────────────────ɞ", 61);
			printCentralizado(mensagem, "Descrição da saída:", 61);
			System.out.print(setaSimbolo + "                      ➙ " + resposta);
			String categoria = sc.nextLine();

			do {
				printCentralizado(mensagem, "Valor:", 49);
				System.out.print(setaSimbolo + "                      ➙ " + resposta);
				saidaValor = sc.nextLine();
				saidaValor = saidaValor.replace(",", ".");

				if (!saidaValor.matches("\\d+(\\.\\d+)?")) {
					System.out.println();
					printCentralizado(correcao, "Digite apenas o valor.", 64);
					System.out.println();
				}

				else if (Double.parseDouble(saidaValor) == 0) {
					System.out.println();
					printCentralizado(correcao, "Digite um valor válido.", 64);
					System.out.println();
				}

			} while (!saidaValor.matches("\\d+(\\.\\d+)?") || Double.parseDouble(saidaValor) == 0);

			printCentralizado(setaSimbolo, "ʚ────────────────ɞ", 61);
			System.out.println();

			printCentralizado(sucesso, "✔ Saída registrada!", 60);
			System.out.println();

			Double valor = Double.parseDouble(saidaValor);

			Saldo -= valor;
			salvarSaldo();
		}

		retornoMenu();
	}

	static void avancarMes() throws IOException {

		printCentralizado(setaSimbolo, "━━━━━━━━━━━━━━━━━━", 60);
		printCentralizado(mensagem, "Renda Atual: " + Renda, 60);
		printCentralizado(setaSimbolo, "━━━━━━━━━━━━━━━━━━", 60);
		System.out.println();

		String adicional;

		do {
			printCentralizado(mensagem, "Deseja inserir algum adicional?", 60);
			printCentralizado(mensagem, "— hora extra, 13°, bonificação.", 60);
			printCentralizado(mensagem, "Sim/Não?", 59);

			System.out.print(setaSimbolo + "                          ➙ " + resposta);
			adicional = sc.nextLine().toLowerCase();
			System.out.println();

			if (adicional.equals("sim")) {
				inserirAdicionais();
				break;

			} else if (adicional.equals("nao") || adicional.equals("não")) {
				printCentralizado(destaque, "Certo. Prosseguindo sem adicionais.", 60);
				System.out.println();
				semAdicionais();
				break;

			} else {
				printCentralizado(correcao, "Digite apenas 'Sim' ou 'Não'.", 60);
				System.out.println();
			}

		} while (true);

		retornoMenu();
	}

	static void inserirAdicionais() throws IOException {

		printCentralizado(setaSimbolo, "ʚ────────────────────────────────────ɞ", 61);
		printCentralizado(mensagem, "ADICIONAIS", 61);
		printCentralizado(setaSimbolo, "ʚ────────────────────────────────────ɞ", 61);

		String quantidade;

		do {
			printCentralizado(mensagem, "Quantos adicionais deseja inserir?", 60);
			System.out.print(setaSimbolo + "              ➙ " + resposta);
			quantidade = sc.nextLine();
			System.out.println();

			if (!quantidade.matches("\\d+")) {
				printCentralizado(correcao, "Digite em quantidades.", 60);
				System.out.println();
			}

			else if (Double.parseDouble(quantidade) == 0) {
				printCentralizado(correcao, "Digite uma quantidade válida.", 60);
				System.out.println();
			}

		} while (!quantidade.matches("\\d+") || Double.parseDouble(quantidade) == 0);

		double somaAdicionais = 0;

		for (int i = 1; i <= Integer.parseInt(quantidade); i++) {

			printCentralizado(mensagem, "Adicional " + i, 61);
			printCentralizado(setaSimbolo, "ʚ─────────────────────────ɞ", 61);

			printCentralizado(mensagem, "Descrição do adicional:", 61);
			System.out.print(setaSimbolo + "                    ➙ " + resposta);
			String categoria = sc.nextLine();

			String adicionalValor;

			do {
				printCentralizado(mensagem, "Valor:", 45);
				System.out.print(setaSimbolo + "                    ➙ " + resposta);
				adicionalValor = sc.nextLine();
				adicionalValor = adicionalValor.replace(",", ".");

				if (!adicionalValor.matches("\\d+(\\.\\d+)?")) {
					System.out.println();
					printCentralizado(correcao, "Digite apenas o valor.", 62);
					System.out.println();
				}

				else if (Double.parseDouble(adicionalValor) == 0) {
					System.out.println();
					printCentralizado(correcao, "Digite um valor válido.", 63);
					System.out.println();
				}

			} while (!adicionalValor.matches("\\d+(\\.\\d+)?") || Double.parseDouble(adicionalValor) == 0);

			printCentralizado(setaSimbolo, "ʚ─────────────────────────ɞ", 61);
			System.out.println();

			printCentralizado(sucesso, "✔ Adicional registrado!", 60);
			System.out.println();

			Double valor = Double.parseDouble(adicionalValor);
			somaAdicionais += valor;
		}

		Saldo += Renda + somaAdicionais;
		salvarSaldo();

		printCentralizado(setaSimbolo, "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━", 60);
		printCentralizado(mensagem, "Total de adicionais: " + somaAdicionais, 60);
		printCentralizado(mensagem, "Saldo atualizado: " + Saldo, 60);
		printCentralizado(setaSimbolo, "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━", 60);
		System.out.println();
	}

	static void semAdicionais() throws IOException {

		Saldo += Renda;
		salvarSaldo();

		printCentralizado(setaSimbolo, "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━", 60);
		printCentralizado(mensagem, "Saldo atualizado: " + Saldo, 60);
		printCentralizado(setaSimbolo, "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━", 60);
		System.out.println();
	}

	static void alterarRenda() throws IOException {
		printCentralizado(setaSimbolo, "ʚ────────────────────────────────────ɞ", 60);
		printCentralizado(mensagem, "ALTERAR RENDA MENSAL", 60);
		printCentralizado(setaSimbolo, "ʚ────────────────────────────────────ɞ", 60);
		printCentralizado(setaSimbolo, "━━━━━━━━━━━━━━━━━━", 60);
		printCentralizado(mensagem, "Renda Atual: " + Renda, 60);
		printCentralizado(setaSimbolo, "━━━━━━━━━━━━━━━━━━", 60);

		String novaRenda;

		do {
			printCentralizado(mensagem, "Digite o novo valor da renda mensal:", 60);
			System.out.print(setaSimbolo + "             ➙ " + resposta);
			novaRenda = sc.nextLine();
			novaRenda = novaRenda.replace(",", ".");
			System.out.println();

			if (!novaRenda.matches("\\d+(\\.\\d+)?")) {
				printCentralizado(correcao, "Digite apenas o valor.", 62);
				System.out.println();
			}

			else if (Double.parseDouble(novaRenda) == 0) {
				printCentralizado(correcao, "Digite um valor válido.", 60);
				System.out.println();
			}
		} while (!novaRenda.matches("\\d+(\\.\\d+)?") || Double.parseDouble(novaRenda) == 0);

		Renda = Double.parseDouble(novaRenda);

		salvarRenda();

		printCentralizado(destaque, "✔ Renda alterada com sucesso.", 60);
		System.out.println();

		retornoMenu();
	}

	static void retornoMenu() throws IOException {

		printCentralizado(destaque, "Você deseja retornar ao Menu? (Sim/Não).", 62);

		do {
			System.out.print(setaSimbolo + "            ➙ " + resposta);
			String retornoMenu = sc.nextLine().toLowerCase();
			System.out.println();

			if (retornoMenu.equals("sim")) {
				Menu();
				return;

			} else if (retornoMenu.equals("nao") || retornoMenu.equals("não")) {
				printCentralizado(mensagem, "Encerrando...", 61);
				printCentralizado(mensagem, "Até a próxima!", 61);
				return;

			} else {
				printCentralizado(correcao, "Digite apenas 'Sim' ou 'Não'.", 63);
			}

		} while (true);
	}

	static void restaurarDados() throws IOException {

		printCentralizado(mensagem, "Isso vai apagar TODOS os dados (cadastro, entradas, saídas etc).", 60);

		String entrada;

		do {
			System.out.printf("%7s%sDigite %sDELETAR%s para continuar ou %s0%s para cancelar.%n", "", mensagem,
					destaque, mensagem, destaque, mensagem);
			System.out.print(setaSimbolo + "        ➙ " + resposta);
			entrada = sc.nextLine().trim();
			System.out.println();

			if (entrada.equalsIgnoreCase("deletar")) {

				new File("Nome.txt").delete();
				new File("Saldo.txt").delete();
				new File("Renda.txt").delete();

				printCentralizado(sucesso, "✔ Dados apagados!", 59);
				printCentralizado(sucesso, "Reiniciando...", 62);
				System.out.println();

				nomeUsuario();
				boasVindas();
				Saldo();
				rendaMensal();
				Menu();
				return;

			} else if (entrada.equalsIgnoreCase("0")) {
				printCentralizado(destaque, "Operação cancelada.", 60);
				System.out.println();
				retornoMenu();
				return;

			} else {
				printCentralizado(correcao, "Digite apenas 'DELETAR' ou '0'.", 60);
				System.out.println();
			}
		} while (true);

	}
}
