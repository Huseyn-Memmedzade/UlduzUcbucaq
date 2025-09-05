package yenipabka;

public class UlduzUcbucaq {

    public static void main(String[] args) {
        // Bu dövrə sətirlər üzrə dövr edir (5 sətir üçün)
        for (int i = 1; i <= 5; i++) {

            // Bu dövrə hər sətrdə çap olunacaq ulduzların sayı üçün işləyir.
            // Sayı xarici dövrənin cari dəyərinə (i) bərabərdir.
            for (int j = 1; j <= i; j++) {
                System.out.print("*"); // Ulduzu çap edir, yeni sətrə keçmir
            }

            // Bir sətirdəki ulduzlar çap edildikdən sonra yeni sətrə keçir
            System.out.println();

        }
    }
}

