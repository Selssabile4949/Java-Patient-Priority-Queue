import java.util.PriorityQueue;
import java.util.Comparator;

public class Main {

    static class Hasta {
        private int hastaID;
        private int yas;
        private String cinsiyet;
        private int oncelik;

        public Hasta(int hastaID, int yas, String cinsiyet, int oncelik) {
            this.hastaID = hastaID;
            this.yas = yas;
            this.cinsiyet = cinsiyet;
            this.oncelik = oncelik;
        }

        public int getHastaID() { return hastaID; }
        public int getYas() { return yas; }
        public String getCinsiyet() { return cinsiyet; }
        public int getOncelik() { return oncelik; }

        @Override
        public String toString() {
            return "Hasta ID: " + hastaID +
                    ", Yas: " + yas +
                    ", Cinsiyet: " + cinsiyet +
                    ", Oncelik: " + oncelik;
        }
    }

    public static void main(String[] args) {

        PriorityQueue<Hasta> pq = new PriorityQueue<>(new Comparator<Hasta>() {
            @Override
            public int compare(Hasta h1, Hasta h2) {

                // 1. Öncelik (küçük olan önce)
                if (h1.getOncelik() != h2.getOncelik()) {
                    return Integer.compare(h1.getOncelik(), h2.getOncelik());
                }

                // 2. Yaş (büyük olan önce)
                if (h1.getYas() != h2.getYas()) {
                    return Integer.compare(h2.getYas(), h1.getYas());
                }

                // 3. Cinsiyet (Kadın önce)
                if (!h1.getCinsiyet().equals(h2.getCinsiyet())) {
                    if (h1.getCinsiyet().equalsIgnoreCase("Kadın")) return -1;
                    else return 1;
                }

                return 0;
            }
        });

        pq.add(new Hasta(101, 25, "Erkek", 2));
        pq.add(new Hasta(102, 30, "Kadın", 1));
        pq.add(new Hasta(103, 40, "Erkek", 1));
        pq.add(new Hasta(104, 28, "Kadın", 3));
        pq.add(new Hasta(105, 28, "Kadın", 1));

        System.out.println("Muayene sırası:");

        while (!pq.isEmpty()) {
            System.out.println(pq.poll());
        }
    }
}