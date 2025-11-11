public class Algorithm2 {
    public static void main(String[] args)
    {    
        int[] goals = {1, 2, 0, 3, 2, 4, 2, 1, 0, 2, 0, 1, 3, 2};
        
        int sum = 0;
        for (int n = 0; n < goals.length; n++)
        {
            sum += goals[n];
        }
        System.out.println("All goals: " + sum);
    }
}
