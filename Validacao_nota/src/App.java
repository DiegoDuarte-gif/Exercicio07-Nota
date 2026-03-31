// Nome: Diego Ferreira Duarte
// Matrícula: 1261933438
import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
Scanner scanner = new Scanner(System.in);
System.out.print("Digite a nota do aluno (0 a 100): ");
int nota = 0;
nota = scanner.nextInt();
while (nota < 0 || nota > 100) {
    System.out.print("Nota inválida, tente novamente: ");
    nota = scanner.nextInt();
}
if (nota >= 90) {
    System.out.print("Muito bom! Aluno no conceito A");
}else 
    if (nota >= 75 && nota < 90) {
    System.out.print("Quase lá! Aluno no conceito B");
}else 
    if (nota>= 60 && nota < 75) {
    System.out.print("Dá pra melhorar! Aluno no conceito C");
}else 
    if (nota < 60 ) {
    System.out.print("Vish! Aluno no conceito D (REPROVADO)");
}
scanner.close();


    }
}
