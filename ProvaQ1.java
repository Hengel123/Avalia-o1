import java.util.Scanner;

public class ProvaQ1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Recebendo as notas uma a uma, sem usar loop
        System.out.print("Digite a 1º nota: ");
        double nota1 = scanner.nextDouble();
        
        System.out.print("Digite a 2º nota: ");
        double nota2 = scanner.nextDouble();
        
        System.out.print("Digite a 3º nota: ");
        double nota3 = scanner.nextDouble();
        
        System.out.print("Digite a 4º nota: ");
        double nota4 = scanner.nextDouble();
        
        System.out.print("Digite a 5º nota: ");
        double nota5 = scanner.nextDouble();
        
        System.out.print("Digite a 6º nota: ");
        double nota6 = scanner.nextDouble();
        
        System.out.print("Digite a 7º nota: ");
        double nota7 = scanner.nextDouble();
        
        System.out.print("Digite a 8º nota: ");
        double nota8 = scanner.nextDouble();
        
        double bimestre1 = (nota1 + nota2) / 2;
        double bimestre2 = (nota3 + nota4) / 2;
        double bimestre3 = (nota5 + nota6) / 2;
        double bimestre4 = (nota7 + nota8) / 2;
      

        // Cálculo das médias semestrais
        double media1Sem = (nota1 + nota2 + nota3 + nota4) / 4;
        double media2Sem = (nota5 + nota6 + nota7 + nota8) / 4;
        
        // Média final
        double mediaFinal = (media1Sem + media2Sem) / 2;
        
        // Mostrando resultados
        System.out.println("\nPráticas");
        System.out.printf("1º Bimestre: %.1f\n", nota1);
        System.out.printf("2º Bimestre: %.1f\n", nota2);
        System.out.printf("3º Bimestre: %.1f\n", nota3);
        System.out.printf("4º Bimestre: %.1f\n", nota4);
        System.out.printf("1º Semestre: %.1f\n", media1Sem);
        System.out.println("----------------------");
        System.out.printf("5º Bimestre: %.1f\n", nota5);
        System.out.printf("6º Bimestre: %.1f\n", nota6);
        System.out.printf("7º Bimestre: %.1f\n", nota7);
        System.out.printf("8º Bimestre: %.1f\n", nota8);
        System.out.printf("2º Semestre: %.1f\n", media2Sem);
        System.out.println("-----------------------");
        System.out.printf("Média Final: %.1f\n", mediaFinal);
        
        System.out.println();
    }
}
