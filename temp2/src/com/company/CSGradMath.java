package com.company;
/**
 * Created by root on 12/2/21.
 */
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.Node;

public class CSGradMath {

    public int Add(int a, int b){
        int sum = 0;
        sum = a + b;
        for(int i = 0; i< 10; i++){
            if(i < 5){
                sum = sum + 1;
            }
        }
        return sum;
    }

    public boolean booleanMehtod(int k){
        int sum = 0;
        if(k < 10){
            sum = sum + 1;
            return  true;
        }
        else
            return  false;
    }
    public int Subtract(int a, int b){
        int ans = 0;
        ans = a-b;
        ans = ans - 1;
        return ans;
    }
}


/**
 * Created by root on 12/2/21.
 */

