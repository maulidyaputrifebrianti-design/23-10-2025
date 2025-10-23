public class array2pelajaran {
    public static void main(String[] args) {
        String[] pelajaran = {"Matematika", "Bahasa Indonesia", "Bahasa Inggris", "IPA", "IPS", "Seni Budaya", "PJOK"};
        
        System.out.println("Daftar Nama Pelajaran");
        for (int i = 0; i < pelajaran.length; i++) {
            System.out.println(pelajaran[i]);
        }
    }
}
