package lp3s;

import java.util.Scanner;

public class Lp3s {
 public static void main(String[] args) {
double areaTotal,areaComodo, comprimento, largura;
String nome;
char continua='S';
areaTotal=0;
Scanner teclado = new Scanner(System.in);
while(continua=='S'){
     System.out.printf("Digite o nome do comodo: \n");
     nome = teclado.next();
     System.out.printf("Digite o comprimento do comodo: \n");
     comprimento = teclado.nextDouble();
     System.out.printf("Digite a largura do comodo: \n");
     largura = teclado.nextDouble();
     areaComodo=comprimento*largura;
     areaTotal=areaTotal+areaComodo;
     System.out.printf("o nome do ultimo comodo e %s \n", nome);
     System.out.printf("a area total e de %10.2f \n", areaTotal);
     System.out.printf("a area do comodo e de %.1f \n", areaComodo);
     System.out.println("Deseja Continuar? (S/N)");
     continua = teclado.next().toUpperCase().charAt(0);}
     System.out.println("Fim do programa.");
    }
}
