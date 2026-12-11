package com.aafia;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        IO.println(String.format("Hello and welcome!"));

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            IO.println("i = " + i);
        }

        // 2x2 identity → true
        System.out.println(MatrixUtils.isIdentity(new int[][]{{1,0},{0,1}}));

// 4x4 identity → true
        System.out.println(MatrixUtils.isIdentity(new int[][]{
                {1,0,0,0},
                {0,1,0,0},
                {0,0,1,0},
                {0,0,0,1}}));

// Wrong diagonal → false
        System.out.println(MatrixUtils.isIdentity(new int[][]{{1,0},{0,2}}));

// Extra number → false
        System.out.println(MatrixUtils.isIdentity(new int[][]{{1,1},{0,1}}));

// All zeros → false
        System.out.println(MatrixUtils.isIdentity(new int[][]{{0,0},{0,0}}));

// Not square → false
        System.out.println(MatrixUtils.isIdentity(new int[][]{{1,0,0},{0,1,0}}));

// Your key check → true
        int[][] key = {{2,255},{3,254}};
        System.out.println(MatrixUtils.isIdentity(MatrixUtils.multiply(key, key)));



    }
}
