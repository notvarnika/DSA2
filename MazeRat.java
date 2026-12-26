public class MazeRat {
    void mazePath(int curRow, int curCol, int endRow, int endCol, String movement){
        if(curRow==endRow &&  curCol==endCol){
            System.out.print(movement);return;
        }
        if(curRow>endRow||curCol>endCol){
            return;
        }
        mazePath(curRow+1, curCol, endRow, endCol, movement+"H");
        mazePath(curRow, curCol+1, endRow, endCol, movement+"V");
    }
    static void main(String[] args) {
    MazeRat m = new MazeRat();
    m.mazePath(0,0,2,2," ");
    }

}
