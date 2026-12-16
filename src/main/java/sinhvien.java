public class sinhvien {
    private String masv ;
    private String tensv;
    private int tuoi ;
    private float diemtb ;
    private int hocky ;
    private String chuyennganh;

    public sinhvien() {

    }

    public String getMasv() {
        return masv;
    }

    public void setMasv(String masv) {
        this.masv = masv;
    }

    public String getTensv() {
        return tensv;
    }

    public void setTensv(String tensv) {
        this.tensv = tensv;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }

    public float getDiemtb() {
        return diemtb;
    }

    public void setDiemtb(float diemtb) {
        this.diemtb = diemtb;
    }

    public int getHocky() {
        return hocky;
    }

    public void setHocky(int hocky) {
        this.hocky = hocky;
    }

    public String getChuyennganh() {
        return chuyennganh;
    }

    public void setChuyennganh(String chuyennganh) {
        this.chuyennganh = chuyennganh;
    }

    public sinhvien(String masv, String tensv, int tuoi, float diemtb, int hocky, String chuyennganh) {
        this.masv = masv;
        this.tensv = tensv;
        this.tuoi = tuoi;
        this.diemtb = diemtb;
        this.hocky = hocky;
        this.chuyennganh = chuyennganh;
    }
}
