import java.util.ArrayList;
import java.util.List;

void main () {
        List<Integer> liczby = new ArrayList<>();
        liczby.add(2);
        liczby.add(8);
        liczby.add(3);
        liczby.add(6);
        liczby.add(5);

        Integer maxLiczba = Wyszukiwacz.znajdzMaksymalny(liczby);
        System.out.println("Maksymalna liczba: " + maxLiczba);

        Wyszukiwacz.sortuj(liczby);
        System.out.println("Posortowane liczby: " + liczby);

        List<String> slowa = new ArrayList<>();
        slowa.add("mikrofon");
        slowa.add("bluza");
        slowa.add("komputer");
        slowa.add("godło");


        String maxSlowo = Wyszukiwacz.znajdzMaksymalny(slowa);
        System.out.println("Maksymalne słowo: " + maxSlowo);

        Wyszukiwacz.sortuj(slowa);
        System.out.println("Posortowane słowa: " + slowa);
}
