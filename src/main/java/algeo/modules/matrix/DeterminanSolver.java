package algeo.modules.matrix;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class DeterminanSolver {

    public static double ekspansiKofaktor(Matrix matrix) {
        if (matrix.getBaris() != matrix.getKolom()) {
            throw new IllegalArgumentException(
                    "Matrix harus berbentuk persegi (NxN) agar dapat dihitung determinannya.");
        }
        return rekursifKofaktor(matrix);
    }

    public static double reduksiBaris(Matrix matrix) {
        if (matrix.getBaris() != matrix.getKolom()) {
            throw new IllegalArgumentException(
                    "Matrix harus berbentuk persegi (NxN) agar dapat dihitung determinannya.");
        }

        int n = matrix.getBaris();
        Matrix copy = matrix.copy();
        double det = 1;

        for (int i = 0; i < n; i++) {
            int pivotRow = Matrix.cariPivotBaris(copy, i);

            if (copy.getElement(pivotRow, i) == 0) {
                return 0;
            }

            if (pivotRow != i) {
                Matrix.tukarBaris(copy, i, pivotRow);
                det *= -1;
            }

            double pivot = copy.getElement(i, i);

            for (int j = i + 1; j < n; j++) {
                double faktor = copy.getElement(j, i) / pivot;
                for (int k = i; k < n; k++) {
                    double value = copy.getElement(j, k) - faktor * copy.getElement(i, k);
                    copy.setElement(j, k, value);
                }
            }
        }
        for (int i = 0; i < n; i++) {
            det *= copy.getElement(i, i);
        }
        return det;
    }

    public static DeterminantResult langkahEkspansiKofaktor(Matrix matrix, StringBuilder saveData) {
        if (matrix.getBaris() != matrix.getKolom()) {
            throw new IllegalArgumentException(
                    "Matrix harus berbentuk persegi (NxN) agar dapat dihitung determinannya.");
        }

        List<String> langkah = new ArrayList<>();
        langkah.add("=== PERHITUNGAN DETERMINAN METODE EKSPANSI KOFAKTOR ===\n");
        langkah.add("Matriks awal (" + matrix.getBaris() + "x" + matrix.getKolom() + "):");
        langkah.add(Matrix.matrixToString(matrix));
        langkah.add("");

        double hasil = langkahRekursifKofaktor(matrix, 0, langkah);
        langkah.add("");
        langkah.add("=== HASIL DETERMINAN ===");
        langkah.add("Determinan = " + Matrix.formatAngka(hasil));
        saveData.append("\n=== HASIL DETERMINAN ===\n");
        saveData.append("Determinan = " + Matrix.formatAngka(hasil));

        return new DeterminantResult(hasil, langkah);
    }

    public static DeterminantResult langkahReduksiBaris(Matrix matrix, StringBuilder saveData) {
        if (matrix.getBaris() != matrix.getKolom()) {
            throw new IllegalArgumentException(
                    "Matrix harus berbentuk persegi (NxN) agar dapat dihitung determinannya.");
        }

        int n = matrix.getBaris();
        Matrix copy = matrix.copy();
        double det = 1;
        List<String> langkah = new ArrayList<>();

        langkah.add("=== PERHITUNGAN DETERMINAN METODE REDUKSI BARIS / OBE ===\n");
        langkah.add("Matriks awal (" + copy.getBaris() + "x" + copy.getKolom() + "):");
        langkah.add(Matrix.matrixToString(copy));
        langkah.add("");

        for (int i = 0; i < n; i++) {
            langkah.add("--- Langkah ke-" + (i + 1) + " ---");

            int pivotRow = Matrix.cariPivotBaris(copy, i);

            if (copy.getElement(pivotRow, i) == 0) {
                langkah.add("Pivot pada kolom " + (i + 1) + " adalah 0, sehingga determinan = 0");
                saveData.append("\n=== HASIL DETERMINAN ===");
                saveData.append("\nPivot pada kolom " + (i + 1) + " adalah 0, sehingga determinan = 0");
                det = 0;
                return new DeterminantResult(det, langkah);
            }

            if (pivotRow != i) {
                Matrix.tukarBaris(copy, i, pivotRow);
                det *= -1;
                langkah.add("Tukar baris " + (i + 1) + " dengan baris " + (pivotRow + 1) + ":");
                langkah.add(Matrix.matrixToString(copy));
                langkah.add("");
            }

            double pivot = copy.getElement(i, i);
            det *= pivot;
            langkah.add("Pivot pada posisi [" + (i + 1) + "," + (i + 1) + "] = " + Matrix.formatAngka(pivot));
            langkah.add("");

            boolean hasElimination = false;
            Matrix preElim = copy.copy();

            for (int j = i + 1; j < n; j++) {
                if (copy.getElement(j, i) != 0) {
                    if (!hasElimination) {
                        langkah.add("Matriks sebelum dieliminasi:");
                        langkah.add(Matrix.matrixToString(preElim));
                        hasElimination = true;
                    }
                    double faktor = copy.getElement(j, i) / pivot;
                    langkah.add("Operasi: R" + (j + 1) + " = R" + (j + 1) + " - " +
                            Matrix.formatAngka(faktor) + "R" + (i + 1));

                    StringBuilder detail = new StringBuilder("Detail: ");
                    for (int k = 0; k < n; k++) {
                        double original = copy.getElement(j, k);
                        double pivotElement = copy.getElement(i, k);
                        double value = original - faktor * pivotElement;

                        if (k > 0)
                            detail.append(", ");
                        detail.append(Matrix.formatAngka(original));
                        if (pivotElement != 0) {
                            detail.append(" - ").append(Matrix.formatAngka(faktor))
                                    .append(Matrix.formatAngka(pivotElement))
                                    .append(" = ").append(Matrix.formatAngka(value));
                        } else {
                            detail.append(" = ").append(Matrix.formatAngka(value));
                        }

                        copy.setElement(j, k, value);
                    }
                    detail.append(" ]");
                    langkah.add(detail.toString());
                    langkah.add("");
                }
            }

            if (hasElimination) {
                langkah.add("Hasil setelah eliminasi:");
                langkah.add(Matrix.matrixToString(copy));
                langkah.add("");
            } else {
                langkah.add("Tidak perlu eliminasi");
                langkah.add("");
            }
        }

        langkah.add("=== HASIL DETERMINAN ===");
        langkah.add("Matriks segitiga atas:");
        langkah.add(Matrix.matrixToString(copy));
        saveData.append("\n=== HASIL DETERMINAN ===");
        saveData.append("\nDeterminan = perkalian elemen diagonal utama = " + Matrix.formatAngka(det));
        langkah.add("Determinan = perkalian elemen diagonal utama = " + Matrix.formatAngka(det));

        return new DeterminantResult(det, langkah);
    }

    // Fungsi Pembantu

    private static boolean isKolomNol(Matrix matrix, int col) {
        for (int i = 0; i < matrix.getBaris(); i++) {
            if (Math.abs(matrix.getElement(i, col)) > 1e-9) { 
                return false;
            }
        }
        return true;
    }

    public static double rekursifKofaktor(Matrix matrix) {
        int n = matrix.getBaris();

        if (isKolomNol(matrix, 0)) {
            return 0;
        }
        
        if (n == 1) return matrix.getElement(0, 0);
        if (n == 2) {
            return matrix.getElement(0, 0) * matrix.getElement(1, 1) - matrix.getElement(0, 1) * matrix.getElement(1, 0);
        }

        Matrix tempMatrix = matrix.copy();
        double tandaDeterminan = 1.0; 

        int pivotRow = Matrix.cariPivotBaris(tempMatrix, 0);

        if (pivotRow != 0) {
            Matrix.tukarBaris(tempMatrix, 0, pivotRow);
            tandaDeterminan *= -1;
        }

        double pivotElmt = tempMatrix.getElement(0, 0);
        for (int i = 1; i < n; i++) {
            double factor = tempMatrix.getElement(i, 0) / pivotElmt;
            for (int j = 0; j < n; j++) {
                double value = tempMatrix.getElement(i, j) - factor * tempMatrix.getElement(0, j);
                tempMatrix.setElement(i, j, value);
            }
        }

        Matrix minor = getMinor(tempMatrix, 0, 0);
        
        return tandaDeterminan * pivotElmt * rekursifKofaktor(minor);
    }

    private static double langkahRekursifKofaktor(Matrix matrix, int level, List<String> langkah) {
        int n = matrix.getBaris();

        if (n == 1) {
            double det = matrix.getElement(0, 0);
            langkah.add("Matriks 1x1, determinan = " + Matrix.formatAngka(det));
            return det;
        }
        if (n == 2) {
            double det = matrix.getElement(0, 0) * matrix.getElement(1, 1)
                    - matrix.getElement(0, 1) * matrix.getElement(1, 0);
            langkah.add("Menghitung determinan matriks 2x2:");
            
            String[] lines = Matrix.matrixToString(matrix).split("\n");
            for (String line : lines) {
                langkah.add("   " + line);
            }
            langkah.add("Determinan = " + Matrix.formatAngka(det));
            return det;
        }

        
        langkah.add("Memproses matriks " + n + "x" + n + ":");
        langkah.add(Matrix.matrixToString(matrix));
        
        if (isKolomNol(matrix, 0)) {
            langkah.add("Kolom pertama berisi nol semua, determinan = 0.");
            return 0;
        }

        Matrix tempMatrix = matrix.copy();
        double tandaDeterminan = 1.0;

        int pivotRow = Matrix.cariPivotBaris(tempMatrix, 0);

        if (pivotRow != 0) {
            langkah.add(String.format(Locale.US, "Tukar Baris 1 dengan Baris %d", pivotRow + 1));
            Matrix.tukarBaris(tempMatrix, 0, pivotRow);
            tandaDeterminan *= -1;
            langkah.add(Matrix.matrixToString(tempMatrix));
        }

        langkah.add("Lakukan OBE untuk membuat nol pada kolom pertama:");
        for (int i = 1; i < n; i++) {
            double pivotElmt = tempMatrix.getElement(0, 0);
            double factor = tempMatrix.getElement(i, 0) / pivotElmt;
            if (Math.abs(factor) > 1e-10) {
                langkah.add(String.format(Locale.US, "Operasi: R%d = R%d - (%.3f) * R1", i + 1, i + 1, factor));
                for (int j = 0; j < n; j++) {
                    double value = tempMatrix.getElement(i, j) - factor * tempMatrix.getElement(0, j);
                    tempMatrix.setElement(i, j, value);
                }
            }
        }
        langkah.add("Matriks setelah OBE:");
        langkah.add(Matrix.matrixToString(tempMatrix));

        double pivot = tempMatrix.getElement(0, 0);
        Matrix minor = getMinor(tempMatrix, 0, 0);
        
        String tandaStr = (tandaDeterminan == -1) ? "-" : "";
        langkah.add(String.format(Locale.US, "Determinan = %s%.3f * det(Minor_11)", tandaStr, pivot));

        return tandaDeterminan * pivot * langkahRekursifKofaktor(minor, level + 1, langkah);
    }

    private static Matrix getMinor(Matrix matrix, int row, int col) {
        int n = matrix.getBaris();
        Matrix minor = new Matrix(n - 1, n - 1);
        int r = 0;

        for (int i = 0; i < n; i++) {
            if (i == row)
                continue;
            int c = 0;
            for (int j = 0; j < n; j++) {
                if (j == col)
                    continue;
                minor.setElement(r, c, matrix.getElement(i, j));
                c++;
            }
            r++;
        }
        return minor;
    }

    public static class DeterminantResult {
        private double value;
        private List<String> langkah;

        public DeterminantResult(double value, List<String> langkah) {
            this.value = value;
            this.langkah = new ArrayList<>(langkah);
        }

        public double getValue() {
            return value;
        }

        public List<String> getLangkah() {
            return new ArrayList<>(langkah);
        }

        public void displayLangkah() {
            for (String step : langkah) {
                System.out.println(step);
            }
        }
    }

}

