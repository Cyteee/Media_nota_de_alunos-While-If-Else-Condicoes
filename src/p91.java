import java.util.Locale;
import java.util.Scanner;

public class p91 {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite as notas dos alunos (0 a 10): ");
        double notasAlunos, somaDeTodosOsNumerosDeNotas, contadorDaQuantidadeDeNotasDosAlunos, somaAlunosAprovados;
        notasAlunos = sc.nextDouble();
        somaDeTodosOsNumerosDeNotas = 0.0;
        contadorDaQuantidadeDeNotasDosAlunos = 0.0;
        somaAlunosAprovados = 0;
        int contadorAlunosAprovados = 0;

        while (notasAlunos >= 0 && notasAlunos <= 10){
            somaDeTodosOsNumerosDeNotas += notasAlunos;
            contadorDaQuantidadeDeNotasDosAlunos += 1;
            if (notasAlunos > 6.0){
                somaAlunosAprovados += notasAlunos;
                contadorAlunosAprovados += 1;
            }
            notasAlunos = sc.nextDouble();
        }

        if (contadorDaQuantidadeDeNotasDosAlunos > 0){
            double media = somaDeTodosOsNumerosDeNotas / contadorDaQuantidadeDeNotasDosAlunos;
            System.out.printf("A media de nota dos alunos e: %.0f%n", media);
        }
        else {
            System.out.println("Numero invalido!");
        }

        System.out.printf("A quantidade de alunos aprovados e: %d%n", contadorAlunosAprovados);


        sc.close();
    }
}