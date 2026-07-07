
import java.util.Arrays;

public class App {
    public static void main(String[] args) throws Exception {
        
        //Declarando a Array com a quantidade de LINHAS & COLUNAS
        int[][] my2DArray = new int[3][3];

        //Definindo o conteúdo das LINHAS E COLUNAS
        my2DArray[0][0] = 1;
        my2DArray[0][1] = 2;
        my2DArray[0][2] = 3;
        my2DArray[1][0] = 4;
        my2DArray[1][1] = 5;
        my2DArray[1][2] = 6;
        my2DArray[2][0] = 7;
        my2DArray[2][1] = 8;
        my2DArray[2][2] = 9;

        System.out.println("My @d Array length is: " + my2DArray.length);

        //For de FORA usado para verificar o tamanho das COLUNAS
        for (int i = 0; i < my2DArray.length; i++) {
            
            //For de DENTRO usado para verificar o tamanho das LINHAS
            for (int j = 0; j < my2DArray[i].length; j++) {
                //Imprimindo a tabela de Arrays (COLUNA E LINHA)
                System.out.print(my2DArray[i][j] + " ");
                
            }
            //Usado para dar uma quebra de linha
            System.out.println();
            
        }


    }
}
