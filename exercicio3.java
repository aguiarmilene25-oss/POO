// ==================== EXERCÍCIO 3 ====================
// Adicionar exceções ao código de divisão

import java.util.Scanner;
import java.util.InputMismatchException;

public class exercicio3 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        try {
            System.out.println("=== Divisão de dois números ==");
            System.out.print("Informe o penúltimo número do seu celular: ");
            int x = teclado.nextInt();
            
            System.out.print("Informe o último dígito do seu celular: ");
            int y = teclado.nextInt();
            
            if (y == 0) {
                throw new ArithmeticException("Divisão por zero não é permitida!");
            }
            
            double r = (double) x / y;
            System.out.println("O resultado da divisão é " + r);
            
        } catch (InputMismatchException e) {
            System.out.println("Erro: Você deve digitar apenas números inteiros!");
        } catch (ArithmeticException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        } finally {
            teclado.close();
        }
    }
}