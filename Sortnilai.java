import java.util.Arrays;

public class Sortnilai {
    public static void main(String[] args) {
        
        int[] nilai = {78,65,90,55,88,72};
        for (int i = 0; i < nilai.length; i++){
            for (int j = 0; j < nilai.length - 1; j++){
                if (nilai[j] > nilai[j + 1]){
                    int temp = nilai[j];
                    nilai[j] = nilai[j + 1];
                    nilai[j + 1] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(nilai)); 
    }
   

}