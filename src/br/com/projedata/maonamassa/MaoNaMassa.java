package br.com.projedata.maonamassa;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import br.com.projedata.maonamassa.model.Funcionario;

/**
 * @author Gian Arantes
 * @version 1.0
 * @since 2026-04-09
 * 
 *        Desafio: MaoNaMassa para a empresa Projedata.
 * 
 *        Para maiores informações, consulte o arquivo README.md no repositório
 *        do projeto:
 *        https://github.com/GianArantes/projedataInformatica
 * 
 */

public class MaoNaMassa {
    public static void main(String[] args) throws Exception {

        // Item 3.1 do Desafio - Inserindo os Funcionários e exibindo suas informações
        System.out.println("Item 3.1 do Desafio - Inserindo os Funcionários e exibindo suas informações");
        List<Funcionario> funcionarios = insereFuncionarios();
        funcionarios.forEach(System.out::println);

        System.out.println("========================================");

        // Item 3.2 do Desafio - Exibindo removendo o funcionário João
        System.out.println("Item 3.2 do Desafio - Exibindo removendo o funcionário João");
        funcionarios.removeIf(funcionario -> funcionario.getNome().equalsIgnoreCase("João"));
        funcionarios.forEach(System.out::println);

        System.out.println("========================================");

        /*
         * Item 3.3 do Desafio - Imprimir todos os funcionários com todas suas
         * informações, sendo que:
         * 3.3.1 - informação de data deve ser exibido no formato dd/mm/aaaa;
         * 3.3.2 - informação de valor numérico deve ser exibida no formatado com
         * separador de
         * milhar como ponto e decimal como vírgula.
         */

        System.out.println("Item 3.3 do Desafio - Imprimir todos os funcionários com data e valor formatados:");
        // Criação do método para impressão de funcionários com data e valor formatados
        imprimeFuncionarios(funcionarios);

        System.out.println("========================================");

        // Item 3.4 do Desafio – Os funcionários receberam 10% de aumento de salário,
        // atualizar a lista de funcionários com novo valor.
        System.out.println(
                "Item 3.4 do Desafio - Os funcionários receberam 10% de aumento de salário, atualizar a lista de funcionários com novo valor:");
        funcionarios.forEach(funcionario -> {
            BigDecimal aumento = funcionario.getSalario().multiply(new BigDecimal("0.10"));
            funcionario.setSalario(funcionario.getSalario().add(aumento));
        });
        imprimeFuncionarios(funcionarios);

        System.out.println("========================================");

        // Item 3.5 e 3.6 do Desafio – Agrupar os funcionários por função em um MAP,
        // sendo a chave a “função” e o valor a “lista de funcionários” e depois
        // imprimir.
        System.out.println(
                "Item 3.5 do Desafio - Agrupar os funcionários por função em um MAP, sendo a chave a \"função\" e o valor a \"lista de funcionários\":");

        Map<String, List<Funcionario>> funcionariosPorFuncao = funcionarios.stream()
                .collect(Collectors.groupingBy(Funcionario::getFuncao));
        funcionariosPorFuncao.forEach((funcao, listaFuncionarios) -> {
            System.out.println("\nFunção: " + funcao);
            System.out.println("----------------------------------------------");
            listaFuncionarios.forEach(System.out::println);
        });

        System.out.println("========================================");

        // Item 3.8 do Desafio - Imprimir os funcionários que fazem aniversário no mês
        // 10 e 12.
        System.out.println(
                "Item 3.8 do Desafio - Imprimir os funcionários que fazem aniversário no mês 10 e 12:");
        funcionarios.stream()
                .filter(funcionario -> funcionario.getDataNascimento().getMonthValue() == 10
                        || funcionario.getDataNascimento().getMonthValue() == 12)
                .forEach(System.out::println);

        System.out.println("========================================");

        // Item 3.9 do Desafio - Imprimir o funcionário com a maior idade, exibir os
        // atributos:
        // nome e idade.
        System.out.println(
                "Item 3.9 do Desafio - Imprimir o funcionário com a maior idade, exibir os atributos: nome e idade:");
        Funcionario maisVelho = funcionarios.stream()
                .min(Comparator.comparing(Funcionario::getDataNascimento))
                .orElseThrow();
        System.out.println("Nome: " + maisVelho.getNome());
        //Utilização da Classe ChronoUnit para calcular a idade do funcionário mais velho, utilizando a data de nascimento e a data atual.
        System.out.println("Idade: " + ChronoUnit.YEARS.between(maisVelho.getDataNascimento(), LocalDate.now()) + " anos");
        System.out.println("========================================");

        // Item 3.10 do Desafio - Imprimir a lista de funcionários por ordem alfabética.
        System.out.println("Item 3.10 do Desafio - Imprimir a lista de funcionários por ordem alfabética:");
        funcionarios.stream()
                .sorted(Comparator.comparing(Funcionario::getNome))
                .forEach(System.out::println);

        System.out.println("========================================");

        // Item 3.11 do Desafio - Imprimir o total dos salários dos funcionários.
        System.out.println("Item 3.11 do Desafio - Imprimir o total dos salários dos funcionários:");
        BigDecimal totalSalarios = funcionarios.stream()
                .map(Funcionario::getSalario)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.println("Total dos salários dos funcionários: R$ " + formataSalario(totalSalarios));

        // Item 3.12 do Desafio - Imprimir quantos salários mínimos ganha cada
        // funcionário, considerando que o salário mínimo é R$ 1212,00.
        System.out.println("Item 3.12 do Desafio - Imprimir quantos salários mínimos ganha cada funcionário, considerando que o salário mínimo é R$ 1212,00:");
        BigDecimal salarioMinimo = new BigDecimal("1212.00");
        funcionarios.stream()
                .forEach(f -> {
                    BigDecimal result = f.getSalario().divide(salarioMinimo, 2, RoundingMode.HALF_UP);
                    System.out.println(f.getNome() + " ganha" + formataSalario(result) + " salários mínimos.");
                });
    }

