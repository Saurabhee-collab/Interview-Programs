import java.util.HashSet;
import java.util.Set;

public class Sudoku {
    public static void main(String[] args) {
        
        char[][] board =new char[9][9];
        
        boolean isValid=checkValidSudoku(board);
    }

    private static boolean checkValidSudoku(char[][] board) {

        // row check
        for(int row=0;row<9;row++){
            Set<Character> set=new HashSet<>();

            for(int col=0;col<9;col++){
                char value=board[row][col];

                if(value!='.'){
                    if(set.contains(value)){
                        return  false;
                    }
                        set.add(value);
                }
            }
        }

        //column check

        for(int col=0;col<9;col++){
            Set<Character> set=new HashSet<>();

            for(int row=0;row<9;row++){
                char value=board[row][col];

                if(value!='.'){
                    if(set.contains(value)){
                        return false;
                    }
                    set.add(value);
                }
            }
        }

          /* 0 1 2
             1
             2   */

        // boxes 3*3
        for(int boxRow=0;boxRow<9;boxRow+=3){      //0,1,2   3,4,5  6,7,8
            for(int colBox=0;colBox<9;colBox+=3){
                Set<Character> set=new HashSet<>();

                for(int row=boxRow;row<boxRow+3;row++){

                    for(int col=colBox;col<colBox+3;col++){
                        char val=board[row][col];

                        if(val !='c'){
                            if(set.contains(val)){
                                return  false;
                            }
                            set.add(val);
                        }
                    }
                }

            }

        }

        return  true;
    }
}
