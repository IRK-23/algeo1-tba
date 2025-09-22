package algeo.modules;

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

    // === METHOD STUB ===
    public String eliminasiGauss() {
        // TODO: Implementasi metode eliminasi Gauss
        return "Eliminasi Gauss belum diimplementasi.";
    }

    public String eliminasiGaussJordan() {
        // TODO: Implementasi metode eliminasi Gauss-Jordan
        return "Eliminasi Gauss-Jordan belum diimplementasi.";
    }

    public String kaidahCramer() {
        // TODO: Implementasi metode Cramer
        return "Kaidah Cramer belum diimplementasi.";
    }

    public String metodeMatriksBalikan() {
        // TODO: Implementasi metode matriks balikan
        return "Metode Balikan belum diimplementasi.";
    }

    public double determinanEkspansiKofaktor() {
        // TODO: Implementasi determinan
        throw new UnsupportedOperationException("Determinant Ekspansi Kofaktor belum diimplementasi.");
    }

    public double determinanReduksiBaris() {
        // TODO: Implementasi determinan
        throw new UnsupportedOperationException("Determinant Reduksi Baris belum diimplementasi.");
    }

    public Matrix inverseMetodeAugment() {
        // TODO: Implementasi invers
        throw new UnsupportedOperationException("Metode Augment belum diimplementasi.");
    }

    public Matrix inverseMetodeAdjoin() {
        // TODO: Implementasi invers
        throw new UnsupportedOperationException("Metode Adjoin belum diimplementasi.");
    }

    public String interpolasiPolinom() {
        // TODO: Implementasi interpolasi polinom
        throw new UnsupportedOperationException("Interpolasi Polinom belum diimplementasi.");
    }

    public String interpolasiSplinaBezierKubik() {
        // TODO: Implementasi interpolasi splina Bezier kubik
        throw new UnsupportedOperationException("Interpolasi Splina Bezier Kubik belum diimplementasi.");
    }

    public String regresiLinierBerganda() {
        // TODO: Implementasi regresi linier berganda
        throw new UnsupportedOperationException("Regresi Linier Berganda belum diimplementasi.");
    }
}