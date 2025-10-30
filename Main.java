package org.example; //DO NOT DELETE

//IMPORT STATEMENTS

import java.util.Scanner;

//CLASS 
public class Main { 

//main METHOD

    public static void main(String[] args) {

        boolean win = false; 
        Board originalGameBoard = new Board(); 
        Scanner inputScanner = new Scanner(System.in);
        System.out.println("Please put in your name. Make sure to press enter: "); 
        String player1Name = inputScanner.nextLine();

        Player player1 = new Player(player1Name); 
        //COMPUTER PLAYER CONCEPT 
        //player object is created, but it's the computer, not a human player 
        Player player2 = new Player("Computer"); 

            //COMPUTER PLAYER DIFFICULTY 
            //This is where the player has the choice to choose their difficulty level 
            

        System.out.println("Hi " + player1.getName() + "! Today you will play candy land against the computer."); 
        System.out.println("Here are instructions on how to play: "); 
        System.out.println("Now that you've entered your name, you are almost ready to start playing."); 
        System.out.println("First, you will pick the difficulty level."); 
        System.out.println("It'll be your turn to play first."); 
        System.out.println("This means that you will select your card from the deck before the computer."); 
        System.out.println("you don't have to click on anything yourself, your card will be generated for you."); 
        System.out.println("Your card will either have a special character (like a donut, ice cream, popsicle, or chocolate) or it will have sqaures of certain colors."); 
        System.out.println("If your card has one square of a certain color, then your token will move ahead to the next spot with that color "); 
        System.out.println("If your card has two squares of the same color, however, then your token will move to the second space with the matching color"); 
        System.out.println("If you have a special character, then your token will move to the spot with the special character."); 
        System.out.println("With a special character, it's possible that your token moves behind because it's moving to the spot with the character, regardless of the position."); 
        System.out.println("After your turn, the computer will have its turn"); 
        System.out.println("If you chose the easy difficulty level, then the computer's card will either have a special character or one square, not two."); 
        System.out.println("If you chose the hard difficulty level, then the computer's card can have 2 squares (no restrictions)"); 
        System.out.println("The card will be generated automatically. You don't have to do anything"); 
        System.out.println("After the computer moves, you have the choice to continue playing"); 
        System.out.println("Enter 'y' if you want to continue. Otherwise, enter 'n'"); 
        System.out.println("If you choose to continue, then it'll be your turn again and a card will be shuffled. Then, the computer will have its turn."); 
        System.out.println("If you enter 'n', then you will have the option to replay."); 
        System.out.println("If you enter 'y' for the replay, everything will start all over again, with you and the computer at the beginning of the board."); 
        System.out.println("If you enter 'n' then the game will exit. "); 
        System.out.println("Whoever reaches the end first wins. After someone wins, you will have the choice to replay. The results of your input are above."); 


        System.out.println("This is how the game board looks like: "); 
        originalGameBoard.printBoard();
        Board updatedGameBoard = new Board(); 
        Card cardDeck = new Card(); 
        boolean Continue = true; 
        
        System.out.println(); 
        boolean playNextRound = true; 

        
        while (playNextRound == true)
        {
            String winner = " "; 
            String difficulty = "p"; 
            while (!(difficulty.equals("easy") || (difficulty.equals("hard"))))
            {
                System.out.println(player1.getName() + ", please enter 'easy' if you want to play the easy verion of the game. Otherwise, enter 'hard'");
                difficulty = inputScanner.nextLine();
                if (difficulty.equals("easy"))
                {
                    difficulty = "easy"; 
                }
                else if (difficulty.equals("hard"))
                {
                    difficulty = "hard";  
                }
                else 
                {
                    System.out.println("Please enter a valid input. Enter 'easy' or 'hard'"); 
                }
            }

            player1.setXPos(0); 
            player1.setYPos(0); 
            player2.setXPos(0); 
            player2.setYPos(0); 

            while (win == false && Continue == true )
            {
                cardDeck.shuffle(); 
                System.out.println(player1.getName() + ", you have a " + cardDeck.getIdentity() + " with " + cardDeck.getNumber() + " squares."); 

                player1.move(cardDeck, originalGameBoard);
                System.out.println(); 

                if ((player1.getXPos() == 9 && player1.getYPos() == 7))
                {
                    win = true; 
                    winner = player1.getName(); 
                }

                //COMPUTER PLAYER EXECUTION 
                // This is where the computer player is triggered. The cardDeck.shuffle() is where the computer player selects their card 

                cardDeck.shuffle(); 
                //COMPUTER PLAYER - STRATEGY 
                //This is where the strategy of the computer player changes according to the difficulty level 
                //if the difficulty level is easy, then if the card selected isn't a special card, it's only possible that the card selected has one square, not two
                //this makes it easier for the player to become ahead of the computer 
                //There's some randomness involved as well. For instance, it's only due to chance whether the card the computer selects is a special card or not 
                if (difficulty.equals("easy"))
                {
                    if (cardDeck.getNumber() != 0)
                    {
                        cardDeck.setNumber(1);
                    }
                }
                // if the player chose the hard difficulty level, then that code isn't executed and it's possible for the computer to get a card with 2 squares. 
                // this will make it harder for the user to get to the end before the computer player
                
                //COMPUTER PLAYER EXECUTION 
                //this is where the computer's card characteristics are revealed 
                System.out.println(player2.getName() + ", you have a " + cardDeck.getIdentity() + " with " + cardDeck.getNumber() + " squares."); 

                // COMPUTER PLAYER - MOVES 
                // this is where the computer player moves. This is done without the user input. 

                player2.move(cardDeck, originalGameBoard);
                
                updatedGameBoard.resetBoard(); 
                System.out.println("Your row:  " + player1.getXPos());
                System.out.println("Your column:  " + player1.getYPos());
                System.out.println("Computer's row: " + player2.getXPos());
                System.out.println("Computer's column: " + player2.getYPos());
                
                if (win == false)
                {
                    if ((player2.getXPos() == 9 && player2.getYPos() == 7))
                    {
                        win = true; 
                        winner = player2.getName(); 
                    }
                }
                updatedGameBoard.gameBoard[player1.getXPos()][player1.getYPos()] = "\uD83D\uDE97"; 
                updatedGameBoard.gameBoard[player2.getXPos()][player2.getYPos()] = "\uD83D\uDEA2"; 
                System.out.println(); 
                updatedGameBoard.printBoard(); 
                if ((player1.getXPos() == player2.getXPos()) && (player1.getYPos() == player2.getYPos()))
                {
                    System.out.println(player1.getName() + ", you're tied with the computer!"); 
                }
                
                if (win == true)
                {
                    System.out.println(winner + " won!!!"); 
                }
                
                if (win == false)
                {
                    String choice = "p";   
                    while (!(choice.equals("y") || (choice.equals("n"))))
                    {
                        System.out.println(player1.getName() + ", please enter 'y' if you want to continue, otherwise enter 'n': "); 
                        choice = inputScanner.nextLine();
                        if (choice.equals("y"))
                        {
                            Continue = true; 
                        }
                        else if (choice.equals("n"))
                        {
                            Continue = false; 
                        }
                        else 
                        {
                            System.out.println("Please enter a valid input. Enter 'y' for yes and 'n' for no"); 
                        }
                    }
                }
            }
            
            String choice2 = "p"; 
            while (!(choice2.equals("y") || (choice2.equals("n"))))
            {
                System.out.println("Players, please enter 'y' if you want to replay, otherwise enter 'n': "); 
                choice2 = inputScanner.nextLine();
                if (choice2.equals("y"))
                {
                    playNextRound = true; 
                    win = false; 
                    Continue = true; 
                }
                else if (choice2.equals("n"))
                {
                    playNextRound = false; 
                }
                else 
                {
                    System.out.println("Please enter a valid input. Enter 'y' for yes and 'n' for no"); 
                }
            }
        }
    }       
}





