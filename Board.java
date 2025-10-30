package org.example;

public class Board 
{
    public String [][] gameBoard = new String[10][8]; 

    public Board ()
    {
        for(int i = 0;i < 80;i++) 
        {
            if (i == 27)
            {
                gameBoard[i / 8][i % 8] = "\uD83C\uDF61";  
            }
            else if (i == 38)
            {
                gameBoard[i / 8][i % 8] = "\uD83C\uDF6B";
            }
            else if (i == 66)
            {
                gameBoard[i / 8][i % 8] = "\uD83C\uDF66";
            }
            else if (i == 9)
            {
                gameBoard[i / 8][i % 8] = "\uD83C\uDF69";
            }
            
            else 
            {
                if ((i % 7) == 0)
                {
                    gameBoard[i / 8][i % 8] = "\u001B[31m R"; 
                }
                if ((i % 7) == 1)
                {
                    gameBoard[i / 8][i % 8] = "\u001B[36m C"; 
                }
                if (i % 7 == 2)
                {
                    gameBoard[i / 8][i % 8] = "\u001B[35m P"; 
                }
                if (i % 7 == 3)
                {
                    gameBoard[i / 8][i % 8] = "\u001B[33m Y"; 
                }
                if (i % 7 == 4)
                {
                    gameBoard[i / 8][i % 8] = "\u001B[34m B"; 
                }
                if (i % 7 == 5)
                {
                    gameBoard[i / 8][i % 8] = "\u001B[30m B"; 
                }
                if (i % 7 == 6)
                {
                    gameBoard[i / 8][i % 8] = "\u001B[32m G"; 
                }
            }
        }
    }

    public void printBoard()
    {
        for (int i = 0; i < 10; i ++)
        {
            for (int j = 0; j < 8; j++)
            {
                System.out.print(gameBoard[i][j]); 
            }
            System.out.println(); 
        }
    }

    public void resetBoard()
    {
        for(int i = 0;i < 80;i++) 
        {
            if (i == 27)
            {
                gameBoard[i / 8][i % 8] = "\uD83C\uDF61";  
            }
            else if (i == 38)
            {
                gameBoard[i / 8][i % 8] = "\uD83C\uDF6B";
            }
            else if (i == 66)
            {
                gameBoard[i / 8][i % 8] = "\uD83C\uDF66";
            }
            else if (i == 9)
            {
                gameBoard[i / 8][i % 8] = "\uD83C\uDF69";
            }
            
            else 
            {
                if ((i % 7) == 0)
                {
                    gameBoard[i / 8][i % 8] = "\u001B[31m R"; 
                }
                if ((i % 7) == 1)
                {
                    gameBoard[i / 8][i % 8] = "\u001B[36m C"; 
                }
                if (i % 7 == 2)
                {
                    gameBoard[i / 8][i % 8] = "\u001B[35m P"; 
                }
                if (i % 7 == 3)
                {
                    gameBoard[i / 8][i % 8] = "\u001B[33m Y"; 
                }
                if (i % 7 == 4)
                {
                    gameBoard[i / 8][i % 8] = "\u001B[34m B"; 
                }
                if (i % 7 == 5)
                {
                    gameBoard[i / 8][i % 8] = "\u001B[30m B"; 
                }
                if (i % 7 == 6)
                {
                    gameBoard[i / 8][i % 8] = "\u001B[32m G"; 
                }
            }
        }
    }

}
