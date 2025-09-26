    package algeo.modules.matrix;

    import java.util.Scanner;
    import java.math.RoundingMode;
    import java.text.DecimalFormat;
    import java.util.ArrayList;
    import java.util.List;

    public class DeterminanSolver {

        public static double ekspansiKofaktor(Matrix matrix) {
            if (matrix.getBaris() != matrix.getKolom()) {
                throw new IllegalArgumentException("Matrix harus berbentuk persegi (NxN) agar dapat dihitung determinannya.");
            }
            return rekursifKofaktor(matrix);
        }

        public static double reduksiBaris(Matrix matrix) {
            if (matrix.getBaris() != matrix.getKolom()) {
                throw new IllegalArgumentException("Matrix harus berbentuk persegi (NxN) agar dapat dihitung determinannya.");
            }

            int n = matrix.getBaris();
            Matrix copy = matrix.copy();
            double det = 1;

            for (int i = 0 ; i < n ; i++){
                int pivotRow = findPivotRow(copy, i);

                if (copy.getElement(pivotRow, i) == 0) {
                    return 0;
                }

                if (pivotRow != i) {
                    swapRows(copy, i, pivotRow);
                    det *= -1;
                }

                double pivot = copy.getElement(i, i);

                for (int j = i + 1; j < n ; j++) {
                    double faktor = copy.getElement(j,i) / pivot;
                    for (int k = i; k < n; k++){
                        double value = copy.getElement(j,k) - faktor * copy.getElement(i,k);
                        copy.setElement(j, k, value);
                    }
                }
            }
            for (int i = 0; i < n; i++){
                det *= copy.getElement(i,i);
            }
            return det;
        }

        public static DeterminantResult langkahEkspansiKofaktor(Matrix matrix) {
            if (matrix.getBaris() != matrix.getKolom()) {
                throw new IllegalArgumentException("Matrix harus berbentuk persegi (NxN) agar dapat dihitung determinannya.");
            }

            List<String> langkah = new ArrayList<>();
            langkah.add("=== PERHITUNGAN DETERMINAN METODE EKSPANSI KOFAKTOR ===");
            langkah.add("Matriks awal (" + matrix.getBaris() + "x" + matrix.getKolom() + "):");
            langkah.add(matrixToString(matrix));
            langkah.add("");

            double hasil = langkahRekursifKofaktor(matrix,0,langkah);
            langkah.add("");
            langkah.add("=== HASIL DETERMINAN ===");
            langkah.add("Determinan = " + formatAngka(hasil));

            return new DeterminantResult(hasil, langkah);
        }

        public static DeterminantResult langkahReduksiBaris(Matrix matrix){
            if (matrix.getBaris() != matrix.getKolom()) {
                throw new IllegalArgumentException("Matrix harus berbentuk persegi (NxN) agar dapat dihitung determinannya.");
            }

            int n = matrix.getBaris();
            Matrix copy = matrix.copy();
            double det = 1;
            List<String> langkah = new ArrayList<>();

            langkah.add("=== PERHITUNGAN DETERMINAN METODE REDUKSI BARIS / OBE ===");
            langkah.add("Matriks awal (" + copy.getBaris() + "x" + copy.getKolom() + "):");
            langkah.add(matrixToString(copy));
            langkah.add("");

            for (int i = 0; i<n ; i++){
                langkah.add("--- Langkah ke-" + (i+1) + " ---");

                int pivotRow = findPivotRow(copy, i);

                if (copy.getElement(pivotRow, i) == 0) {
                    langkah.add("Pivot pada kolom " + (i+1) + " adalah 0, sehingga determinan = 0");
                    det = 0;
                    return new DeterminantResult(det, langkah);
                }

                if (pivotRow != i) {
                    swapRows(copy, i, pivotRow);
                    det *= -1;
                    langkah.add("Tukar baris " + (i+1) + " dengan baris " + (pivotRow+1) + ":");
                    langkah.add(matrixToString(copy));
                    langkah.add("");
                }

                double pivot = copy.getElement(i, i);
                det *= pivot;
                langkah.add("Pivot pada posisi [" + (i+1) + "," + (i+1) + "] = " + formatAngka(pivot));
                langkah.add("Determinan sementara = "+ formatAngka(det));
                langkah.add("");

                boolean hasElimination = false;
                Matrix preElim = copy.copy();

                for (int j = i + 1; j < n ; j++){
                    if (copy.getElement(j,i) != 0) {
                        if (!hasElimination) {
                            langkah.add("Matriks sebelum dieliminasi:");
                            langkah.add(matrixToString(preElim));
                            hasElimination = true;
                        }
                        double faktor = copy.getElement(j,i) / pivot;
                        langkah.add("Operasi: R" + (j+1) + " = R" + (j + 1) + " - " +
                                    formatAngka(faktor) + "R" + (i + 1));

                        StringBuilder detail = new StringBuilder("Detail: ");
                        for (int k = 0; k < n ; k++){
                            double original = copy.getElement(j,k);
                            double pivotElement = copy.getElement(i,k);
                            double value = original - faktor * pivotElement;

                            if (k > 0) detail.append(", ");
                            detail.append(formatAngka(original));
                            if (pivotElement != 0){
                                detail.append(" - ").append(formatAngka(faktor)).append(formatAngka(pivotElement))
                                    .append(" = ").append(formatAngka(value));
                            } else {
                                detail.append(" = ").append(formatAngka(value));
                            }

                            copy.setElement(j, k, value);
                        }
                        detail.append(" ]");
                        langkah.add(detail.toString());
                        langkah.add("");
                    }
                }

                if (hasElimination){
                    langkah.add("Hasil setelah eliminasi:");
                    langkah.add(matrixToString(copy));
                    langkah.add("");
                } else{
                    langkah.add("Tidak perlu eliminasi");
                    langkah.add("");
                }
            }

            langkah.add("=== HASIL DETERMINAN ===");
            langkah.add("Matriks segitiga atas:");
            langkah.add(matrixToString(copy));
            langkah.add("Determinan = perkalian elemen diagonal utama = " + formatAngka(det));

            return new DeterminantResult(det, langkah);
        }

        // Fungsi Pembantu
        private static double rekursifKofaktor(Matrix matrix){
            int n = matrix.getBaris();
            if (n == 1) return matrix.getElement(0, 0);
            if (n == 2) {
                return matrix.getElement(0,0) * matrix.getElement(1,1) - matrix.getElement(0,1) * matrix.getElement(1,0);
            }

            double det = 0;
            for (int i = 0; i < n; i++){
                double elmt = matrix.getElement(0, i);
                if (elmt != 0){
                    Matrix minor = getMinor(matrix, 0, i);
                    int sign = (i % 2 == 0) ? 1 : -1;
                    det += sign * elmt * rekursifKofaktor(minor);
                }
            }
            return det;
        }

        private static double langkahRekursifKofaktor(Matrix matrix, int level, List<String> langkah){
            int n = matrix.getBaris();
            String indent = "  ".repeat(level);
            if (n == 1) {
                double det = matrix.getElement(0,0);
                langkah.add(indent + "Matriks 1x1, determinan = " + formatAngka(det));
                return det;
            }

            if (n == 2) {
                double det = matrix.getElement(0,0) * matrix.getElement(1,1) - matrix.getElement(0,1) * matrix.getElement(1,0);
                langkah.add(indent + "Matriks 2x2:");
                langkah.add(indent + matrixToString(matrix));
                langkah.add(indent + "determinan = (" + formatAngka(matrix.getElement(0,0)) + ")x(" + formatAngka(matrix.getElement(1,1)) + ") - ("
                            + formatAngka(matrix.getElement(0,1)) + ")x(" + formatAngka(matrix.getElement(1,0)) + ") = " + formatAngka(det));
                return det;
            }

            double det = 0;
            langkah.add(indent + "Ekspansi sepanjang baris 1:");
            for (int i = 0; i < n; i++){
                double elmt = matrix.getElement(0,i);
                if (elmt != 0) {
                    Matrix minor = getMinor(matrix, 0, i);
                    int sign = (i % 2 == 0) ? 1 : -1;

                    langkah.add(indent + "Elemen a1" + (i+1) + " = " + formatAngka(elmt));
                    langkah.add(indent + "Minor M1" + (i+1) + ":");
                    langkah.add(indent + matrixToString(minor));

                    double minorDet = langkahRekursifKofaktor(minor, level + 1, langkah);
                    double kofaktor = sign * elmt * minorDet;

                    langkah.add(indent + "Kofaktor C1" + (i+1) + " = " + (sign == 1 ? "" : "-") + formatAngka(elmt) +" x " + formatAngka(minorDet) + " = " + formatAngka(kofaktor));
                    det += kofaktor;
                }
            }
            return det;
        }

        private static Matrix getMinor(Matrix matrix, int row, int col){
            int n = matrix.getBaris();
            Matrix minor = new Matrix(n-1, n-1);
            int r = 0;

            for (int i = 0; i < n; i++){
                if (i == row) continue;
                int c = 0;
                for (int j = 0; j < n; j++){
                    if (j == col) continue;
                    minor.setElement(r, c, matrix.getElement(i,j));
                    c++;
                }
                r++;
            }
            return minor;
        }

        private static int findPivotRow(Matrix matrix, int col){
            int n = matrix.getBaris();
            int pivotRow = col;
            for (int i = col + 1; i < n; i++){
                if (Math.abs(matrix.getElement(i, col)) > Math.abs(matrix.getElement(pivotRow, col))) {
                    pivotRow = i;
                }
            }
            return pivotRow;
        }

        private static void swapRows(Matrix matrix, int row1, int row2){
            for (int i = 0; i < matrix.getKolom(); i++){
                double temp = matrix.getElement(row1, i);
                matrix.setElement(row1, i, matrix.getElement(row2, i));
                matrix.setElement(row2, i, temp);
            }
        }

        private static String matrixToString(Matrix matrix){
            StringBuilder sb = new StringBuilder();
            int baris = matrix.getBaris();
            int kolom = matrix.getKolom();
            for (int i = 0; i < baris; i++){
                sb.append("[ ");
                for (int j = 0; j < kolom; j++){
                    sb.append(formatAngka(matrix.getElement(i,j)));
                    if (j < kolom - 1) sb.append(" ");
                }
                sb.append(" ]");
                if (i < baris - 1) sb.append("\n");
            }
            return sb.toString();
        }

        public static class DeterminantResult {
            private double value;
            private List<String> langkah;

            public DeterminantResult(double value, List<String> langkah){
                this.value = value;
                this.langkah = new ArrayList<>(langkah);
            }

            public double getValue() { return value; }

            public List<String> getLangkah() { return new ArrayList<>(langkah); }

            public void displayLangkah(){
                for (String step : langkah){
                    System.out.println(step);
                }
            }
        }

        public static String formatAngka(double angka) {
            if (Math.abs(angka) < 1e-10) angka = 0;
            
            if (angka % 1 == 0) {
                return String.format("%.0f", angka);
            } else {
                DecimalFormat df = new DecimalFormat("#.###");
                df.setRoundingMode(RoundingMode.HALF_UP);
                return df.format(angka);
            }
        }
    }

    class Main {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            Matrix m = new Matrix(n, n);
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    m.setElement(i, j, sc.nextDouble());
                }
            }

            double result = DeterminanSolver.ekspansiKofaktor(m);
            System.out.println("Determinan (Ekspansi Kofaktor): " + DeterminanSolver.formatAngka(result));
        }
    }