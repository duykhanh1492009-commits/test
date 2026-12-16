import java.util.ArrayList;

public class phuongthuc {
    public ArrayList<sinhvien> sv = new ArrayList<>();

    public ArrayList<sinhvien> getSv() {
        return sv;
    }

    public void them(sinhvien them) {
        sv.add(them);
    }

    public boolean sua(sinhvien sinhvienmoi, String masv) {
        if (sinhvienmoi == null || masv == null || masv.isEmpty()){
            return false;
        }
        if (sinhvienmoi.getMasv() == null || sinhvienmoi.getMasv().isEmpty()
        || sinhvienmoi.getTensv() == null || sinhvienmoi.getTensv().isEmpty()
        || sinhvienmoi.getChuyennganh() == null || sinhvienmoi.getChuyennganh().isEmpty()){
            return false;
        }
        if(sinhvienmoi.getDiemtb() <0 || sinhvienmoi.getDiemtb() >10){
            return false;
        }
        for(int i = 0 ; i < sv.size(); i ++ ){
            if (masv.equals(sv.get(i).getMasv())){
                sv.set(i, sinhvienmoi);
                return true;
            }
        }
        return false;
    }
}
