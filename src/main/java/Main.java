// import static org.junit.jupiter.api.Assertions.assertEquals;

// import org.junit.jupiter.api.Test;
import java.util.Scanner;
public class Main {
  public static void main(String[] args)
  {
    Scanner sc = new Scanner(System.in);
    System.out.println("Podaj pierwsza liczbe: " );
    double liczba1 = sc.nextDouble();
    System.out.println("Podaj druga liczbe: " );
    double liczba2 = sc.nextDouble();
    double wynik = Math.pow(liczba1, 2) + Math.pow(liczba2, 2);
    System.out.println("Wynik potegowania to: " + (wynik));
  }

  // @Test
  // void addition() {
  //     assertEquals(2, 1 + 1);
  // }
}