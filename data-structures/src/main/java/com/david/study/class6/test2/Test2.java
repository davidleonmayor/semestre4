package com.david.study.class6.test2;

import com.david.study.class6.utils.MathFunctionalities;
import com.david.study.class6.utils.Tools;

public class Test2 {
    private static MathFunctionalities mathFunctionalities = new MathFunctionalities();

    public static void chafter2() {
        int[] pairs = mathFunctionalities.pairsNumbers(100);
        Tools.printMatrixInLine(pairs);

        int lines = 10;
        Tools.printMatrixMultiline(pairs, lines);
    }
}
