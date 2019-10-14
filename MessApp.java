/**
 * Die Klasse MessApp steuert einen Messablauf, um die Performance des
 * Zufallszahlengenerators zu messen.
 */
public class MessApp {
  private Messkonduktor messkonduktor;
  private int[][] arr;
  private int[] arr2;

  /**
   * Fuehrt eine Messung durch.
   */
  public void messen() {
    initialisieren();
    analyseDurchfuehren();
    berechneUndDruckeMittelwerteMessreihe();
    berechneUndDruckeMittelwerteMessung();
  }

  private void initialisieren() {
    // TODO Objektsammlung und Messkonduktor erzeugen
    messkonduktor = new Messkonduktor(400000);
    arr = new int[10][20];
    arr2 = new int [20];
    
  }

  private void analyseDurchfuehren() {
    // TODO Benutzen Sie 'messkonduktor' um die Messungen
    // durchzufuehren und in der Objektsammlung zu speichern.
    for (int i = 0; i<arr.length; i++){
        arr2 = messkonduktor.messungenDurchfuehren(arr[1]);
        for (int j = 0; j<arr[1].length; j++){
            arr[i][j] = arr2[j];
        }
    }
  }

  private void berechneUndDruckeMittelwerteMessreihe() {
    // TODO Implementieren Sie die Methode.
    System.out.println("berechneUndDruckeMittelwerteMessreihe");
    System.out.println("------"+arr[1].length+"-------");
    for (int i = 0; i<arr.length; i++){
        int avg = 0;
        for (int j = 0; j<arr[1].length; j++){
            avg += arr[i][j];
        }
        System.out.println(avg/arr[1].length);
    }
  }

  private void berechneUndDruckeMittelwerteMessung() {
    // TODO Implementieren Sie die Methode.
    System.out.println("berechneUndDruckeMittelwerteMessung");
    System.out.println("------"+arr.length+"-------");
    for (int i = 0; i<arr[1].length; i++){
        int avg = 0;
        for (int j = 0; j<arr.length; j++){
            avg += arr[j][i];
        }
        System.out.println(avg/arr.length);
    }
    
  }
}