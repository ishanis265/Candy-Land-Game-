package org.example;
import java.util.Random;


public class Card 
{
    private String identity; 
    private int number; 
    private boolean isSpecial; 

    public Card()
    {
        identity = "\uD83C\uDF61";
        number = 1; 
        isSpecial = false; 
    }

    public void shuffle()
    {
        int specialChar = (int) (Math.random() * 16);
        int specificCard = (int) (Math.random() * 4); 
        if (specialChar == 0)
        {
            isSpecial = true; 
            if (specificCard == 0)
            {
                identity = "\uD83C\uDF61";
            }
            else if (specificCard == 1)
            {
                identity = "\uD83C\uDF6B";
            }
            else if (specificCard == 2)
            {
                identity = "\uD83C\uDF66"; 
            }
            else if (specificCard == 3)
            {
                identity = "\uD83C\uDF69";
            }
            number = 0; 
        }
        else 
        {
            isSpecial = false; 
            int numOfSquares = (int) (Math.random() * 2); 
            if (numOfSquares == 0)
            {
                number = 1; 
            }
            else 
            {
                number = 2; 
            }

            int randomColor = (int) (Math.random() * 7); 
            if (randomColor == 0)
            {
                identity = "\u001B[31m R";
            }
            else if (randomColor == 1)
            {
                identity = "\u001B[36m C";
            }
            else if (randomColor == 2)
            {
                identity = "\u001B[35m P"; 
            }
            else if (randomColor == 3)
            {
                identity = "\u001B[33m Y"; 
            }
            else if (randomColor == 4)
            {
                identity = "\u001B[34m B";
            }
            else if (randomColor == 5)
            {
                identity = "\u001B[30m B";
            }
            else if (randomColor == 6)
            {
                identity = "\u001B[32m G"; 
            }
        }
        
    }

    public String getIdentity()
    {
        return identity; 
    }

    public int getNumber()
    {
        return number; 
    }

    public boolean getSpcChar()
    {
        return isSpecial; 
    }

    public void setNumber (int n)
    {
        number = n; 
    }
}