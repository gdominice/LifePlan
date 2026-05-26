package LifePlan;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class SistemaFinanceiro {

	static Scanner sc = new Scanner(System.in);

	static String RESET = "\u001B[0m";
	static String cor_mensagem = "\u001B[38;5;150m";
	static String cor_setaSimbolo = "\u001B[38;5;172m";
	static String cor_resposta = "\u001B[38;5;229m";
	static String cor_correcao = "\u001B[38;5;203m";
	static String cor_destaque = "\u001B[38;5;222m";
	static String cor_atencao = "\u001B[38;5;228m";
	static String cor_sucesso = "\u001B[38;5;40m";

	static String nome;
	static double saldo;
	static double renda;

	public static void main(String[] args) throws IOException {

		nomeUsuario();
		boasVindas();
		saldo();
		rendaMensal();
		menu();
	}

	static void printCentralizado(String cor, String texto, int larguraTela) {

		if (texto.length() >= larguraTela) {
			System.out.println(cor + texto + RESET);
			return;
		}

		int espacos = (larguraTela - texto.length()) / 2;

		for (int i = 0; i < espacos; i++) {
			System.out.print(" ");
		}

		System.out.println(cor + texto + RESET);
	}

	static void nomeUsuario() throws IOException {

		File arquivoNome = new File("Nome.txt");

		if (!arquivoNome.exists() || arquivoNome.length() == 0) {

			String entradaNome;

			do {
				printCentralizado(cor_mensagem, "Antes de começarmos, me diga, como posso te chamar?", 62);
				System.out.print(cor_setaSimbolo + "      ➙ " + cor_resposta);
				entradaNome = sc.nextLine();
				System.out.println();

			} while (entradaNome.isEmpty());

			FileWriter textoNome = new FileWriter(arquivoNome);
			textoNome.write(String.valueOf(entradaNome));
			textoNome.close();
		}
		Scanner leitorNome = new Scanner(arquivoNome);
		nome = leitorNome.nextLine();
		leitorNome.close();
	}

	static void boasVindas() {

		printCentralizado(cor_mensagem, "Olá, " + nome + ".", 59);
		printCentralizado(cor_mensagem, "Tudo bem?", 60);
		System.out.println();

		printCentralizado(cor_mensagem, "⊹˚₊ Seja bem-vinda ao LifePlan. ₊˚⊹", 60);
		System.out.println();

		printCentralizado(cor_setaSimbolo, "𓍢ִ🍃", 59);
		printCentralizado(cor_destaque, "Programa criado especialmente para você", 60);
		printCentralizado(cor_destaque, "que deseja trazer conforto financeiro para a sua vida.", 60);
		printCentralizado(cor_setaSimbolo, "𓍢ִ🍃", 59);
		System.out.println();

		printCentralizado(cor_mensagem, "Podemos começar?", 59);
		System.out.println();
	}

	static void saldo() throws IOException {

		File arquivoSaldo = new File("Saldo.txt");

		if (!arquivoSaldo.exists() || arquivoSaldo.length() == 0) {
			printCentralizado(cor_mensagem, "Para iniciarmos, determine o saldo", 60);
			printCentralizado(cor_mensagem, "com o qual deseja iniciar as operações: ", 60);

			String saldoInicial;

			do {
				System.out.print(cor_setaSimbolo + "           ➙ " + cor_resposta);
				saldoInicial = sc.nextLine();
				saldoInicial = saldoInicial.replace(",", ".");
				System.out.println();

				if (!saldoInicial.matches("\\d+(\\.\\d+)?")) {
					printCentralizado(cor_correcao, "Digite apenas o valor do saldo inicial.", 60);
				}

			} while (!saldoInicial.matches("\\d+(\\.\\d+)?"));

			printCentralizado(cor_sucesso, "Saldo registrado com sucesso.", 60);
			System.out.println();

			FileWriter textoSaldo = new FileWriter(arquivoSaldo);
			textoSaldo.write(String.valueOf(saldoInicial));
			textoSaldo.close();
		}

		Scanner leitorSaldo = new Scanner(arquivoSaldo);
		String textoSaldo = leitorSaldo.nextLine().trim().replace(",", ".");
		leitorSaldo.close();

		if (!textoSaldo.matches("\\d+(\\.\\d+)?")) {
			saldo = 0;
		} else {
			saldo = Double.parseDouble(textoSaldo);
		}
	}

	static void salvarSaldo() throws IOException {
		FileWriter writer = new FileWriter("Saldo.txt");
		writer.write(String.valueOf(saldo));
		writer.close();
	}

	static void rendaMensal() throws IOException {

		File arquivoRenda = new File("Renda.txt");

		if (!arquivoRenda.exists() || arquivoRenda.length() == 0) {

			String decisao;

			do {
				printCentralizado(cor_mensagem, "Deseja estabelecer uma renda mensal?", 60);
				System.out.print(cor_setaSimbolo + "             ➙ " + cor_resposta);
				decisao = sc.nextLine();
				System.out.println();

				if (decisao.equalsIgnoreCase("sim")) {

					String entradaRenda;

					do {
						printCentralizado(cor_mensagem, "Determine o valor de sua renda mensal:", 61);
						System.out.print(cor_setaSimbolo + "            ➙ " + cor_resposta);
						entradaRenda = sc.nextLine();
						entradaRenda = entradaRenda.replace(",", ".");
						System.out.println();

						if (!entradaRenda.matches("\\d+(\\.\\d+)?")) {
							printCentralizado(cor_correcao, "Digite apenas o valor da renda.", 60);
							System.out.println();
						}

						else if (Double.parseDouble(entradaRenda) == 0) {
							printCentralizado(cor_correcao, "Digite um valor válido.", 60);
							System.out.println();
						}

					} while (!entradaRenda.matches("\\d+(\\.\\d+)?") || Double.parseDouble(entradaRenda) == 0);

					FileWriter textoRenda = new FileWriter(arquivoRenda);
					textoRenda.write(String.valueOf(entradaRenda));
					textoRenda.close();

					printCentralizado(cor_sucesso, "Renda registrada com sucesso.", 60);
					System.out.println();
					break;
				}

				else if (decisao.equalsIgnoreCase("nao") || decisao.equalsIgnoreCase("não")) {

					renda = 0;

					FileWriter textoRenda = new FileWriter(arquivoRenda);
					textoRenda.write("0");
					textoRenda.close();

					printCentralizado(cor_destaque, "Prosseguindo sem uma renda estabelecida.", 61);
					System.out.println();
					break;
				}

				else {
					printCentralizado(cor_correcao, "Digite sim ou não.", 60);
					System.out.println();
				}

			} while (true);
		}
		Scanner leitorArquivo = new Scanner(arquivoRenda);
		String textoRenda = leitorArquivo.nextLine();
		renda = Double.parseDouble(textoRenda);
		leitorArquivo.close();
	}

	static void salvarRenda() throws IOException {
		FileWriter writer = new FileWriter("Renda.txt");
		writer.write(String.valueOf(renda));
		writer.close();
	}

	static void menu() throws IOException {

		printCentralizado(cor_setaSimbolo, "⊱🪷⊰", 58);
		printCentralizado(cor_destaque, "Menu", 58);
		printCentralizado(cor_setaSimbolo, "⊱🪷⊰", 58);
		System.out.println();

		printCentralizado(cor_destaque, "𝟏 - Consultar saldo.", 58);
		printCentralizado(cor_destaque, "𝟐 - Plano de compra.", 58);
		printCentralizado(cor_destaque, "𝟑 - Registrar entrada.", 60);
		printCentralizado(cor_destaque, "𝟒 - Registrar saída.", 58);
		printCentralizado(cor_destaque, "𝟓 - Avançar mês (receber renda mensal).", 76);
		printCentralizado(cor_destaque, "𝟔 - Alterar renda.", 55);
		printCentralizado(cor_destaque, "7 - Restaurar dados.", 56);
		printCentralizado(cor_destaque, "8 - Finalizar sessão.", 58);
		System.out.println();

		String operacao;

		do {
			printCentralizado(cor_mensagem, "Qual operação deseja realizar?", 60);
			System.out.print(cor_setaSimbolo + "                ➙ " + cor_resposta);
			operacao = sc.nextLine();
			System.out.println();

			if (!operacao.equals("1") && !operacao.equals("2") && !operacao.equals("3") && !operacao.equals("4")
					&& !operacao.equals("5") && !operacao.equals("6") && !operacao.equals("7")
					&& !operacao.equals("8")) {
				printCentralizado(cor_correcao, "Digite opções de 1 a 8.", 61);
				System.out.println();
			}

		} while (!operacao.equals("1") && !operacao.equals("2") && !operacao.equals("3") && !operacao.equals("4")
				&& !operacao.equals("5") && !operacao.equals("6") && !operacao.equals("7") && !operacao.equals("8"));

		switch (operacao) {
		case "1":
			consultarSaldo();
			return;
		case "2":
			planoCompra();
			return;
		case "3":
			entradas();
			return;
		case "4":
			saida();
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
			printCentralizado(cor_mensagem, "Encerrando...", 61);
			printCentralizado(cor_mensagem, "Até a próxima!", 60);
			return;
		}
	}

	static void consultarSaldo() throws IOException {

		LocalDate dataAtual = LocalDate.now();
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		String dataFormatada = dataAtual.format(formato);

		printCentralizado(cor_setaSimbolo, "ʚ──────────────────────────────ɞ", 61);
		printCentralizado(cor_mensagem, "CONSULTA DE SALDO", 61);
		printCentralizado(cor_setaSimbolo, "ʚ──────────────────────────────ɞ", 61);

		printCentralizado(cor_mensagem, "Data: " + dataFormatada, 47);
		System.out.println();

		printCentralizado(cor_mensagem, "Saldo disponível.... R$ " + saldo, 58);
		System.out.println();

		printCentralizado(cor_mensagem, "Renda base........ R$ " + renda, 56);
		printCentralizado(cor_setaSimbolo, "ʚ──────────────────────────────ɞ", 61);
		System.out.println();

		retornoMenu();
	}

	static void planoCompra() throws IOException {

		printCentralizado(cor_setaSimbolo, "ʚ─────────────────────────────────ɞ", 61);
		printCentralizado(cor_mensagem, "PLANO DE COMPRA", 61);
		printCentralizado(cor_setaSimbolo, "ʚ─────────────────────────────────ɞ", 61);

		String planoValor;

		do {
			printCentralizado(cor_mensagem, "Insira o valor total da compra:", 61);
			System.out.print(cor_setaSimbolo + "                ➙ " + cor_resposta);
			planoValor = sc.nextLine();
			planoValor = planoValor.replace(",", ".");
			System.out.println();

			if (!planoValor.matches("\\d+(\\.\\d+)?")) {
				printCentralizado(cor_correcao, "Digite apenas o valor.", 63);
				System.out.println();
			}

			else if (Double.parseDouble(planoValor) == 0) {
				printCentralizado(cor_correcao, "Digite um valor válido.", 64);
				System.out.println();
			}

		} while (!planoValor.matches("\\d+(\\.\\d+)?") || Double.parseDouble(planoValor) == 0);

		double valor = Double.parseDouble(planoValor);

		String entradaParcela;

		do {
			printCentralizado(cor_mensagem, "Em quantos meses deseja parcelar?", 62);
			System.out.print(cor_setaSimbolo + "               ➙ " + cor_resposta);
			entradaParcela = sc.nextLine();
			System.out.println();

			if (!entradaParcela.matches("\\d+")) {
				printCentralizado(cor_correcao, "Digite os meses numericamente.", 62);
				System.out.println();
			}

			else if (Double.parseDouble(entradaParcela) == 0) {
				printCentralizado(cor_correcao, "insira um mês válido", 60);
				System.out.println();
			}

		} while (!entradaParcela.matches("\\d+") || Double.parseDouble(entradaParcela) == 0);

		double parcela = Double.parseDouble(entradaParcela);
		double valorParcela = valor / parcela;
		double posPagamento = saldo - valorParcela;

		if (posPagamento > 200) {
			printCentralizado(cor_setaSimbolo, "ʚ────────────────────────────────────────ɞ", 63);
			printCentralizado(cor_mensagem, "RESULTADO", 60);
			printCentralizado(cor_setaSimbolo, "ʚ────────────────────────────────────────ɞ", 63);
			System.out.printf(cor_mensagem + "           Valor da parcela.............. R$ %.2f%n", valorParcela);
			System.out.printf(cor_mensagem + "           Saldo atual................... R$ %.2f%n", saldo);
			System.out.printf(cor_mensagem + "           Saldo após pagamento mensal... R$ %.2f%n", posPagamento);
			printCentralizado(cor_setaSimbolo, "ʚ────────────────────────────────────────ɞ", 63);
			System.out.println();

			printCentralizado(cor_sucesso, "✔ Este plano é viável!", 60);
			System.out.println();
		}

		else if (posPagamento <= 200) {
			printCentralizado(cor_setaSimbolo, "ʚ────────────────────────────────────────ɞ", 63);
			printCentralizado(cor_mensagem, "RESULTADO", 60);
			printCentralizado(cor_setaSimbolo, "ʚ────────────────────────────────────────ɞ", 63);
			System.out.printf(cor_mensagem + "           Valor da parcela.............. R$ %.2f%n", valorParcela);
			System.out.printf(cor_mensagem + "           Saldo atual................... R$ %.2f%n", saldo);
			System.out.printf(cor_mensagem + "           Saldo após pagamento mensal... R$ %.2f%n", posPagamento);
			printCentralizado(cor_setaSimbolo, "ʚ────────────────────────────────────────ɞ", 63);
			System.out.println();

			printCentralizado(cor_atencao, "⚠ Atenção: este plano compromete todo", 61);
			printCentralizado(cor_atencao, "ou grande parte do seu saldo.", 63);
			System.out.println();
		}

		retornoMenu();
	}

	static void entradas() throws IOException {

		printCentralizado(cor_setaSimbolo, "ʚ────────────────────────────────ɞ", 61);
		printCentralizado(cor_mensagem, "ENTRADAS", 60);
		printCentralizado(cor_setaSimbolo, "ʚ────────────────────────────────ɞ", 61);

		String quantidade;

		do {
			printCentralizado(cor_mensagem, "Quantas entradas deseja inserir?", 61);
			System.out.print(cor_setaSimbolo + "               ➙ " + cor_resposta);
			quantidade = sc.nextLine();

			if (!quantidade.matches("\\d+")) {
				System.out.println();
				printCentralizado(cor_correcao, "Digite em quantidades.", 62);
				System.out.println();
			}

			else if (Double.parseDouble(quantidade) == 0) {
				System.out.println();
				printCentralizado(cor_correcao, "Digite uma quantidade válida.", 63);
				System.out.println();
			}

		} while (!quantidade.matches("\\d+") || Double.parseDouble(quantidade) == 0);
		System.out.println();

		String entradaValor = " ";

		for (int i = 1; i <= Integer.parseInt(quantidade); i++) {

			printCentralizado(cor_setaSimbolo, "ʚ─────────────────────ɞ", 61);
			printCentralizado(cor_mensagem, "Entrada " + i, 61);
			printCentralizado(cor_setaSimbolo, "ʚ─────────────────────ɞ", 61);
			printCentralizado(cor_mensagem, "Descrição da entrada:", 61);
			System.out.print(cor_setaSimbolo + "                     ➙ " + cor_resposta);
			String categoria = sc.nextLine();

			do {
				printCentralizado(cor_mensagem, "Valor:", 47);
				System.out.print(cor_setaSimbolo + "                     ➙ " + cor_resposta);
				entradaValor = sc.nextLine();
				entradaValor = entradaValor.replace(",", ".");

				if (!entradaValor.matches("\\d+(\\.\\d+)?")) {
					System.out.println();
					printCentralizado(cor_correcao, "Digite apenas o valor.", 63);
					System.out.println();
				}

				else if (Double.parseDouble(entradaValor) == 0) {
					System.out.println();
					printCentralizado(cor_correcao, "Digite um valor válido.", 63);
					System.out.println();
				}

			} while (!entradaValor.matches("\\d+(\\.\\d+)?") || Double.parseDouble(entradaValor) == 0);

			printCentralizado(cor_setaSimbolo, "ʚ─────────────────────ɞ", 61);
			System.out.println();

			printCentralizado(cor_sucesso, "✔ Entrada registrada!", 60);
			System.out.println();

			Double valor = Double.parseDouble(entradaValor);

			saldo += valor;
			salvarSaldo();
		}

		retornoMenu();
	}

	static void saida() throws IOException {

		printCentralizado(cor_setaSimbolo, "ʚ────────────────────────────────ɞ", 60);
		printCentralizado(cor_mensagem, "SAÍDAS", 60);
		printCentralizado(cor_setaSimbolo, "ʚ────────────────────────────────ɞ", 60);

		String quantidade;

		do {
			printCentralizado(cor_mensagem, "Quantas saídas deseja registrar?", 61);
			System.out.print(cor_setaSimbolo + "               ➙ " + cor_resposta);
			quantidade = sc.nextLine();

			if (!quantidade.matches("\\d+")) {
				System.out.println();
				printCentralizado(cor_correcao, "Digite em quantidades.", 64);
				System.out.println();
			}

			else if (Double.parseDouble(quantidade) == 0) {
				System.out.println();
				printCentralizado(cor_correcao, "Digite uma quantidade válida.", 64);
				System.out.println();
			}

		} while (!quantidade.matches("\\d+") || Double.parseDouble(quantidade) == 0);
		System.out.println();

		String saidaValor = " ";

		for (int i = 1; i <= Integer.parseInt(quantidade); i++) {

			printCentralizado(cor_setaSimbolo, "ʚ───────────────────ɞ", 61);
			printCentralizado(cor_mensagem, "Saída " + i, 61);
			printCentralizado(cor_setaSimbolo, "ʚ───────────────────ɞ", 61);
			printCentralizado(cor_mensagem, "Descrição da saída:", 61);
			System.out.print(cor_setaSimbolo + "                      ➙ " + cor_resposta);
			String categoria = sc.nextLine();

			do {
				printCentralizado(cor_mensagem, "Valor:", 49);
				System.out.print(cor_setaSimbolo + "                      ➙ " + cor_resposta);
				saidaValor = sc.nextLine();
				saidaValor = saidaValor.replace(",", ".");

				if (!saidaValor.matches("\\d+(\\.\\d+)?")) {
					System.out.println();
					printCentralizado(cor_correcao, "Digite apenas o valor.", 64);
					System.out.println();
				}

				else if (Double.parseDouble(saidaValor) == 0) {
					System.out.println();
					printCentralizado(cor_correcao, "Digite um valor válido.", 64);
					System.out.println();
				}

			} while (!saidaValor.matches("\\d+(\\.\\d+)?") || Double.parseDouble(saidaValor) == 0);

			printCentralizado(cor_setaSimbolo, "ʚ────────────────ɞ", 61);
			System.out.println();

			printCentralizado(cor_sucesso, "✔ Saída registrada!", 60);
			System.out.println();

			Double valor = Double.parseDouble(saidaValor);

			saldo -= valor;
			salvarSaldo();
		}

		retornoMenu();
	}

	static void avancarMes() throws IOException {

		printCentralizado(cor_setaSimbolo, "━━━━━━━━━━━━━━━━━━", 60);
		printCentralizado(cor_mensagem, "Renda Atual: " + renda, 60);
		printCentralizado(cor_setaSimbolo, "━━━━━━━━━━━━━━━━━━", 60);
		System.out.println();

		String adicional;

		do {
			printCentralizado(cor_mensagem, "Deseja inserir algum adicional?", 60);
			printCentralizado(cor_mensagem, "— hora extra, 13°, bonificação.", 60);
			printCentralizado(cor_mensagem, "Sim/Não?", 59);

			System.out.print(cor_setaSimbolo + "                          ➙ " + cor_resposta);
			adicional = sc.nextLine().toLowerCase();
			System.out.println();

			if (adicional.equals("sim")) {
				inserirAdicionais();
				break;

			} else if (adicional.equals("nao") || adicional.equals("não")) {
				printCentralizado(cor_destaque, "Certo. Prosseguindo sem adicionais.", 60);
				System.out.println();
				semAdicionais();
				break;

			} else {
				printCentralizado(cor_correcao, "Digite apenas 'Sim' ou 'Não'.", 60);
				System.out.println();
			}

		} while (true);

		retornoMenu();
	}

	static void inserirAdicionais() throws IOException {

		printCentralizado(cor_setaSimbolo, "ʚ────────────────────────────────────ɞ", 61);
		printCentralizado(cor_mensagem, "ADICIONAIS", 61);
		printCentralizado(cor_setaSimbolo, "ʚ────────────────────────────────────ɞ", 61);

		String quantidade;

		do {
			printCentralizado(cor_mensagem, "Quantos adicionais deseja inserir?", 60);
			System.out.print(cor_setaSimbolo + "              ➙ " + cor_resposta);
			quantidade = sc.nextLine();
			System.out.println();

			if (!quantidade.matches("\\d+")) {
				printCentralizado(cor_correcao, "Digite em quantidades.", 60);
				System.out.println();
			}

			else if (Double.parseDouble(quantidade) == 0) {
				printCentralizado(cor_correcao, "Digite uma quantidade válida.", 60);
				System.out.println();
			}

		} while (!quantidade.matches("\\d+") || Double.parseDouble(quantidade) == 0);

		double somaAdicionais = 0;

		for (int i = 1; i <= Integer.parseInt(quantidade); i++) {

			printCentralizado(cor_mensagem, "Adicional " + i, 61);
			printCentralizado(cor_setaSimbolo, "ʚ─────────────────────────ɞ", 61);

			printCentralizado(cor_mensagem, "Descrição do adicional:", 61);
			System.out.print(cor_setaSimbolo + "                    ➙ " + cor_resposta);
			String categoria = sc.nextLine();

			String adicionalValor;

			do {
				printCentralizado(cor_mensagem, "Valor:", 45);
				System.out.print(cor_setaSimbolo + "                    ➙ " + cor_resposta);
				adicionalValor = sc.nextLine();
				adicionalValor = adicionalValor.replace(",", ".");

				if (!adicionalValor.matches("\\d+(\\.\\d+)?")) {
					System.out.println();
					printCentralizado(cor_correcao, "Digite apenas o valor.", 62);
					System.out.println();
				}

				else if (Double.parseDouble(adicionalValor) == 0) {
					System.out.println();
					printCentralizado(cor_correcao, "Digite um valor válido.", 63);
					System.out.println();
				}

			} while (!adicionalValor.matches("\\d+(\\.\\d+)?") || Double.parseDouble(adicionalValor) == 0);

			printCentralizado(cor_setaSimbolo, "ʚ─────────────────────────ɞ", 61);
			System.out.println();

			printCentralizado(cor_sucesso, "✔ Adicional registrado!", 60);
			System.out.println();

			Double valor = Double.parseDouble(adicionalValor);
			somaAdicionais += valor;
		}

		saldo += renda + somaAdicionais;
		salvarSaldo();

		printCentralizado(cor_setaSimbolo, "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━", 60);
		printCentralizado(cor_mensagem, "Total de adicionais: " + somaAdicionais, 60);
		printCentralizado(cor_mensagem, "Saldo atualizado: " + saldo, 60);
		printCentralizado(cor_setaSimbolo, "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━", 60);
		System.out.println();
	}

	static void semAdicionais() throws IOException {

		saldo += renda;
		salvarSaldo();

		printCentralizado(cor_setaSimbolo, "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━", 60);
		printCentralizado(cor_mensagem, "Saldo atualizado: " + saldo, 60);
		printCentralizado(cor_setaSimbolo, "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━", 60);
		System.out.println();
	}

	static void alterarRenda() throws IOException {
		printCentralizado(cor_setaSimbolo, "ʚ────────────────────────────────────ɞ", 60);
		printCentralizado(cor_mensagem, "ALTERAR RENDA MENSAL", 60);
		printCentralizado(cor_setaSimbolo, "ʚ────────────────────────────────────ɞ", 60);
		printCentralizado(cor_setaSimbolo, "━━━━━━━━━━━━━━━━━━", 60);
		printCentralizado(cor_mensagem, "Renda Atual: " + renda, 60);
		printCentralizado(cor_setaSimbolo, "━━━━━━━━━━━━━━━━━━", 60);

		String novaRenda;

		do {
			printCentralizado(cor_mensagem, "Digite o novo valor da renda mensal:", 60);
			System.out.print(cor_setaSimbolo + "             ➙ " + cor_resposta);
			novaRenda = sc.nextLine();
			novaRenda = novaRenda.replace(",", ".");
			System.out.println();

			if (!novaRenda.matches("\\d+(\\.\\d+)?")) {
				printCentralizado(cor_correcao, "Digite apenas o valor.", 62);
				System.out.println();
			}

			else if (Double.parseDouble(novaRenda) == 0) {
				printCentralizado(cor_correcao, "Digite um valor válido.", 60);
				System.out.println();
			}
		} while (!novaRenda.matches("\\d+(\\.\\d+)?") || Double.parseDouble(novaRenda) == 0);

		renda = Double.parseDouble(novaRenda);

		salvarRenda();

		printCentralizado(cor_destaque, "✔ Renda alterada com sucesso.", 60);
		System.out.println();

		retornoMenu();
	}

	static void retornoMenu() throws IOException {

		printCentralizado(cor_destaque, "Você deseja retornar ao Menu? (Sim/Não).", 62);

		do {
			System.out.print(cor_setaSimbolo + "            ➙ " + cor_resposta);
			String retornoMenu = sc.nextLine().toLowerCase();
			System.out.println();

			if (retornoMenu.equals("sim")) {
				menu();
				return;

			} else if (retornoMenu.equals("nao") || retornoMenu.equals("não")) {
				printCentralizado(cor_mensagem, "Encerrando...", 61);
				printCentralizado(cor_mensagem, "Até a próxima!", 61);
				return;

			} else {
				printCentralizado(cor_correcao, "Digite apenas 'Sim' ou 'Não'.", 63);
			}

		} while (true);
	}

	static void restaurarDados() throws IOException {

		printCentralizado(cor_mensagem, "Isso vai apagar TODOS os dados (cadastro, entradas, saídas etc).", 60);

		String entrada;

		do {
			System.out.printf("%7s%sDigite %sDELETAR%s para continuar ou %s0%s para cancelar.%n", "", cor_mensagem,
					cor_destaque, cor_mensagem, cor_destaque, cor_mensagem);
			System.out.print(cor_setaSimbolo + "        ➙ " + cor_resposta);
			entrada = sc.nextLine().trim();
			System.out.println();

			if (entrada.equalsIgnoreCase("deletar")) {

				new File("Nome.txt").delete();
				new File("Saldo.txt").delete();
				new File("Renda.txt").delete();

				printCentralizado(cor_sucesso, "✔ Dados apagados!", 59);
				printCentralizado(cor_sucesso, "Reiniciando...", 62);
				System.out.println();

				nomeUsuario();
				boasVindas();
				saldo();
				rendaMensal();
				menu();
				return;

			} else if (entrada.equalsIgnoreCase("0")) {
				printCentralizado(cor_destaque, "Operação cancelada.", 60);
				System.out.println();
				retornoMenu();
				return;

			} else {
				printCentralizado(cor_correcao, "Digite apenas 'DELETAR' ou '0'.", 60);
				System.out.println();
			}
		} while (true);

	}
}
