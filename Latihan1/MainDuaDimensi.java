public class MainDuaDimensi {
    public static void main(String[] args) {
        bidangDuaDimensi lingkaran = new Lingkaran("Lingkaran A", 7);
        bidangDuaDimensi bujurSangkar = new BujurSangkar("Bujur Sangkar B", 5);

        System.out.println(lingkaran.info() + "\nLuas: " + lingkaran.hitungLuas() + "\n");
        System.out.println(bujurSangkar.info() + "\nLuas: " + bujurSangkar.hitungLuas());
    }
}
