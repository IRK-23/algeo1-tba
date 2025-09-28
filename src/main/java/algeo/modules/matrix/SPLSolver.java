package algeo.modules.matrix;

import java.util.Arrays;

public class SPLSolver {
    private Matrix augmented;

    public SPLSolver(Matrix augmented) {
        this.augmented = augmented;
    }

    public String eliminasiGauss() {
        StringBuilder sb = new StringBuilder();
        sb.append("===Eliminasi Gauss===\n");

        Matrix mat = augmented.copy();

        // Proses Eliminasi
        int barisTerpakai = eliminasiMaju(mat, sb);
        sb.append("\n===Hasil Eliminasi Gauss===\n");
        sb.append(tipeSolusi(mat, barisTerpakai));
        return sb.toString();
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

    // Fungsi Bantuan

    private int eliminasiMaju(Matrix mat, StringBuilder sb) {
        int m = mat.getBaris();
        int n = mat.getKolom();
        int nBaris = 0;

        sb.append("Matriks awal (" + mat.getBaris() + "x" + mat.getKolom() + "):");
        sb.append("\n" + Matrix.matrixToString(mat) + "\n");

        for (int col = 0; col < n - 1 && nBaris < m; col++) {
            int barisPivot = Matrix.cariPivotBaris(mat, col);

            if (Math.abs(mat.getElement(barisPivot, col)) < 1e-10) {
                sb.append("\nKolom " + (col + 1) + " di-skip karena pivot = 0\n");
                continue;
            }

            sb.append("\n=== Kolom " + (col + 1) + " ===\n");

            if (barisPivot != nBaris) {
                Matrix.tukarBaris(mat, barisPivot, nBaris);
                sb.append("Tukar baris " + (barisPivot + 1) + " dengan baris " + (nBaris + 1) + ":\n");
                sb.append(Matrix.matrixToString(mat) + "\n");
            }

            double nilaiPivot = mat.getElement(nBaris, col);
            for (int j = col; j < n; j++) {
                mat.setElement(nBaris, j, mat.getElement(nBaris, j) / nilaiPivot);
            }
            sb.append("Buat leading 1 di baris " + (nBaris + 1) + ":\n");
            sb.append(Matrix.matrixToString(mat) + "\n");

            for (int i = nBaris + 1; i < m; i++) {
                double faktor = mat.getElement(i, col);
                if (Math.abs(faktor) < 1e-10)
                    continue;
                for (int j = col; j < n; j++) {
                    mat.setElement(i, j, mat.getElement(i, j) - faktor * mat.getElement(nBaris, j));
                }
                sb.append("Eliminasi baris " + (i + 1) + " menggunakan baris " + (nBaris + 1) + ":\n");
                sb.append(Matrix.matrixToString(mat) + "\n");
            }

            nBaris++;
        }
        return nBaris;
    }

    private String tipeSolusi(Matrix A, int barisTerpakai) {
        int nVar = A.getKolom() - 1;
        boolean tidakAdaSolusi = false;
        int rank = 0;

        for (int i = 0; i < barisTerpakai; i++) {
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

    private double[] subtitusiBalik(Matrix A, int barisTerpakai) {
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

    private String solusiUnik(double[] solusi) {
        StringBuilder sb = new StringBuilder("Solusi Unik:\n");

        for (int i = 0; i < solusi.length; i++) {
            sb.append("x").append(i + 1).append(" = ").append(String.format("%.3f", solusi[i])).append("\n");
        }

        return sb.toString();
    }

    private String solusiTakHingga(Matrix A, int rank) {
        int nVar = A.getKolom() - 1;
        StringBuilder sb = new StringBuilder("Solusi Tak Hingga:\n");

        boolean[] bebas = new boolean[nVar];
        double[] solusi = new double[nVar];
        Arrays.fill(bebas, true);

        for (int i = 0; i < rank; i++) {
            int kolomPivot = -1;
            for (int j = 0; j < nVar; j++) {
                if (Math.abs(A.getElement(i, j)) > 1e-10) {
                    kolomPivot = j;
                    break;
                }
            }

            if (kolomPivot != -1) {
                double sum = A.getElement(i, nVar);
                for (int j = kolomPivot + 1; j < nVar; j++) {
                    sum -= A.getElement(i, j) * solusi[j];
                }
                solusi[kolomPivot] = sum;
                bebas[kolomPivot] = false;
            }
        }

        char parameter = 's';
        for (int i = 0; i < nVar; i++) {
            sb.append("x").append(i + 1).append(" = ");
            if (bebas[i]) {
                sb.append(parameter++);
            } else {
                sb.append(String.format("%.3f", solusi[i]));
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}

class Main {
    public static void main(String[] args) {
        double[][] data = {
                { 2, 1, -1, 8 },
                { -3, -1, 2, -11 },
                { -2, 1, 2, -3 }
        };
        Matrix augmentedMatrix = new Matrix(data);
        SPLSolver solver = new SPLSolver(augmentedMatrix);

        String hasilGauss = solver.eliminasiGauss();
        System.out.println(hasilGauss);
    }
}