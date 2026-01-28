package PM_2026_1_23;

import java.io.*;
import java.util.*;

public class Main {
    public static boolean isPerfect(int n){
        if (n<=1) return false;
        int sum=0;
        for (int i=1; i<n; i++){
            if (n%i==0) sum+=i;
        }
        return sum==n;
    }
    public static void main(String[] args){
        File in = new File("input.txt");
        File out = new File("output.txt");
        Scanner sc = null;
        PrintWriter pw = null;
        try {
            sc = new Scanner (in);
            pw = new PrintWriter(out);
            while (sc.hasNextLine()){
                int x = Integer.parseInt(sc.nextLine());
                if (isPerfect(x)) pw.print(x +", ");
            }
        }
        catch (Exception e){
        }
        finally{
            if (sc != null) sc.close();
            if (pw != null) pw.close();
        }
    }
}
