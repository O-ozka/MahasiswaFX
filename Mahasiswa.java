import java.util.Date;

public class Mahasiswa {
    private String nama;
    private String nim;
    private String jurusan;
    private int umur; 
    private Date tglLahir; // menambahkan atribut tanggal lahir 
    private String[] skills; // menambahkan atribut skill


    public Mahasiswa(String nama, String nim, String jurusan, int umur, Date tglLahir, String[] skills) {
        setNama(nama);
        setNim(nim);
        setJurusan(jurusan);
        setUmur(umur);
        setTglLahir(tglLahir);
        setSkills(skills);
    }

    // Constructor pendek khusus untuk GUI
    public Mahasiswa(String nama, String nim, String jurusan) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
    }


    // getter Nama
    public String getNama() {
        return nama;
    }
    // Setter Nama
    public void setNama(String nama) {
        if (nama != null && nama.matches("[a-zA-Z ]+")) {
            this.nama = nama;
        } else {
            System.out.println("Error: Nama hanya boleh berisi huruf dan spasi!");
        }
    }
    // getter NIM
    public String getNim(){
        return nim;
    }
    // Setter NIM 
    public void setNim(String nim) {
        if (nim != null && nim.matches("\\d+") && nim.length() == 10) {
            this.nim = nim;
        } else {
            System.out.println("Error: NIM harus berupa angka dan 10 digit");
        }
    }
    // getter dan setter Jurusan
    public String getJurusan() {
        return jurusan;
    }
    // Setter Jurusan
    public void setJurusan(String jurusan){
        if (jurusan != null && jurusan.length() >= 3 && jurusan.matches("[a-zA-Z ]+")&& !jurusan.trim().isEmpty()) {
            this.jurusan = jurusan;
        } else {
            System.out.println("Error: Jurusan tidak boleh kosong, harus terdiri dari huruf dan minimal 3 karakter!");
        }
    }

    // getter dan setter umur
    public int getUmur() {
        return umur;
    }

    public void setUmur(int umur) {
        if (umur > 0) {
            this.umur = umur;
        } else {
            System.out.println("Error: umur harus lebih dari 0!");
        }
    }

    // getter dan setter tanggal lahir 
    public Date getTglLahir() {
        return (tglLahir != null ) ? new Date(tglLahir.getTime()) : null;
    }

    public void setTglLahir(Date tglLahir) {
        if (tglLahir != null) {
            this.tglLahir = new Date(tglLahir.getTime());
        } else {
            System.out.println("Error: Tanggal lahir tidak boleh null");
        }
    }

    // getter dan setter skills
    public String[] getSkills() {
        return (skills != null) ? skills.clone() : null;
    }

    public void setSkills(String[] skills) {
        if (skills != null && skills.length > 0) {
            this.skills = skills.clone();            
        } else {
            System.out.println("Error: Skills tidak boleh kosong!");
        }
    }

    public void tampilkanInfo() {
        System.out.println("\n=== Data Mahasiswa ===");
        System.out.println("Nama        : " + nama);
        System.out.println("NIM         : " + nim);
        System.out.println("Jurusan     : " + jurusan);
        System.out.println("Umur        : " + umur);
        System.out.println("Tanggal Lahir: " + tglLahir);
        System.out.print("Skills      : ");
        if (skills != null) {
            for (String s : skills) {
                System.out.print(s + " ");
            }
        }
        System.out.println();
    }
}
