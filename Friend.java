//Driver Class
public class Friend {
    // property class
    String nama1;
    int usia1;
    String cita1;
    String hobi1;

    // Constructor
    public Friend(String n, int u, String c, String h) {
        nama1 = n;
        usia1 = u;
        cita1 = c;
        hobi1 = h;
    }

    // method untuk menampilkan data
    public void print() {
        System.out.println(nama1);
        System.out.println("Usia = " + usia1);
        System.out.println(cita1);
        System.out.println(hobi1);
    }
}
