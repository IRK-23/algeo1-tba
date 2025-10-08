package algeo.modules.matrix;

import java.util.Locale;
import java.util.HashMap;
import java.util.Map;

public class SPLSolver {

    public static String eliminasiGauss(Matrix augmented, StringBuilder saveData) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Eliminasi Gauss ===\n");

        Matrix mat = augmented.copy();

        // Proses Eliminasi
        int barisTerpakai = eliminasiMaju(mat, sb);
        sb.append("\n=== Hasil Eliminasi Gauss ===\n");
        sb.append(tipeSolusiGauss(mat, barisTerpakai));
        saveData.append("\n=== Hasil Eliminasi Gauss ===\n");
        saveData.append(tipeSolusiGauss(mat, barisTerpakai));
        return sb.toString();
    }

    public static String eliminasiGaussJordan(Matrix augmented, StringBuilder saveData) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Eliminasi Gauss-Jordan ===\n");

        Matrix mat = augmented.copy();

        // Proses Eliminasi
        int barisTerpakai = eliminasiMaju(mat, sb);

        eliminasiMundur(mat, barisTerpakai, sb);
        sb.append("\n=== Hasil Eliminasi Gauss-Jordan ===\n");
        sb.append(tipeSolusiGauss(mat, barisTerpakai));
        saveData.append("\n=== Hasil Eliminasi Gauss-Jordan ===\n");
        saveData.append(tipeSolusiGauss(mat, barisTerpakai));
        return sb.toString();
    }

    public static String kaidahCramer(Matrix augmented, boolean useKofaktor, StringBuilder saveData) {
        StringBuilder langkah = new StringBuilder();
        StringBuilder simpan = new StringBuilder();
        langkah.append("=== METODE KAIDAH CRAMER === \n");
        int m = augmented.getBaris();
        int n = augmented.getKolom() - 1;
        if (m != n) {
            saveData.append("\n=== Hasil Kaidah Cramer ===\n");
            saveData.append("Kaidah Cramer hanya berlaku untuk SPL dengan jumlah persamaan = jumlah variabel.");
            throw new IllegalArgumentException(
                    "Kaidah Cramer hanya berlaku untuk SPL dengan jumlah persamaan = jumlah variabel.");
        }

        Matrix A = new Matrix(m, n);
        Matrix B = new Matrix(m, 1);

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                A.setElement(i, j, augmented.getElement(i, j));
            }
            B.setElement(i, 0, augmented.getElement(i, n));
        }

        langkah.append("Matriks A:\n").append(Matrix.matrixToString(A)).append("\n");
        langkah.append("Matriks B:\n").append(Matrix.matrixToString(B)).append("\n");

        DeterminanSolver.DeterminantResult detARes = useKofaktor ? DeterminanSolver.langkahEkspansiKofaktor(A, simpan)
                : DeterminanSolver.langkahReduksiBaris(A, simpan);
        for (String step : detARes.getLangkah()) {
            langkah.append(step).append("\n");
        }

        double detA = detARes.getValue();
        langkah.append("Determinan matriks A = ").append(Matrix.formatAngka(detA)).append("\n\n");
        if (Math.abs(detA) < 1e-10) {
            langkah.append("SPL tidak memiliki solusi unik karena det(A) = 0 \n");
            saveData.append("\n=== Hasil Kaidah Cramer ===\n");
            saveData.append("SPL tidak memiliki solusi unik karena det(A) = 0 \n");
            return langkah.toString();
        }

        double[] xi = new double[n];
        for (int i = 0; i < n; i++) {
            Matrix sub = new Matrix(m, n);
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < n; k++) {
                    if (k == i) {
                        sub.setElement(j, k, B.getElement(j, 0));
                    } else {
                        sub.setElement(j, k, A.getElement(j, k));
                    }
                }
            }

            langkah.append("=== Matriks A").append(i + 1).append(" (kolom ").append(i + 1)
                    .append(" diganti dengan matriks B) === \n");
            langkah.append(Matrix.matrixToString(sub)).append("\n");

            DeterminanSolver.DeterminantResult detSubRes = useKofaktor
                    ? DeterminanSolver.langkahEkspansiKofaktor(sub, simpan)
                    : DeterminanSolver.langkahReduksiBaris(sub, simpan);
            for (String step : detSubRes.getLangkah()) {
                langkah.append(step).append("\n");
            }

            double detSub = detSubRes.getValue();
            langkah.append("det(A").append(i + 1).append(") = ").append(Matrix.formatAngka(detSub)).append("\n");

            xi[i] = detSub / detA;
        }
        saveData.append("\n=== Hasil Kaidah Cramer ===\n");
        for (int i = 0; i < n; i++) {
            langkah.append("x").append(i + 1).append(" = det(A").append(i + 1).append(") / det(A) = ")
                    .append(Matrix.formatAngka(xi[i])).append("\n");
            saveData.append("x").append(i + 1).append(" = det(A").append(i + 1).append(") / det(A) = ")
                    .append(Matrix.formatAngka(xi[i])).append("\n");
        }
        return langkah.toString();

    }

    public static void metodeMatriksBalikan(Matrix M, boolean useAugment, StringBuilder saveData) {
        int n = M.getBaris();
        int m = M.getKolom();
        if (m - 1 != n) {
            saveData.append("\n=== Hasil Metode Matriks Balikan ===\n");
            saveData.append("Matrix harus berukuran (N x N+1).");
            throw new IllegalArgumentException("Matrix harus berukuran (N x N+1).");
        }

        System.out.println("Menjadikan Matriks dalam format Ax = b:");
        int x = M.getKolom() - 1;
        String matriksAsString = Matrix.matrixToString(M);
        String formatted = matriksAsString.replaceAll("(?m)^(\\[(?:\\s*\\S+){" + x + "})", "$1  |");
        System.out.println(formatted);

        Matrix matrixA = new Matrix(n, m - 1);
        Matrix matrixb = new Matrix(n, 1);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (j < m - 1) {
                    matrixA.setElement(i, j, M.getElement(i, j));
                } else {
                    matrixb.setElement(i, 0, M.getElement(i, j));
                }
            }
        }
        Matrix inversA;
        if (useAugment) {
            System.out.println("\nMencari nilai Invers dari Matriks A dengan Metode Augment:");
            inversA = InverseSolver.inverseMetodeAugment(matrixA);
        } else {
            System.out.println("\nMencari nilai Invers dari Matriks A dengan Metode Adjoin:");
            inversA = InverseSolver.inverseMetodeAdjoin(matrixA);
        }

        if (inversA == null) {
            System.out.print("SPL tidak memiliki solusi yang unik.\n");
            saveData.append("\n=== Hasil Metode Matriks Balikan ===\n");
            saveData.append(
                    "SPL tidak memiliki solusi yang unik karena matriks tidak memiliki invers (bersifat singular).\n");
        } else {
            System.out.println("\nHasil Invers Matriks A:");
            System.out.println(Matrix.matrixToString(inversA));

            System.out.println("Mencari nilai x dengan x = Invers Matriks A * b");
            Matrix result = new Matrix(n, 1);
            for (int i = 0; i < n; i++) {
                double sum = 0;
                for (int j = 0; j < n; j++) {
                    sum += inversA.getElement(i, j) * matrixb.getElement(j, 0);
                }
                result.setElement(i, 0, sum);
            }
            saveData.append("\n=== Hasil Metode Matriks Balikan ===\n");
            System.out.println("Hasil Metode Matriks Balikan:");
            for (int i = 0; i < n; i++) {
                System.out.println("x" + (i + 1) + " = " + String.format(Locale.US, "%.3f", result.getElement(i, 0)));
                saveData.append("x" + (i + 1) + " = " + String.format(Locale.US, "%.3f", result.getElement(i, 0)));
                saveData.append("\n");
            }
        }
    }

    // Fungsi Bantuan

    public static void eliminasiMundur(Matrix mat, int barisTerpakai, StringBuilder sb) {
        int nVar = mat.getKolom() - 1;

        for (int i = barisTerpakai - 1; i >= 0; i--) {
            int kolomPivot = -1;
            for (int j = 0; j < nVar; j++) {
                if (Math.abs(mat.getElement(i, j)) > 1e-10) {
                    kolomPivot = j;
                    break;
                }
            }
            if (kolomPivot == -1)
                continue;

            for (int k = i - 1; k >= 0; k--) {
                double faktor = mat.getElement(k, kolomPivot);
                if (Math.abs(faktor) < 1e-10)
                    continue;
                for (int j = kolomPivot; j <= nVar; j++) {
                    mat.setElement(k, j, mat.getElement(k, j) - faktor * mat.getElement(i, j));
                }
                sb.append("Eliminasi baris " + (k + 1) + " menggunakan baris " + (i + 1) + ":\n");
                sb.append(Matrix.matrixToString(mat)).append("\n");
                sb.append("\n");
            }
        }
    }

    public static int eliminasiMaju(Matrix mat, StringBuilder sb) {
        int m = mat.getBaris();
        int n = mat.getKolom();
        int nBaris = 0;

        sb.append("Matriks awal (" + m + "x" + n + "):\n");
        sb.append(Matrix.matrixToString(mat)).append("\n");

        for (int col = 0; col < n - 1 && nBaris < m; col++) {
            int barisPivot = Matrix.cariPivotBaris(mat, col);

            if (barisPivot == -1 || barisPivot >= m) {
                sb.append("\nKolom " + (col + 1) + " dilewati (pivot tidak valid)\n");
                continue;
            }

            double pivotVal = mat.getElement(barisPivot, col);

            if (Math.abs(pivotVal) < 1e-12) {
                sb.append("\nKolom ").append(col + 1)
                        .append(" dilewati (pivot terlalu kecil ≈ 0)\n");
                continue;
            }

            sb.append("\n=== Kolom ").append(col + 1).append(" ===\n");

            if (barisPivot != nBaris) {
                Matrix.tukarBaris(mat, barisPivot, nBaris);
                sb.append("Tukar baris ").append(barisPivot + 1)
                        .append(" dengan baris ").append(nBaris + 1).append(":\n");
                sb.append(Matrix.matrixToString(mat)).append("\n");
            }

            pivotVal = mat.getElement(nBaris, col);

            if (Math.abs(pivotVal) > 1e-12) {
                for (int j = col; j < n; j++) {
                    mat.setElement(nBaris, j, mat.getElement(nBaris, j) / pivotVal);
                }
            }

            sb.append("Normalisasi baris ").append(nBaris + 1)
                    .append(" (pivot = 1):\n");
            sb.append(Matrix.matrixToString(mat)).append("\n");

            for (int i = nBaris + 1; i < m; i++) {
                double faktor = mat.getElement(i, col);
                if (Math.abs(faktor) < 1e-12)
                    continue;

                for (int j = col; j < n; j++) {
                    double newVal = mat.getElement(i, j) - faktor * mat.getElement(nBaris, j);
                    if (Double.isNaN(newVal) || Double.isInfinite(newVal))
                        newVal = 0;
                    mat.setElement(i, j, newVal);
                }

                sb.append("Eliminasi baris ").append(i + 1)
                        .append(" menggunakan baris ").append(nBaris + 1).append(":\n");
                sb.append(Matrix.matrixToString(mat)).append("\n");
            }

            nBaris++;
        }

        return nBaris;
    }

    private static String tipeSolusiGauss(Matrix A, int barisTerpakai) {
        int nVar = A.getKolom() - 1;
        boolean tidakAdaSolusi = false;
        int rank = 0;

        for (int i = 0; i < A.getBaris(); i++) {
            boolean semuaNol = true;
            for (int j = 0; j < nVar; j++) {
                if (Math.abs(A.getElement(i, j)) > 1e-10) {
                    semuaNol = false;
                    break;
                }
            }
            if (semuaNol) {
                if (Math.abs(A.getElement(i, nVar)) > 1e-10) {
                    tidakAdaSolusi = true;
                    break;
                }
            } else {
                rank++;
            }
        }

        if (tidakAdaSolusi) {
            return "Solusi Tidak Ada";
        } else if (rank < nVar) {
            return solusiTakHingga(A, rank);
        } else {
            return solusiUnik(subtitusiBalik(A, barisTerpakai));
        }
    }

    public static double[] subtitusiBalik(Matrix A, int barisTerpakai) {
        int nVar = A.getKolom() - 1;
        double[] solusi = new double[nVar];

        for (int i = barisTerpakai - 1; i >= 0; i--) {
            int kolomPivot = -1;
            for (int j = 0; j < nVar; j++) {
                if (Math.abs(A.getElement(i, j)) > 1e-10) {
                    kolomPivot = j;
                    break;
                }
            }
            if (kolomPivot == -1)
                continue;

            double sum = A.getElement(i, nVar);
            for (int j = kolomPivot + 1; j < nVar; j++) {
                sum -= A.getElement(i, j) * solusi[j];
            }
            solusi[kolomPivot] = sum;
        }

        return solusi;
    }

    private static String solusiUnik(double[] solusi) {
        StringBuilder sb = new StringBuilder("Solusi Unik:\n");

        for (int i = 0; i < solusi.length; i++) {
            sb.append("x").append(i + 1).append(" = ").append(String.format("%.3f", solusi[i])).append("\n");
        }

        return sb.toString();
    }

    private static String solusiTakHingga(Matrix A, int rank) {
        int nVar = A.getKolom() - 1;
        StringBuilder sb = new StringBuilder("Solusi Tak Hingga:\n");
        boolean[] isPivotVar = new boolean[nVar];
        int[] kolomPivot = new int[rank];

        for (int i = 0; i < rank; i++) {
            for (int j = 0; j < nVar; j++) {
                if (Math.abs(A.getElement(i, j)) > 1e-10) {
                    kolomPivot[i] = j;
                    isPivotVar[j] = true;
                    break;
                }
            }
        }

        char param = 's';
        String[] params = new String[nVar];
        for (int i = 0; i < nVar; i++) {
            if (!isPivotVar[i]) {
                params[i] = String.valueOf(param++);
            }
        }

        Map<Integer, Double>[] koefisien = new Map[nVar];
        double[] constants = new double[nVar];

        for (int i = 0; i < nVar; i++) {
            koefisien[i] = new HashMap<>();
            if (!isPivotVar[i]) {
                for (int k = 0; k < nVar; k++) {
                    if (!isPivotVar[k]) {
                        koefisien[i].put(k, (i == k) ? 1.0 : 0.0);
                    }
                }
                constants[i] = 0.0;
            }
        }

        for (int i = rank - 1; i >= 0; i--) {
            int indeksPivotVar = kolomPivot[i];
            double koefPivot = A.getElement(i, indeksPivotVar);

            constants[indeksPivotVar] = A.getElement(i, nVar) / koefPivot;
            koefisien[indeksPivotVar] = new HashMap<>();

            for (int k = 0; k < nVar; k++) {
                if (!isPivotVar[k]) {
                    koefisien[indeksPivotVar].put(k, 0.0);
                }
            }

            for (int j = indeksPivotVar + 1; j < nVar; j++) {
                double Koef = A.getElement(i, j) / koefPivot;
                if (Math.abs(Koef) > 1e-10) {
                    if (!isPivotVar[j]) {
                        koefisien[indeksPivotVar].put(j, koefisien[indeksPivotVar].get(j) - Koef);
                    } else {
                        constants[indeksPivotVar] -= Koef * constants[j];
                        for (int k = 0; k < nVar; k++) {
                            if (!isPivotVar[k]) {
                                double currentKoef = koefisien[indeksPivotVar].get(k);
                                double addedKoef = koefisien[j].get(k);
                                koefisien[indeksPivotVar].put(k, currentKoef - Koef * addedKoef);
                            }
                        }
                    }
                }
            }
        }

        for (int i = 0; i < nVar; i++) {
            StringBuilder solusi = new StringBuilder();
            boolean hasTerms = false;

            if (!isPivotVar[i]) {
                solusi.append(params[i]);
            } else {
                double constant = constants[i];

                if (Math.abs(constant) > 1e-10) {
                    solusi.append(String.format("%.3f", constant));
                    hasTerms = true;
                }

                for (int j = 0; j < nVar; j++) {
                    if (!isPivotVar[j]) {
                        double Koef = koefisien[i].get(j);
                        if (Math.abs(Koef) > 1e-10) {
                            if (hasTerms) {
                                solusi.append(Koef > 0 ? " + " : " - ");
                                if (Math.abs(Math.abs(Koef) - 1.0) > 1e-10) {
                                    solusi.append(String.format("%.3f", Math.abs(Koef))).append(" * ");
                                }
                            } else {
                                if (Koef < 0) {
                                    solusi.append("- ");
                                    if (Math.abs(Math.abs(Koef) - 1.0) > 1e-10) {
                                        solusi.append(String.format("%.3f", Math.abs(Koef))).append(" * ");
                                    }
                                } else {
                                    if (Math.abs(Koef - 1.0) > 1e-10) {
                                        solusi.append(String.format("%.3f", Koef)).append(" * ");
                                    }
                                }
                            }
                            solusi.append(params[j]);
                            hasTerms = true;
                        }
                    }
                }

                if (!hasTerms) {
                    solusi.append("0");
                }
            }

            sb.append("x").append(i + 1).append(" = ").append(solusi.toString()).append("\n");
        }

        return sb.toString();
    }
}

// class Main {
// public static void main(String[] args) {
// double[][] data = {
// { 2, 1, -1, 8 },
// { -3, -1, 2, -11 },
// { -2, 1, 2, -3 }
// };
// Matrix augmentedMatrix = new Matrix(data);
// SPLSolver solver = new SPLSolver();

// System.out.println(SPLSolver.eliminasiGaussJordan(augmentedMatrix));
// }

// }