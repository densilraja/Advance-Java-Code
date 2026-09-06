import java.util.Arrays;

public class Arr {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40};

        int[] a = new int[6];

        for (int i = 0; i < a.length; i++) {
            System.out.println(a[i]);
        }

        String[] s = {"Densil", "Raja"};
        System.out.println(Arrays.toString(s));
        for (int i = 0; i < s.length; i++) {
            System.out.println(s[i]);

        }

        char[] ch = {'a', 'b', 'c'};

//        System.out.println(arr);
//        System.out.println(s);
        System.out.println(ch);

        int[][] ab = new int[2][2];

        ab[0][0] = 10;
        ab[1][1] = 20;
        for (int i = 0; i < ab.length; i++) {
//            System.out.println(Arrays.toString(ab[i]));
            for (int j = 0; j < ab[0].length; j++) {
                System.out.println(ab[i][j]);
            }
        }

        revArr(arr);
    }
    public static void revArr(int[] arr){

    }
}
