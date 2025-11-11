package step12;

import java.util.Arrays;

public class Algorithm1
{
    public static void main(String[] args)
    {    
        String[] misc = {"A", "B", "C", "D", "E", "F"};
        
        for (int i = 0; i < misc.length-1; i++) {
            String tmp = misc[i];
            misc[i] = misc[i+1];
            misc[i+1] = tmp;
            System.out.println(tmp);
            System.out.println(i);
            System.out.println(Arrays.toString(misc));
            System.out.println();
        }
    }
}