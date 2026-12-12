package com.aafia;import java.nio.charset.StandardCharsets;

public class KeyGenerator {
    public static int[][] join(int[][] a11, int[][] a12, int[][] a21, int[][] a22) {
        int n = a11.length;
        int[][] result = new int[2 * n][2 * n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                result[i][j]         = a11[i][j];   // top-left
                result[i][j + n]     = a12[i][j];   // top-right
                result[i + n][j]     = a21[i][j];   // bottom-left
                result[i + n][j + n] = a22[i][j];   // bottom-right
            }
        }
        return result;
    }

    public static int[][] buildKey(String password){
        if(password == null ||  password.length() != 5){
            throw new IllegalArgumentException("INVALID PASSWORD, password must be 5 characters long");
        }
        byte [] ascii = password.getBytes(StandardCharsets.UTF_8);

        for (int i = 0; i < ascii.length; i++) {        //for characters like é or €
            if (ascii[i] < 0) {
                throw new IllegalArgumentException("Password must contain only ASCII characters");
            }
        }
        int k = ascii[4];
        if(k%2 ==  0){      //if k is even, make it odd
            k = k+1;
        }
        if(k == 1){         //k is weak
            k = 3;
        }
        int invK = MatrixUtils.modInverse(k);
        int [][] a11 = new int[2][2];
        int  m = -1;
        for(int i = 0; i < 2; i++){         //conversion of 1D byte array to 2D A11 array
            for(int j = 0; j < 2; j++){
                m++;
                a11[i][j] = ascii[m];
            }
        }
        int [][]id = MatrixUtils.identity(2);
        int [][]a12 = MatrixUtils.scale(MatrixUtils.sub2D(id, a11), k);
        int [][]a21 = MatrixUtils.scale(MatrixUtils.add2D(id, a11), invK);
        int [][]a22 = MatrixUtils.scale(a11, -1);

        int [][]a = KeyGenerator.join(a11, a12, a21, a22);

        if (!MatrixUtils.isIdentity(MatrixUtils.multiply(a, a))) {
            throw new IllegalArgumentException("Key is not involutory");
        }
        return a;
    }


}
