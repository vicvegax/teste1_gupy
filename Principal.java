import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class Principal {

  // Formatadores estáticos para reutilização
  private static final DateTimeFormatter FORMATADOR_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
  private static final DecimalFormat FORMATADOR_MOEDA;

  static {
      DecimalFormatSymbols simbolos = new DecimalFormatSymbols(new Locale("pt", "BR"));
      simbolos.setDecimalSeparator(',');
      simbolos.setGroupingSeparator('.');
      FORMATADOR_MOEDA = new DecimalFormat("#,##0.00", simbolos);
  }

  public static void main(String[] args) {
      // 3.1 - Inserir todos os funcionários (Dados da tabela informada)
      List<Funcionario> funcionarios = new ArrayList<>(Arrays.asList(
          new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"),
          new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"),
          new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"),
          new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"),
          new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"),
          new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"),
          new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"),
          new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"),
          new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"),
          new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente")
      ));
      System.out.println("=== 3.1 Todos os Funcionários ===");
      imprimirFuncionarios(funcionarios);

      // 3.2 - Remover o funcionário "João"
      funcionarios.removeIf(f -> f.getNome().equals("João"));
      
      System.out.println("=== 3.2 Funcionário João foi removido ===\n");

      // 3.3 - Todos os Funcionários ===
      System.out.println("=== 3.3 Todos os Funcionários ===");
      imprimirFuncionarios(funcionarios);

      // 3.4 - Aumento de 10%
      System.out.println("=== 3.4 Aumento de 10% no salários de Todos os Funcionários ===");
      for (Funcionario f : funcionarios) {
          BigDecimal aumento = f.getSalario().multiply(new BigDecimal("0.10"));
          f.setSalario(f.getSalario().add(aumento));
      }
      imprimirFuncionarios(funcionarios);

      // 3.5 - Agrupar por função em um MAP
      Map<String, List<Funcionario>> agrupadosPorFuncao = funcionarios.stream()
              .collect(Collectors.groupingBy(Funcionario::getFuncao));

      // 3.6 - Funcionários Agrupados por Função
      System.out.println("=== 3.6 Funcionários Agrupados por Função ===");
      agrupadosPorFuncao.forEach((funcao, lista) -> {
          System.out.println("Função: " + funcao);
          lista.forEach(f -> System.out.println("  - " + f.getNome()));
      });

      // 3.7 - NÃO TEM

      // 3.8 - Aniversariantes do mês 10 e 12
      System.out.println("\n=== 3.8 Aniversariantes do mês 10 e 12 ===");
      funcionarios.stream()
              .filter(f -> f.getDataNascimento().getMonthValue() == 10 || f.getDataNascimento().getMonthValue() == 12)
              .forEach(f -> System.out.println(f.getNome() + " - " + f.getDataNascimento().format(FORMATADOR_DATA)));

      // 3.9 - Funcionário com maior idade
      System.out.println("\n=== 3.9 Funcionário com maior idade ===");
      Funcionario maisVelho = Collections.min(funcionarios, Comparator.comparing(Funcionario::getDataNascimento));
      int idade = Period.between(maisVelho.getDataNascimento(), LocalDate.now()).getYears();
      System.out.println("Nome: " + maisVelho.getNome() + ", Idade: " + idade + " anos");

      // 3.10 - Funcionários em ordem alfabética
      System.out.println("\n=== 3.10 Funcionários em ordem alfabética ===");
      List<Funcionario> ordemAlfabetica = new ArrayList<>(funcionarios);
      ordemAlfabetica.sort(Comparator.comparing(Pessoa::getNome));
      ordemAlfabetica.forEach(f -> System.out.println(f.getNome()));

      // 3.11 - Total dos Salários
      System.out.println("\n=== 3.11 Total dos Salários ===");
      BigDecimal totalSalarios = funcionarios.stream()
              .map(Funcionario::getSalario)
              .reduce(BigDecimal.ZERO, BigDecimal::add);
      System.out.println("Total: R$ " + FORMATADOR_MOEDA.format(totalSalarios));

      //3.12 - Quantidade de Salários Mínimos (R$ 1.212,00)
      System.out.println("\n=== 3.12 Quantidade de Salários Mínimos (Base R$ 1.212,00) ===");
      BigDecimal salarioMinimo = new BigDecimal("1212.00");
      funcionarios.forEach(f -> {
          BigDecimal qtdSalariosMinimos = f.getSalario().divide(salarioMinimo, 2, RoundingMode.HALF_UP);
          System.out.println(f.getNome() + " ganha " + qtdSalariosMinimos + " salários mínimos.");
      });
  }

  // Método auxiliar para mostrar Tabela de Funcionários
  private static void imprimirFuncionarios(List<Funcionario> funcionarios) {
    System.out.printf("Nome       | Data Nascimento | Salário    | Função%n");
    for (Funcionario f : funcionarios) {
      String dataFormatada = f.getDataNascimento().format(FORMATADOR_DATA);
      String salarioFormatado = FORMATADOR_MOEDA.format(f.getSalario());
      
      System.out.printf("%-10s | %-15s | %-10s | %s%n",
              f.getNome(), dataFormatada, salarioFormatado, f.getFuncao());
    }
    System.out.println();
  }
}