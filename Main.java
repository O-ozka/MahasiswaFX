import java.util.Date;

public class Main {
    public static void main(String[] args) {
        String[] daftarSkill = {"Java", "HTML", "CSS"};
        Date tgl = new Date();

        Mahasiswa m = new Mahasiswa("Sierra", "1020002322", "Informatika");
        m.tampilkanInfo();

        Mahasiswa mhs = new Mahasiswa(
            "Rizka Febriyanti",
            "2310110001",
            "Informatika",
            20,
            tgl,
            daftarSkill
        );

        mhs.tampilkanInfo();
        System.out.println("\n");
        // Tes validasi error
        mhs.setNama("Rizka123");
        mhs.setNim("2310");
        mhs.setJurusan("IT");
        mhs.setUmur(-2);
        mhs.setTglLahir(null);
        mhs.setSkills(new String[]{});
    }
}
