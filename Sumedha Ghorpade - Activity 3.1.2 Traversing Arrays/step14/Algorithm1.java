public class Algorithm1 {
    public static void main(String[] args)
    {    
        int[] goals = {1, 2, 0, 3, 2, 4, 2, 1, 0, 2, 0, 1, 3, 2};
        
        for (int p = 0; p < goals.length; p++)
        {
            if (goals[p] == 0)
            {
                System.out.println("Previous game had no goals!");
            }
        }
    }
}
