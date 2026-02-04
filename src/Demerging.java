
public class Demerging {
    static class Nhansu{
        String hoten;
        String gioiTinh;
        String ngaysinh;
        public Nhansu(){
        }
        public Nhansu(String hoten, String gioiTinh, String ngaysinh){
            this.gioiTinh = gioiTinh;
            this.hoten = hoten;
            this.ngaysinh = ngaysinh;
        }
        @Override
        public String toString(){
            return hoten+" "+gioiTinh+" "+ngaysinh;
    }
}
}
