package step13;

import java.util.Arrays;

public class Algorithm2 {
    public static void main(String[] args)
    {    
        String[] misc = {"A", "B", "C", "D", "E", "F"};

        int n = 0;
        while (n < misc.length-1)
        {
            String tmp = misc[n];
            misc[n] = misc[n+1];
            misc[n+1] = tmp;
            n += 2;
            System.out.println(tmp);
            System.out.println(n);
            System.out.println(Arrays.toString(misc));
            System.out.println();
        }
    }
}