package com.src;

public class testing {
    public static void main(String[] args) {
        ShuntingYard.strList.clear();
        Shuntingyard syTest = new ShuntingYard();

        String pf = sy.infixToPostfix("");
        System.out.println(pf);
        //System.out.println(sy.evaluatePostfix(pf));
    }
}