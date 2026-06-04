
public class Nguoi {
    private  int tuoi;
    private  int namKinhNghiem;
    private boolean diLamChua;

    public int getTuoi() {
        return tuoi;
    }

    public int getNamKinhNghiem() {
        return namKinhNghiem;
    }

    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }

    public void setNamKinhNghiem(int namKinhNghiem) {
        this.namKinhNghiem = namKinhNghiem;
    }

    public Nguoi(int tuoi, int namKinhNghiem) {
        this.tuoi = tuoi;
        this.namKinhNghiem = namKinhNghiem;
    }

    public  int tinhNamLamViec(){
        return tuoi+ namKinhNghiem;
    }
    public boolean daDiLamChua(){
        if (namKinhNghiem== 0){
            return false;
        }
        else{
            return true;
        }
    }

}
