class Power
{       
    Power()
    {
        System.out.print("X");
        for(int i = 2; i <= 10; i++)
        {
            System.out.print(", X" + i);
        }
    }
    public static void main(String args[])
    {
        Power obj = new Power();
    }
}