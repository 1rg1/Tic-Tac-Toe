
Scanner sc= new Scanner (System.in);
char [][] game;
String turn;

void main(){
    String choice;
do {resetBoard();
    playGame();
    System.out.println("Would you like to play again? (y/n) ");
    choice= sc.next();
}while (choice.equalsIgnoreCase("y"));
}
 // Method 1
void playGame() {
    System.out.printf("%45s%n", "Welcome to the Tic Tac Toe Arena");
    System.out.printf("%34s%n", "Start play!");
    displayBoard();
        while (!isBoardFull()) {
            System.out.println("Please enter a position : ");
            try {
                int position = sc.nextInt();
                if (position > 9 || position < 1)
                    throw new IllegalArgumentException("Invalid input");
                turn = "user";
                if (isValidPosition(position)) {
                    if (checkWinner('X')) {
                        displayBoard();
                        System.out.println("Congratulations! You win!");
                        return;
                    }
                    if (isBoardFull()) {
                        displayBoard();
                        System.out.println("It is a draw!");
                        return;
                    }
                    computerMove();
                    if (checkWinner('O')) {
                        displayBoard();
                        System.out.println("You Lost! Better luck next time.");
                        return;
                    }
                    displayBoard();
                } else {
                    System.out.println("The position ia already taken, Please choose another one.");
                    continue;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input");
                sc.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
}

// Method 2
public void displayBoard(){
for(int i=0; i<game.length ;i++) {
        System.out.printf("%7s"," ");
      //  System.out.print("    ");
        for (int j = 0; j < game[i].length; j++) {
             System.out.printf("%7c",game[i][j]);
           // System.out.print(" "+game[i][j]+" ");
        }
        System.out.println("  ");
    }
    System.out.println();
}

// Method 3
public boolean isValidPosition(int position){
    int row= (position-1)/3;
    int column= (position-1)%3;
    if (game[row][column]!='X' && game[row][column]!='O') {
        updateBoard(row,column);
        return true;
    }
return false;}

// Method 4
public void updateBoard(int row,int column){
    if (turn.equals("user"))
        game[row][column]='X';
    else
        game[row][column]='O';
}

// Method 5
public void computerMove() {
    Random r = new Random();
    turn = "computer";
    while (true) {
        int position = r.nextInt(9) + 1;
        if (isValidPosition(position)) {
            break;
        }
    }
}

// Method 6
public boolean checkWinner(char symbol) {
    for (int i = 0; i < 3; i++){
        if ((game[i][0] == symbol
          && game[i][1] == symbol
          && game[i][2] == symbol)

          || (game[0][i] == symbol
          &&  game[1][i] == symbol
          &&  game[2][i] == symbol)) {
            return true;
        }
    }
     if ((game[2][0]==symbol
      &&  game[1][1]==symbol
      &&  game[0][2]==symbol)

      || (game[0][0]==symbol
      &&  game[1][1]==symbol
      &&  game[2][2]==symbol)){
        return true;
     }
    return false;}

// Method 7
public boolean isBoardFull(){
    int count=0;
    for(int i=0; i<game.length ;i++) {
        for (int j = 0; j < game[i].length; j++) {
            if (game[i][j] == 'X' || game[i][j] == 'O') {
                count++;
            }
        }
    }
return count == 9;}

// Method 8
public void resetBoard(){
    game= new char[][]{{'1', '2', '3'}, {'4', '5', '6'}, {'7', '8', '9'}};
}