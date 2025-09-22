package algeo.modules;

public class Matrix {
    // Attribute
    private int baris;
    private int kolom;

    // Constructor
    public Matrix(int baris, int kolom) {
        this.baris = baris;
        this.kolom = kolom;
    }

    // Getter
    public int getBaris() {
        return baris;
    }

    public int getKolom() {
        return kolom;
    }

    // Method
    public void displayInfo() {
        System.out.println("Matrix " + baris + "x" + kolom);
    }
}
