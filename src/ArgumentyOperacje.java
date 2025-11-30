public class ArgumentyOperacje {

    public static void main(String[] args) {

        // SPRAWDZENIE POPRAWNOŚCI DANYCH WEJŚCIOWYCH
        // Sprawdzamy, czy użytkownik przekazał dokładnie dwa argumenty
        if (args.length != 2) {
            System.out.println("Błąd: Program wymaga dokładnie dwóch liczb jako parametrów.");
            System.out.println("Użycie: java ArgumentyOperacje <liczba1> <liczba2>");
            return; // Kończymy program, jeśli dane są niepoprawne
        }

        // KONWERSJA ARGUMENTÓW NA LICZBY

        int liczba1;
        int liczba2;

        try {
            // Argumenty z wiersza poleceń są zawsze Stringami,
            // dlatego musimy użyć Integer.parseInt() do konwersji na int.
            liczba1 = Integer.parseInt(args[0]);
            liczba2 = Integer.parseInt(args[1]);

        } catch (NumberFormatException e) {
            // Obsługa błędu, jeśli podane argumenty nie są liczbami całkowitymi
            System.out.println("Błąd konwersji: Upewnij się, że oba podane parametry są poprawnymi liczbami całkowitymi.");
            return;
        }

        // WYKONANIE OPERACJI ARYTMETYCZNYCH

        System.out.println("WYKONANE OPERACJE DLA LICZB: " + liczba1 + " oraz " + liczba2);

        // Dodawanie
        System.out.println("Suma: \t\t" + (liczba1 + liczba2));

        // Odejmowanie
        System.out.println("Różnica: \t" + (liczba1 - liczba2));

        // Mnożenie
        System.out.println("Iloczyn: \t" + (liczba1 * liczba2));

        // Dzielenie
        if (liczba2 != 0) {
            // Wykonujemy dzielenie całkowite (z int)
            System.out.println("Iloraz (całkowity): " + (liczba1 / liczba2));

            // Dzielenie zmiennoprzecinkowe dla precyzji:
            double wynikPrecyzyjny = (double) liczba1 / liczba2;
            System.out.println("Iloraz (precyzyjny): " + wynikPrecyzyjny);
        } else {
            System.out.println("Dzielenie: \tNie można dzielić przez zero.");
        }

        // Reszta z dzielenia (Modulo)
        if (liczba2 != 0) {
            System.out.println("Reszta z dzielenia: " + (liczba1 % liczba2));
        }
    }
}