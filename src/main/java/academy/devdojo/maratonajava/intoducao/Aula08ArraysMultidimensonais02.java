package academy.devdojo.maratonajava.intoducao;

public class Aula08ArraysMultidimensonais02 {
    public static void main(String[] args) {
        // 1,2,3,4,5 Meses
        // 31,28,31,30 Dias
        int[][] dias = new int[12][31];
        dias[0][0] = 1;
        dias[0][14] = 15;
        dias[0][30] = 31;

        dias[1][0] = 1;
        dias[1][14] = 15;
        dias[1][27] = 28;

        for (int i = 0; i < dias.length; i++) {
            for (int j = 0; j < dias[i].length; j++) {
                System.out.println(dias[i][j]);
            }
        }
        for(int[] arrBase: dias){
            for (int num: arrBase){
                System.out.println(num);
            }
        }
    }
}
