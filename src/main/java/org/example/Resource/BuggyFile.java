package org.example.Resource;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class BuggyFile {

    public void method0() {

    }

    public void method1_1() {
        int x = 3;
        try {
            x = x + 1;
        } catch (Exception e) {

        }
    }



    public void method3() {
        if (true) {

        }
        int x = 4;
        if (x < 3) {
            x = x + 1;
        }
    }




    public void method5() {
        String s1 = "test";
        String s2 = "test";
        boolean equal = (s1 == s2);
    }

    public void method6_1() {
        try {
            FileReader fileReader = new FileReader("file.txt");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    public void method7_1() {
        int x = 10;
        x = x / 0;
    }

    public int method7_0() {
        int x = 10;
        x = x / 0;
        return x;
    }

    public void method7_2() {
        int x = 10;
        int y = 0;
        x = x / y;
    }

    public void testMethod() {
        int a = 5;
        int b = a + 1;
        int c = b * 2;
        int d = 10;
        System.out.println(b);
        int e = 20;
    }

    // Added the following 2 methods to test my custom security related detectors/rules
    public void method8(){
        String password = "password";
        password = "newPass";
    }

    public void method9(){
        try {
            MessageDigest md1 = MessageDigest.getInstance("MD5");
            MessageDigest md2 = MessageDigest.getInstance("SHA-1");
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
    }
}
