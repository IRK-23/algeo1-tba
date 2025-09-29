package algeo.modules.matrix;

import java.math.RoundingMode;
import java.text.DecimalFormat;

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

    public Matrix(double[][] dataArray) {
        this.baris = dataArray.length;
        this.kolom = dataArray[0].length;
        this.data = new double[baris][kolom];
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                this.data[i][j] = dataArray[i][j];
            }
        }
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

    public static Matrix identitas(int n) {
        Matrix I = new Matrix(n, n);
        for (int i = 0; i < n; i++) {
            I.setElement(i, i, 1);
        }
        return I;
    }

    public static int cariPivotBaris(Matrix matrix, int col) {
        int n = matrix.getBaris();
        int pivotRow = col;
        for (int i = col + 1; i < n; i++) {
            if (Math.abs(matrix.getElement(i, col)) > Math.abs(matrix.getElement(pivotRow, col))) {
                pivotRow = i;
            }
        }
        return pivotRow;
    }

    public static void tukarBaris(Matrix matrix, int row1, int row2) {
        for (int i = 0; i < matrix.getKolom(); i++) {
            double temp = matrix.getElement(row1, i);
            matrix.setElement(row1, i, matrix.getElement(row2, i));
            matrix.setElement(row2, i, temp);
        }
    }

    public static String matrixToString(Matrix matrix) {
        StringBuilder sb = new StringBuilder();
        int baris = matrix.getBaris();
        int kolom = matrix.getKolom();
        int [] lebarKol = new int [kolom];

        for (int i = 0; i < kolom ; i ++){
            int max = 0;
            for (int j = 0 ; j < baris ; j++){
                int len = formatAngka(matrix.getElement(j,i)).length();
                if (len > max){
                    max = len;
                }
            }
            lebarKol[i] = max;
        }

        for (int i = 0; i < baris; i++) {
            sb.append("[ ");
            for (int j = 0; j < kolom; j++) {
                sb.append(String.format("%" + lebarKol[j] + "s", formatAngka(matrix.getElement(i, j))));
                if (j < kolom - 1)
                    sb.append(" ");
            }
            sb.append(" ]");
            if (i < baris - 1)
                sb.append("\n");
        }
        return sb.toString();
    }

    public static String formatAngka(double angka) {
        if (Math.abs(angka) < 1e-10)
            angka = 0;

        if (angka % 1 == 0) {
            return String.format("%.0f", angka);
        } else {
            DecimalFormat df = new DecimalFormat("#.###");
            df.setRoundingMode(RoundingMode.HALF_UP);
            return df.format(angka);
        }
    }
}