// class MainDeterminant {
// public static void main(String[] args) {
// // Matriks contoh 3x3
// double[][] data = {
// { 2, 1, 3 },
// { 4, 1, 6 },
// { 7, 8, 9 }
// };

// Matrix m = new Matrix(data);

// // Menghitung determinan dengan ekspansi kofaktor
// double detKofaktor = DeterminanSolver.ekspansiKofaktor(m);
// System.out.println("Determinan (Ekspansi Kofaktor): " +
// Matrix.formatAngka(detKofaktor));

// // Menghitung determinan dengan reduksi baris / OBE
// double detReduksi = DeterminanSolver.reduksiBaris(m);
// System.out.println("Determinan (Reduksi Baris / OBE): " +
// Matrix.formatAngka(detReduksi));

// // Test langkah lengkap (opsional)
// DeterminanSolver.DeterminantResult langkahKofaktor =
// DeterminanSolver.langkahEkspansiKofaktor(m);
// System.out.println("\nLangkah Ekspansi Kofaktor:");
// langkahKofaktor.displayLangkah();

// DeterminanSolver.DeterminantResult langkahReduksi =
// DeterminanSolver.langkahReduksiBaris(m);
// System.out.println("\nLangkah Reduksi Baris:");
// langkahReduksi.displayLangkah();
// }
// }