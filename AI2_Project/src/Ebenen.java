
public abstract class Ebenen implements EbenenSetting {

    protected String name;        //Name der Ebene (GEBIRGE,FLACH,WALD,WASSER,GEBÄUDE
    protected int x;            //x,y Koordinate wo man die ebene setzt
    protected int y;
    protected int time;                   //Zeit zum Durchqueren der Ebene
    protected boolean begehbar;         //Ebene begehbar?

    public Ebenen(String name, int time, boolean begehbar){
        this.name=name;
        this.time=time;
        this.begehbar= begehbar;

    }

    @Override
    public int[] getPos(){
        return new int[]{x,y};
    }
    @Override
    public int getTime(){
        return time;
    }
    @Override
    public boolean isBegehbar(){
        return begehbar;
    }
    @Override
    public void setPos(int x, int y){
        this.x=x;
        this.y=y;
    }

    public String getName(){
        return name;
    }
}
