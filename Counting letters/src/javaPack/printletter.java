package javaPack;

public class printletter
{
    public printletter(char letter, int n)
    {
        int count = 0;

        while (count < n)
        {
            System.out.print(letter);
            count++;
        }

        System.out.println();
    }
}