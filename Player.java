package org.example;

public class Player 
{
    private int xPos; 
    private int yPos;  
    private String name; 

    public Player (String n)
    {
        xPos = 0; 
        yPos = 0; 
        name = n; 
    }

    public String getName()
    {
        return name; 
    }
 
    public void move(Card c, Board b)
    {
        if (c.getSpcChar())
        {
            if (c.getIdentity() == "\uD83C\uDF61")
            {
                 xPos = 3; 
                 yPos = 3; 
            }
            if (c.getIdentity() == "\uD83C\uDF6B") 
            {
                xPos = 4; 
                yPos = 6; 
            }
            if (c.getIdentity() == "\uD83C\uDF66") 
            {
                xPos = 8; 
                yPos = 2; 
            }
            if (c.getIdentity() == "\uD83C\uDF69") 
            {
                xPos = 1; 
                yPos = 1; 
            }
        }
        else 
        {
            int numOfSpaces = c.getNumber();
            String tempIdentity = c.getIdentity(); 
            int tracker = 0; 
            
            while (tracker < numOfSpaces)
            {
                if (xPos > 9)
                {
                    xPos = 9; 
                    yPos = 7;  
                    break; 
                }
                if (b.gameBoard[xPos][yPos] == tempIdentity)
                {
                    tracker++; 

                    if (tracker != numOfSpaces)
                    {
                        if (yPos == 7)
                        {
                            xPos++; 
                            yPos = 0; 
                        }
                        else 
                        {
                            yPos++; 
                        }
                    }
                }
                else 
                {
                    if (yPos == 7)
                    {
                        xPos++; 
                        yPos = 0; 
                    }
                    else 
                    {
                        yPos++; 
                    }
                }
            }
        }
    }

    public int getXPos()
    {
        return xPos; 
    }

    public int getYPos()
    {
        return yPos; 
    }

    public void setXPos(int x)
    {
        xPos = x; 
    }
    public void setYPos(int y)
    {
        yPos = y; 
    }
}