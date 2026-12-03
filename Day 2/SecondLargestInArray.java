class SecondLargestInArray
{
	public static void main(String[] args)
	{
		int a[] = {20, 10, 20, 30, 50, 40};
		int largest = a[0];
        	int second = a[0];
       		for(int i=1;i<a.length;i++)
       		{
           		if(a[i] > largest)
           		{
				second = largest;
               			largest = a[i];
            		}
           	else if(a[i] > second && a[i] < largest)
            	{
                	second = a[i];
            	}
       	}
        System.out.println("Largest element: " + largest);
        System.out.println("Second largest element: " + second);
    }
}