package com.aafia;
import java.nio.charset.StandardCharsets;
import java.util.Base64;


public class AdvancedHillCipher {
    public static int[] pad(byte [] data){
        int l =  data.length;
        int padLen = 4 - (l%4);
        int[] result = new int[data.length + padLen];

        for (int i = 0; i < data.length; i++) {         //byte to 0..255
            result[i] = data[i] & 0xFF;
        }
        for (int i = data.length; i < result.length; i++) {         //filling the end with padLen
            result[i] = padLen;
        }
        return result;
    }

    public static byte[] unpad(int []data) {
        int p = data[data.length - 1];
        if (p < 1 || p > 4) {       //checking the range
            throw new IllegalArgumentException("Wrong key or corrupted ciphertext");
        }
        for (int i = data.length - p; i < data.length; i++) {   //last p values must all equal p
            if (data[i] != p) {
                throw new IllegalArgumentException("Wrong key or corrupted ciphertext");
            }
        }
        byte []result = new byte[data.length - p];     //keep everything except the padding
        for(int i = 0; i < data.length - p; i++){
            result[i] = (byte) data[i];
        }
        return result;
    }

    public static int[] processBlocks(int []data, int [][]a) {
        int []output = new int[data.length];

        for (int i = 0; i < data.length; i += 4) {          //4 numbers at a time
            int[] block = new int[4];
            for (int j = 0; j < 4; j++) {
                block[j] = data[i + j];                     //copy the block
            }
            int[] result = MatrixUtils.multiplyVector(a, block);   //A × block (mod 256)

            for (int j = 0; j < 4; j++) {
                output[i + j] = result[j];                  //copy result into output
            }
        }
        return output;
    }

    public static String encrypt(String plaintext, String key) {
        int [][] A = KeyGenerator.buildKey(key);
        byte [] bytes = plaintext.getBytes(StandardCharsets.UTF_8);
        int [] padded = pad(bytes);
        int [] encrypted = processBlocks(padded, A);
        byte [] out = new byte[encrypted.length];

        for (int i = 0; i < encrypted.length; i++) {
            out[i] = (byte) encrypted[i];
        }

        return Base64.getEncoder().encodeToString(out);                  // 7. Base64 text
    }

    public static String decrypt(String ciphertext, String key) {
        int [][]a = KeyGenerator.buildKey(key);
        byte []bytes;

        try {
            bytes = Base64.getDecoder().decode(ciphertext);               //Base64 to bytes
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Ciphertext is not valid Base64");
        }

        if (bytes.length == 0 || bytes.length % 4 != 0) {
            throw new IllegalArgumentException("Ciphertext length is invalid");
        }

        int []data = new int[bytes.length];                               //bytes to 0..255
        for (int i = 0; i < bytes.length; i++) {
            data[i] = bytes[i] & 0xFF;
        }

        int []decrypted = processBlocks(data, a);
        byte []original = unpad(decrypted);
        return new String(original, StandardCharsets.UTF_8);
    }
}