    public static List<Funcionario> insereFuncionarios() {

        // Criação da Maria
        Funcionario maria = new Funcionario("Maria", formataData("18/10/2000"), new BigDecimal("2009.44"), "Operador");
        
        // Criação do João
        Funcionario joao = new Funcionario("João", formataData("12/05/1990"), new BigDecimal("2284.38"), "Operador");

        // Criação do Caio
        Funcionario caio = new Funcionario("Caio", formataData("02/05/1961"), new BigDecimal("9836.14"), "Coordenador");

        // Criação do Miguel
        Funcionario miguel = new Funcionario("Miguel", formataData("14/10/1988"), new BigDecimal("19119.88"), "Diretor");

        // Criação da Alice
        Funcionario alice = new Funcionario("Alice", formataData("05/01/1995"), new BigDecimal("2234.68"), "Recepcionista");

        // Criação do Heitor
        Funcionario heitor = new Funcionario("Heitor", formataData("19/11/1999"), new BigDecimal("1582.72"), "Operador");

        // Criação do Arthur
        Funcionario arthur = new Funcionario("Arthur", formataData("31/03/1993"), new BigDecimal("4071.84"), "Contador");
        
        // Criação da Laura
        Funcionario laura = new Funcionario("Laura", formataData("08/07/1994"), new BigDecimal("3017.45"), "Gerente");

        // Criação da Heloísa
        Funcionario heloisa = new Funcionario("Heloísa", formataData("24/05/2003"), new BigDecimal("1606.85"), "Eletricista");

        // Criação da Helena
        Funcionario helena = new Funcionario("Helena", formataData("02/09/1996"), new BigDecimal("2799.93"), "Gerente");

        // Adicionando e retornando os funcionários em uma lista
        return new ArrayList<Funcionario>(List.of(maria, joao, caio, miguel, alice, heitor, arthur, laura, heloisa, helena));

    }

    private static LocalDate formataData(String data) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return LocalDate.parse(data, formatter);
    }

    private static void imprimeFuncionarios(List<Funcionario> funcionarios) {
        funcionarios.forEach(System.out::println);
    }

    private static String formataSalario(BigDecimal salario) {
        NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.of("pt", "BR"));
        return nf.format(salario).replace("R$", "").trim();
    }

}
