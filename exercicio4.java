
// ==================== EXERCÍCIO 4 ====================
// Método que subtrai duas matrizes 3x1 e guarda na terceira

public class exercicio4 {
    public static void subtrairMatrizes(double[][] m1, double[][] m2, double[][] resultado) {
        // Verifica se as matrizes têm tamanho 3x1
        if (m1.length != 3 || m1[0].length != 1 || 
            m2.length != 3 || m2[0].length != 1 ||
            resultado.length != 3 || resultado[0].length != 1) {
            throw new IllegalArgumentException("Todas as matrizes devem ser 3x1");
        }
        
        // Calcula a subtração: resultado = m1 - m2
        for (int i = 0; i < 3; i++) {
            resultado[i][0] = m1[i][0] - m2[i][0];
        }
    }
    
    public static void main(String[] args) {
        // Teste do método
        double[][] matriz1 = {{5.0}, {10.0}, {15.0}};
        double[][] matriz2 = {{2.0}, {3.0}, {5.0}};
        double[][] resultado = new double[3][1];
        
        subtrairMatrizes(matriz1, matriz2, resultado);
        
        System.out.println("Matriz 1 - Matriz 2 = Resultado:");
        for (int i = 0; i < 3; i++) {
            System.out.printf("%.2f - %.2f = %.2f\n", 
                matriz1[i][0], matriz2[i][0], resultado[i][0]);
        }
    }
}