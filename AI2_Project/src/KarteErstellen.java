public class KarteErstellen {

    private Ebenen[][] flaechen;
    private int hoehe;
    private int breite;
    

    public KarteErstellen(int hoehe, int breite){
        this.hoehe=hoehe;
        this.breite=breite;
        flaechen = new Ebenen[hoehe][breite];       //ganze neue Karte erstellen mit höhe*breite

        for(int i=0; i<hoehe;i++){                  //erstellte karte auf Flach setzen als default
            for(int j=0; j<breite; j++){
                setFlaeche(new Flach(), i,j);
            }
        }
    }

    public void setFlaeche(Ebenen flaeche, int x, int y){
        flaeche.setPos(x,y);
        flaechen[x][y]= flaeche;
    }
    public Ebenen getFlaeche(int x, int y){
        return flaechen[x][y];
    }
    public int getHoehe(){
        return hoehe;
    }
    public int getBreite(){
        return breite;
    }


}
