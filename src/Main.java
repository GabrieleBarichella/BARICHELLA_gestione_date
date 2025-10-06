public class Main {
    public static void main(String[] args) {

        try {
            Date date1 = new Date(1, 1, 2020);   // 1 gennaio 2020
            Date date2 = new Date(1, 3, 2020);   // 1 marzo 2020 (anno bisestile)
            Date date3 = new Date(29, 2, 2020);  // 29 febbraio 2020 (anno bisestile)

            System.out.println("Date create correttamente:");
            System.out.println("date1: " + date1.getDate());
            System.out.println("date2: " + date2.getDate());
            System.out.println("date3: " + date3.getDate());

            int diff1 = date1.differenceInDays(date1, date2);
            int diff2 = date2.differenceInDays(date2, date3);
            int diff3 = date1.differenceInDays(date1, date3);

            System.out.println("\nDifferenze in giorni:");
            System.out.println("date1 -> date2: " + diff1 + " giorni");
            System.out.println("date2 -> date3: " + diff2 + " giorni");
            System.out.println("date1 -> date3: " + diff3 + " giorni");

            date1.setDate(15, 5, 2021);
            System.out.println("\nDopo setDate:");
            System.out.println("date1: " + date1.getDate());

            try {
                Date invalidDate = new Date(31, 2, 2021);
            } catch (DateException e) {
                System.out.println("\nEccezione catturata: " + e.getMessage());
            }

        } catch (DateException e) {
            System.out.println("Errore nella creazione delle date: " + e.getMessage());
        }
    }
}
