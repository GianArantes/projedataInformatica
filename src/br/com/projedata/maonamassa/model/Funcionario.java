package br.com.projedata.maonamassa.model;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/*
 * Classe Funcionario, que herda da classe Pessoa, representando um funcionário com atributos adicionais de salário e função.
 * A classe inclui construtores, getters e setters para os atributos, além de métodos para formatação de data e salário, 
 * e sobrescrita dos métodos hashCode, equals e toString para comparação e representação do objeto.
 * */


public class Funcionario extends Pessoa {

    private BigDecimal salario;
    private String funcao;

    public Funcionario(String nome, LocalDate dataNascimento, BigDecimal salario, String funcao) {
        super(nome, dataNascimento);
        this.salario = salario;
        this.funcao = funcao;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    public String getFuncao() {
        return funcao;
    }

    public void setFuncao(String funcao) {
        this.funcao = funcao;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = super.hashCode();
        result = prime * result + ((salario == null) ? 0 : salario.hashCode());
        result = prime * result + ((funcao == null) ? 0 : funcao.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (!super.equals(obj))
            return false;
        if (getClass() != obj.getClass())
            return false;
        Funcionario other = (Funcionario) obj;
        if (salario == null) {
            if (other.salario != null)
                return false;
        } else if (!salario.equals(other.salario))
            return false;
        if (funcao == null) {
            if (other.funcao != null)
                return false;
        } else if (!funcao.equals(other.funcao))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Nome: " + getNome() + ", Data de Nascimento: " + formataDataToString(getDataNascimento()) + ", Salário: R$" + formataSalario(salario)
                + ", Função: " + funcao;
    }

    private String formataDataToString(LocalDate data) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String dataFormatada = data.format(formatter);
        return dataFormatada;

    }

    private String formataSalario(BigDecimal salario) {
        NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.of("pt", "BR"));
        return nf.format(salario).replace("R$", "").trim();
    }

}
