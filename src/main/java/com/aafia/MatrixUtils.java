package com.aafia;

public class MatrixUtils {
    static int M = 256;

    public static int mod(int a){      // taking a mod
        int num = ((a%M)+M)%M;
        return num;
    }

    public static int modInverse(int k){    // inverse of a key
        if(k%2 == 0){
            throw new IllegalArgumentException ("Key cannot be a even number");
        }else{
            for(int i = 1; i <= 255; i = i+2){
                int inverseK = k * i;
                inverseK = MatrixUtils.mod(inverseK);
                if(inverseK == 1){
                    return i;
                }
            }
        }
        return -1;
    }

    public static int[][] multiply(int [][]a, int [][]b) {      // multiply 2 vectors
        int col_length = a[0].length;
        int row_length = b.length;
        int [][] result = new int[a.length][b[0].length];
        if (col_length != row_length){
            throw new IllegalArgumentException("As order of both matrices is not valid for multipication, so multipication not possible.");
        }else{
            for(int i = 0; i < a.length; i++){
                for(int  j = 0; j < b[0].length; j++){
                    for(int k = 0; k < a[0].length; k++){
                       result[i][j] += a[i][k] * b[k][j];
                       result[i][j] = mod(result[i][j]);
                    }
                }
            }
        }
    return result;
    }

    public static int[] multiplyVector(int [][]a, int[]v){      //for encryption, C = A × P
        int col_length = a[0].length;
        int row_length = v.length;
        int [] result =  new int[row_length];
        if(row_length != col_length){
            throw new IllegalArgumentException("As order of both matrices is not valid for multipication, so multipication not possible.");
        }else{
            for(int i = 0; i < a.length; i++){
                for(int j = 0; j < v.length; j++){
                    result[i] +=  a[i][j] * v[j];
                }
            }
        }
        for(int i = 0; i < result.length; i++){
            result[i] = mod(result[i]);
        }
        return result;
    }

    public static int[][] add2D (int[][]a, int [][]b){      //adding 2d matrices of same size
        int [][] result = new int[a.length][b[0].length];
        if(a.length != b.length || a[0].length != b[0].length){
            throw new IllegalArgumentException("As order of both matrices does not match so addition is not possoble");
        }else{
            for(int i = 0; i < a.length; i++){
                for(int  j = 0; j < a[0].length; j++){
                    result[i][j] = a[i][j] + b[i][j];
                    result[i][j] = mod(result[i][j]);
                }
            }
        }
        return result;
    }

    public static int[][] sub2D (int[][]a, int [][]b){      //substracting 2d matrices of same size
        int [][] result = new int[a.length][b[0].length];
        if(a.length != b.length || a[0].length != b[0].length){
            throw new IllegalArgumentException("As order of both matrices does not match so addition is not possoble");
        }else{
            for(int i = 0; i < a.length; i++){
                for(int  j = 0; j < a[0].length; j++){
                    result[i][j] = a[i][j] - b[i][j];
                    result[i][j] = mod(result[i][j]);
                }
            }
        }
        return result;
    }

    public static int[][] scale(int [][]a, int s){
        int [][] result = new int[a.length][a[0].length];
        for(int i = 0; i < a.length; i++){
            for(int  j = 0; j < a[0].length; j++){
                result[i][j] = a[i][j] * s;
                result[i][j] = mod(result[i][j]);
            }
        }
        return result;
    }

    public static boolean isIdentity(int [][]a){
        if(a.length != a[0].length){
            return false;
        }else{
            boolean valid =  false;
            for(int i = 0; i < a.length; i++){
                for(int j = 0; j < a.length; j++){
                    valid = false;
                    if(i == j){
                        if(a[i][j] == 1){
                            valid = true;
                        }
                    }else{
                        if(a[i][j] == 0){
                            valid = true;
                        }
                    }
                    if(valid == false){
                       return false;
                    }
                }
            }

        return true;}
    }

    public static int[][] identity(int n){
        int [][]result = new int[n][n];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(i == j){
                    result[i][j] = 1;
                }else{
                    result[i][j] = 0;
                }
            }
        }
        return result;
    }
}
