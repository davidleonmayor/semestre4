package com.david.study;

import com.david.study.class6.test1.Test1;
import com.david.study.class6.test2.Test2;
import com.david.study.class6.test3.Test3;
import com.david.study.class6.test4.Test4;
import com.david.study.class6.test5.Test5;
import com.david.study.class6.test6.Test6;
import com.david.study.class6.test7.Test7;
import com.david.study.class6.test8.Test8;
import com.david.study.class6.test9.Test9;
import com.david.study.class6.test10.DataCapture;


public class Main {
    public static void main(String[] args) {
//        Test1.chafter1();
//        Test2.chafter2();
//        Test3.chafter3();
//        Test4.chafter4();
//        Test5.chafter5();
//        Test6.chafter6();
//        Test7.chafter7();
//        Test8.chafter8();
//        Test9.chafter9();

        // 10
        DataCapture app = new DataCapture();
        app.loadMatchesFromFile();
        app.showMenu();
    }
}
