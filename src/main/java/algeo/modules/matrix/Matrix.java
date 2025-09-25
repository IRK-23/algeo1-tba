package algeo.modules.matrix;

public class Matrix {
    // Attribute
    private int baris;
    private int kolom;
    private double[][] data;

    // Constructor
    public Matrix(int baris, int kolom) {
        this.baris = baris;
        this.kolom = kolom;
        this.data = new double[baris][kolom];
    }

    public void setElement(int i, int j, double value) {
        if (i >= 0 && i < baris && j >= 0 && j < kolom) {
            data[i][j] = value;
        } else {
            System.out.println("Index out of bounds");
        }
    }

    // Selector
    public int getBaris() {
        return baris;
    }

    public int getKolom() {
        return kolom;
    }

    public double getElement(int i, int j) {
        if (i >= 0 && i < baris && j >= 0 && j < kolom) {
            return data[i][j];
        } else {
            System.out.println("Index out of bounds");
            return Double.NaN;
        }
    }

    // SIMPLE METHODS
    public void displayInfo() {
        System.out.println("Matrix " + baris + "x" + kolom);
    }

    public Matrix copy() {
        Matrix newMatrix = new Matrix(this.baris, this.kolom);
        for (int i = 0; i < this.baris; i++) {
            for (int j = 0; j < this.kolom; j++) {
                newMatrix.setElement(i, j, this.getElement(i, j));
            }
        }
        return newMatrix;
    }

    public static Matrix identity(int n) {
        Matrix I = new Matrix(n, n);
        for (int i = 0; i < n; i++) {
            I.setElement(i, i, 1);
        }
        return I;
    }
}