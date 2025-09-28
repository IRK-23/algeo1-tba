package algeo.modules.matrix;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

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
        sb.append(tipeSolusiGauss(mat, barisTerpakai));
        return sb.toString();
    }

    public String eliminasiGaussJordan() {
        StringBuilder sb = new StringBuilder();
        sb.append("===Eliminasi Gauss-Jordan===\n");

        Matrix mat = augmented.copy();

        // Proses Eliminasi
        int barisTerpakai = eliminasiMaju(mat, sb);

        eliminasiMundur(mat, barisTerpakai, sb);
        sb.append("\n===Hasil Eliminasi Gauss-Jordan===\n");
        sb.append(tipeSolusiGauss(mat, barisTerpakai));
        return sb.toString();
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

    private void eliminasiMundur(Matrix mat, int barisTerpakai, StringBuilder sb) {
        int nVar = mat.getKolom() - 1;

        for (int i = barisTerpakai - 1; i >= 0; i--) {
            int pivotCol = -1;
            for (int j = 0; j < nVar; j++) {
                if (Math.abs(mat.getElement(i, j)) > 1e-10) {
                    pivotCol = j;
                    break;
                }
            }
            if (pivotCol == -1)
                continue;

            // hilangkan semua elemen di atas pivot
            for (int k = i - 1; k >= 0; k--) {
                double faktor = mat.getElement(k, pivotCol);
                if (Math.abs(faktor) < 1e-10)
                    continue;
                for (int j = pivotCol; j <= nVar; j++) {
                    mat.setElement(k, j, mat.getElement(k, j) - faktor * mat.getElement(i, j));
                }
                sb.append("Eliminasi baris " + (k + 1) + " menggunakan baris " + (i + 1) + ":\n");
                sb.append(Matrix.matrixToString(mat)).append("\n");
                sb.append("\n");
            }
        }
    }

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
                sb.append("\n");
            }

            double nilaiPivot = mat.getElement(nBaris, col);
            for (int j = col; j < n; j++) {
                mat.setElement(nBaris, j, mat.getElement(nBaris, j) / nilaiPivot);
            }
            sb.append("Buat leading 1 di baris " + (nBaris + 1) + ":\n");
            sb.append(Matrix.matrixToString(mat) + "\n");
            sb.append("\n");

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

    private String tipeSolusiGauss(Matrix A, int barisTerpakai) {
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
            return solusiTakHinggaGauss(A, rank);
        } else {
            return solusiUnikGauss(subtitusiBalik(A, barisTerpakai));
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

    private String solusiUnikGauss(double[] solusi) {
        StringBuilder sb = new StringBuilder("Solusi Unik:\n");

        for (int i = 0; i < solusi.length; i++) {
            sb.append("x").append(i + 1).append(" = ").append(String.format("%.3f", solusi[i])).append("\n");
        }

        return sb.toString();
    }

    private String solusiTakHinggaGauss(Matrix A, int rank) {
        int nVar = A.getKolom() - 1;
        StringBuilder sb = new StringBuilder("Solusi Tak Hingga:\n");
        boolean[] isPivotVar = new boolean[nVar];
        int[] pivotCol = new int[rank];

        // Find pivot columns
        for (int i = 0; i < rank; i++) {
            for (int j = 0; j < nVar; j++) {
                if (Math.abs(A.getElement(i, j)) > 1e-10) {
                    pivotCol[i] = j;
                    isPivotVar[j] = true;
                    break;
                }
            }
        }

        // Assign parameter names to free variables
        char paramName = 's';
        String[] paramNames = new String[nVar];
        for (int i = 0; i < nVar; i++) {
            if (!isPivotVar[i]) {
                paramNames[i] = String.valueOf(paramName++);
            }
        }

        // Store solutions as maps of coefficients for each parameter + constant
        Map<Integer, Double>[] coefficients = new Map[nVar];
        double[] constants = new double[nVar];

        for (int i = 0; i < nVar; i++) {
            coefficients[i] = new HashMap<>();
            if (!isPivotVar[i]) {
                // Free variable: coefficient 1 for itself, 0 for others
                for (int k = 0; k < nVar; k++) {
                    if (!isPivotVar[k]) {
                        coefficients[i].put(k, (i == k) ? 1.0 : 0.0);
                    }
                }
                constants[i] = 0.0;
            }
        }

        // Back substitution with proper algebraic expansion
        for (int i = rank - 1; i >= 0; i--) {
            int pivotVarIndex = pivotCol[i];
            double pivotCoeff = A.getElement(i, pivotVarIndex);

            // Initialize with constant term
            constants[pivotVarIndex] = A.getElement(i, nVar) / pivotCoeff;
            coefficients[pivotVarIndex] = new HashMap<>();

            // Initialize all free variable coefficients to 0
            for (int k = 0; k < nVar; k++) {
                if (!isPivotVar[k]) {
                    coefficients[pivotVarIndex].put(k, 0.0);
                }
            }

            // Process each term in the equation
            for (int j = pivotVarIndex + 1; j < nVar; j++) {
                double coeff = A.getElement(i, j) / pivotCoeff;
                if (Math.abs(coeff) > 1e-10) {
                    if (!isPivotVar[j]) {
                        // Free variable - subtract its coefficient
                        coefficients[pivotVarIndex].put(j, coefficients[pivotVarIndex].get(j) - coeff);
                    } else {
                        // Pivot variable - expand its expression
                        constants[pivotVarIndex] -= coeff * constants[j];
                        for (int k = 0; k < nVar; k++) {
                            if (!isPivotVar[k]) {
                                double currentCoeff = coefficients[pivotVarIndex].get(k);
                                double addedCoeff = coefficients[j].get(k);
                                coefficients[pivotVarIndex].put(k, currentCoeff - coeff * addedCoeff);
                            }
                        }
                    }
                }
            }
        }

        // Build solution strings
        for (int i = 0; i < nVar; i++) {
            StringBuilder solution = new StringBuilder();
            boolean hasTerms = false;

            if (!isPivotVar[i]) {
                // Free variable
                solution.append(paramNames[i]);
            } else {
                // Pivot variable - build expression from coefficients
                double constant = constants[i];

                // Add constant term if non-zero
                if (Math.abs(constant) > 1e-10) {
                    solution.append(String.format("%.3f", constant));
                    hasTerms = true;
                }

                // Add parameter terms
                for (int j = 0; j < nVar; j++) {
                    if (!isPivotVar[j]) {
                        double coeff = coefficients[i].get(j);
                        if (Math.abs(coeff) > 1e-10) {
                            if (hasTerms) {
                                solution.append(coeff > 0 ? " + " : " - ");
                                if (Math.abs(Math.abs(coeff) - 1.0) > 1e-10) {
                                    solution.append(String.format("%.3f", Math.abs(coeff))).append(" * ");
                                }
                            } else {
                                if (coeff < 0) {
                                    solution.append("- ");
                                    if (Math.abs(Math.abs(coeff) - 1.0) > 1e-10) {
                                        solution.append(String.format("%.3f", Math.abs(coeff))).append(" * ");
                                    }
                                } else {
                                    if (Math.abs(coeff - 1.0) > 1e-10) {
                                        solution.append(String.format("%.3f", coeff)).append(" * ");
                                    }
                                }
                            }
                            solution.append(paramNames[j]);
                            hasTerms = true;
                        }
                    }
                }

                if (!hasTerms) {
                    solution.append("0");
                }
            }

            sb.append("x").append(i + 1).append(" = ").append(solution.toString()).append("\n");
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

        System.out.println(solver.eliminasiGaussJordan());
    }

}