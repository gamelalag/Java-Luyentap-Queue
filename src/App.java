import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class App {
    public static void main(String[] args) {
        List<Demerging.Nhansu> danhsach = new ArrayList<>();
        danhsach.add(new Demerging.Nhansu("Nguyen van a","Nam","01/01/1990"));
        danhsach.add(new Demerging.Nhansu("Nguyen van b","Nu","01/01/1989"));
        danhsach.add(new Demerging.Nhansu("Nguyen van c","Nam","01/01/1978"));

        Queue<Demerging.Nhansu> nam = new LinkedList<>() ;
        Queue<Demerging.Nhansu> nu = new LinkedList<>() ;
        
        for(Demerging.Nhansu ns:danhsach){
            if (ns.gioiTinh.equals("Nam")) nam.add(ns);
            else nu.add(ns);
        }

        while (!nu.isEmpty()) {
            System.out.println(nu.poll());
        }
        while (!nam.isEmpty()) {
            System.out.println(nam.poll());
        }
    }
}
