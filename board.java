import java.util.Scanner;

class Board{
    private boolean[][] grid;
    private int[][] rowNums;
    private int[][] colNums;
    final int MAXPIXELCOUNT = 99;
    private boolean showKey;
    public Board(boolean[][] grid){
        this.grid = grid;
        this.rowNums = Board.makeRowNums(grid);
        this.colNums = Board.makeColNums(grid);
        showKey = false;
    }
    
    public static int[][] makeRowNums(boolean[][] g){
        int[][] ans =  new int[g.length][(g.length + 1) / 2];

        //set all values to 0 REDUNDANT CURRENTLY
        /*for (int i = 0; i < g.length; i++){
            for (int j = 0; j < g[0].length; j++){
                ans[i][j] = 0;
            }
        }*/
        int count;
        int rowNumInd;
        //going to each row
        for (int i = 0; i < g.length; i++){
            //Sets num of succesive true's to 0
            count = 0;
            //Puts the pointer index at the last column of the row
            rowNumInd = ans[0].length - 1;
            //Loop through columns in each row backwards
            for (int j = g[0].length - 1; j >= 0; j--){
                //counts succesive true values
                if (g[i][j]){
                    count ++;
                }
                //if succesive true values stopped add number of true values to end of list
                else if (count > 0){
                    ans[i][rowNumInd] = count;
                    //move index one to the left
                    rowNumInd --;
                    //reset count
                    count = 0;
                }
                //checks for edge case where leftmost value is true
                if (j == 0 && g[i][j]){
                    ans[i][rowNumInd] = count;
                }
            }
        }
        return ans;
    }

    public static int[][] makeColNums(boolean[][] g){
        int[][] ans =  new int[(g[0].length + 1) / 2][g[0].length];
        
        //set all values to 0 REDUNDANT CURRENTLY edided it
        /*for (int i = 0; i < g.length; i++){
            for (int j = 0; j < g[0].length; j++){
                ans[i][j] = 0;
            }
        }*/
        int count;
        int colNumInd;
        //going to each col
        for (int i = 0; i < g[0].length; i++){
            //Sets num of succesive true's to 0
            count = 0;
            //Puts the pointer index at the last row of the column
            colNumInd = ans.length - 1;
            //Loop through rows in each col backwards
            for (int j = g.length - 1; j >= 0; j--){
                //counts succesive true values
                if (g[j][i]){//G.I. joe
                    count ++;
                }
                //if succesive true values stopped add number of true values to end of list
                else if (count > 0){
                    ans[colNumInd][i] = count;
                    //move index one to the left
                    colNumInd --;
                    //reset count
                    count = 0;
                }
                //checks for edge case where leftmost value is true
                if (j == 0 && g[j][i]){
                    
                   ans[colNumInd][i] = count;
                }
            }
        }
        return ans;
        
    }



    public String toString(){
        String returnVal = "";
        for (int i = 0; i < grid.length; i++){
            if(i == 0){
                for(int x = 0; x < colNums.length; x++){
                    for(int rowsBuffer = 0; rowsBuffer < rowNums[0].length; rowsBuffer++){
                        returnVal += "   ";
                    }
                    for(int k = 0; k < colNums[0].length; k++){
                        if(colNums[x][k] < MAXPIXELCOUNT && colNums[x][k] > 9){
                            returnVal += colNums[x][k] + " ";
                        }else if (colNums[x][k] < MAXPIXELCOUNT && (colNums[x][k] > 0 || (x == colNums.length - 1))){
                            returnVal += " " + colNums[x][k] + " ";
                        }else{
                            returnVal += "   ";
                        }
                    }
                    if(x != colNums.length - 1){
                        returnVal += "\n";
                    }
                }
                returnVal += "\n";
            }
            for(int y = 0; y < rowNums[i].length; y++){
                if(rowNums[i][y] < MAXPIXELCOUNT && rowNums[i][y] > 9){
                    returnVal += rowNums[i][y] + " ";
                }else if (rowNums[i][y] < MAXPIXELCOUNT && (rowNums[i][y] > 0 || (y == rowNums[0].length - 1))){
                    returnVal += " " + rowNums[i][y] + " ";
                }else{
                    returnVal += "   ";
                }
            }
            for (int j = 0; j<grid[0].length; j++){
                if (grid[i][j] && showKey){
                    returnVal += "[*]";
                }
                else{
                    returnVal += "[ ]";
                }
            }
            
            returnVal += "\n";
        }
        showKey = !showKey;
        return returnVal;
    }

    
    public static Board makeRandBoard(int size){
        boolean[][] newGrid = new boolean[size][size];
        //Making a board with random pixels
        for (int i = 0; i < size; i++){
            for (int j = 0; j < size; j++){
                newGrid[i][j] = (int)(Math.random() * 2) % 2 == 0;
            }
        }
        // Checking row and col
        Board returnVal = new Board(newGrid);
        return returnVal;
    }

}

class Nonagram{
    public static void main(String[] args){
        Scanner user = new Scanner(System.in);
        System.out.println("What size board do you want? (1 - 99): ");
        int size = user.nextInt();
        String trash1 = user.nextLine();
        Board game2 = Board.makeRandBoard(size);
        System.out.println(game2);
        System.out.println("Press enter to reveal the answer.");
        String trash = user.nextLine();
        System.out.println(game2);

    }

    
}

