public abstract class Hindernisse implements MapSetting{

    protected int[][] pos;
    protected int time;
    protected boolean begehbar = true;
    public Hindernisse(int[][]pos, int time, boolean begehbar ){

        this.pos = pos;
        this.time= time;
        this.begehbar= begehbar;
    }

    public int getTime(){
        return time;
    }
    public boolean isBegehbar(){
        return begehbar;
    }
    public int[][] getPos(){
        return pos;
    }
}
