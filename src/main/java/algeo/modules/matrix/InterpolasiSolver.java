package algeo.modules.matrix;

import java.util.Locale;

public class InterpolasiSolver {
    private Matrix polinomial;
    private static double[][] lastBezierPoints = null;
    private static double[][] lastPoints = null;

    public InterpolasiSolver(Matrix polinomial) {
        this.polinomial = polinomial;
    }

    public double[] interpolasiPolinom(StringBuilder saveData) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== INTERPOLASI POLINOM ===\n");

        Matrix mat = polinomial.copy();

        // Lakukan SPL Gauss
        int barisTerpakai = SPLSolver.eliminasiMaju(mat, sb);

        if (barisTerpakai != mat.getKolom() - 1) {
            sb.append("ERROR: Sistem tidak memiliki solusi unik!\n");
            saveData.append("Sistem tidak memiliki solusi unik!\n");
            return new double[0];
        }

        double[] solusi = SPLSolver.subtitusiBalik(mat, barisTerpakai);
        sb.append("\nHasil Interpolasi Polinom:\n");
        sb.append("P(x) = ").append(formatPolinomial(solusi)).append("\n");

        saveData.append("\n=== Hasil Interpolasi Polinom ===\n");
        saveData.append("P(x) = ").append(formatPolinomial(solusi)).append("\n");

        System.out.println(sb.toString());
        return solusi;
    }

    public String interpolasiSplinaBezierKubik(double[][] points, StringBuilder saveData) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== INTERPOLASI SPLINE BEZIER KUBIK ===\n");

        Matrix augmentedMatrix = buatMatriksSplina(points);
        if (augmentedMatrix == null) {
            sb.append("ERROR: Matriks tidak dapat dibuat. Minimal 3 titik diperlukan.\n");
            System.out.println(sb.toString());
            return sb.toString();
        }

        Matrix mat = augmentedMatrix.copy();

        int barisTerpakai = SPLSolver.eliminasiMaju(mat, sb);
        SPLSolver.eliminasiMundur(mat, barisTerpakai, sb);

        int nSpl = mat.getBaris();

        if (barisTerpakai != nSpl) {
            sb.append("ERROR: Sistem tidak memiliki solusi unik untuk turunan D!\n");
            System.out.println(sb.toString());
            return "ERROR: Tidak ada solusi unik untuk turunan D.";
        }

        double[] dSol = SPLSolver.subtitusiBalik(mat, barisTerpakai);

        int nPoints = points.length;
        double[] D = new double[nPoints];
        D[0] = 0.0;
        for (int i = 0; i < dSol.length; i++) {
            D[i + 1] = dSol[i];
        }
        D[nPoints - 1] = 0.0;

        int nSegmen = nPoints - 1;
        double[][] koefBezier = new double[nSegmen][8];

        sb.append("\nSolusi Turunan D_i (D_0 sampai D_").append(nPoints - 1).append("):\n");

        for (int i = 0; i < nPoints; i++) {
            sb.append("D_").append(i).append(" = ").append(String.format(Locale.US, "%.3f", D[i])).append("\n");
        }

        saveData.append("\n=== Hasil Interpolasi Splina Bezier Kubik ===\n");
        sb.append("Kontrol Kurva Bezier (P_i, P_{i,1}, P_{i,2}, P_{i+1}) per Segmen:\n");

        for (int i = 0; i < nSegmen; i++) {
            double xI = points[i][0];
            double yI = points[i][1];
            double xIPlus1 = points[i + 1][0];
            double yIPlus1 = points[i + 1][1];
            double hI = xIPlus1 - xI;

            double xI1 = xI + (hI / 3.0);
            double yI1 = yI + (hI / 3.0) * D[i];

            double xI2 = xIPlus1 - (hI / 3.0);
            double yI2 = yIPlus1 - (hI / 3.0) * D[i + 1];

            koefBezier[i][0] = xI;
            koefBezier[i][1] = yI;
            koefBezier[i][2] = xI1;
            koefBezier[i][3] = yI1;
            koefBezier[i][4] = xI2;
            koefBezier[i][5] = yI2;
            koefBezier[i][6] = xIPlus1;
            koefBezier[i][7] = yIPlus1;

            String eqResultX = String.format(Locale.US,
                    "Bx(t) = (1-t)^3 * %.3f + 3t(1-t)^2 * %.3f + 3t^2(1-t) * %.3f + t^3 * %.3f",
                    xI, xI1, xI2, xIPlus1);
            String eqResultY = String.format(Locale.US,
                    "By(t) = (1-t)^3 * %.3f + 3t(1-t)^2 * %.3f + 3t^2(1-t) * %.3f + t^3 * %.3f",
                    yI, yI1, yI2, yIPlus1);

            sb.append("\n=== Persamaan Segmen ").append(i).append(" ===\n");
            sb.append("Kurva X: ").append(eqResultX).append("\n");
            sb.append("Kurva Y: ").append(eqResultY).append("\n");
            saveData.append("\n--- Persamaan Segmen ").append(i).append(" ---\n");
            saveData.append("Kurva X: ").append(eqResultX).append("\n");
            saveData.append("Kurva Y: ").append(eqResultY).append("\n");
            // --- END PENAMBAHAN PERSAMAAN PER SEGMEN ---

            sb.append("Segmen ").append(i).append(": P_i=(").append(String.format(Locale.US, "%.3f, %.3f", xI, yI));
            sb.append("), P_1=(").append(String.format(Locale.US, "%.3f, %.3f", xI1, yI1));
            sb.append("), P_2=(").append(String.format(Locale.US, "%.3f, %.3f", xI2, yI2));
            sb.append("), P_{i+1}=(").append(String.format(Locale.US, "%.3f, %.3f", xIPlus1, yIPlus1)).append(")\n");
        }

        lastBezierPoints = koefBezier;
        lastPoints = points;

        System.out.println(sb.toString());
        return sb.toString();
    }

    public static String formatPolinomial(double[] koefisien) {
        StringBuilder sb = new StringBuilder();
        int derajat = koefisien.length - 1;
        boolean first = true;
        for (int i = derajat; i >= 0; i--) {
            double coef = koefisien[i];
            if (Math.abs(coef) < 1e-10)
                continue;
            if (!first) {
                if (coef > 0) {
                    sb.append(" + ");
                } else {
                    sb.append(" - ");
                    coef = -coef;
                }
            } else {
                if (coef < 0) {
                    sb.append("-");
                    coef = -coef;
                }
                first = false;
            }

            if (Math.abs(coef - 1.0) > 1e-10 || i == 0) {
                if (Math.abs(coef - Math.round(coef)) < 1e-10) {
                    sb.append(String.format(Locale.US, "%.0f", coef));
                } else {
                    sb.append(String.format(Locale.US, "%.3f", coef));
                }
            }

            if (i > 0) {
                sb.append("x");
                if (i > 1) {
                    sb.append("^").append(i);
                }
            }
        }

        return sb.length() == 0 ? "0" : sb.toString();
    }

    public static String evaluasiPolinom(double[] koefisien, double x) {
        double hasil = 0.0;
        for (int i = 0; i < koefisien.length; i++) {
            hasil += koefisien[i] * Math.pow(x, i);
        }
        return String.format("P(%.3f) = %.3f\n", x, hasil);
    }

    public static String evaluasiSplinaBezier(double xEval) {
        if (lastBezierPoints == null || lastPoints == null) {
            return "ERROR: Splina Bezier belum diselesaikan. Jalankan interpolasi splina terlebih dahulu.\n";
        }

        double[][] koef = lastBezierPoints;
        double[][] points = lastPoints;

        double xMin = points[0][0];
        double xMax = points[points.length - 1][0];

        if (xEval < xMin - 1e-9 || xEval > xMax + 1e-9) {
            return String.format(Locale.US, "Nilai x=%.3f berada di luar rentang titik data [%.3f, %.3f].\n", xEval,
                    xMin,
                    xMax);
        }

        int segmen = -1;
        double t = 0.0;
        for (int i = 0; i < koef.length; i++) {
            double xI = koef[i][0];
            double xIPlus1 = koef[i][6];
            double hI = xIPlus1 - xI;

            if (xEval >= xI - 1e-9 && xEval < xIPlus1 - 1e-9) {
                segmen = i;
                t = (xEval - xI) / hI;
                break;
            }
        }
        if (segmen == -1 && Math.abs(xEval - xMax) < 1e-9) {
            segmen = koef.length - 1;
            t = 1.0;
        }

        if (segmen == -1) {
            return "ERROR: Tidak dapat menemukan segmen yang sesuai.\n";
        }

        double P0y = koef[segmen][1];
        double P1y = koef[segmen][3];
        double P2y = koef[segmen][5];
        double P3y = koef[segmen][7];

        double oneMinusT = 1.0 - t;

        double B0 = Math.pow(oneMinusT, 3);
        double B1 = 3.0 * t * Math.pow(oneMinusT, 2);
        double B2 = 3.0 * Math.pow(t, 2) * oneMinusT;
        double B3 = Math.pow(t, 3);

        double resultY = P0y * B0 + P1y * B1 + P2y * B2 + P3y * B3;

        StringBuilder sb = new StringBuilder();
        sb.append("Evaluasi pada segmen Bezier S_").append(segmen).append(" (t=")
                .append(String.format(Locale.US, "%.3f", t))
                .append("):\n");
        sb.append(String.format(Locale.US, "S(%.3f) = %.3f\n", xEval, resultY));
        return sb.toString();
    }

    public static Matrix buatMatriksVandermonde(double[][] points) {
        int n = points.length;
        double[][] augmented = new double[n][n + 1];

        System.out.println("Membuat matriks Vandermonde dari " + n + " titik:");
        for (int i = 0; i < n; i++) {
            double x = points[i][0];
            double y = points[i][1];
            System.out.println("Titik " + (i + 1) + ": (" + x + ", " + y + ")");

            for (int j = 0; j < n; j++) {
                augmented[i][j] = Math.pow(x, j);
            }
            augmented[i][n] = y;
        }

        return new Matrix(augmented);
    }

    public static Matrix buatMatriksSplina(double[][] points) {
        int n = points.length;
        if (n < 3) {
            return null;
        }

        int size = n - 2;
        double[][] augmented = new double[size][size + 1];

        System.out
                .println(
                        "\nMembuat matriks SPL untuk turunan D_1 hingga D_" + (n - 2) + " (Bezier Clamped/Natural):");

        for (int i = 1; i <= n - 2; i++) {

            double hIMinus1 = points[i][0] - points[i - 1][0];
            double hI = points[i + 1][0] - points[i][0];

            if (i > 1) {
                augmented[i - 1][i - 2] = hIMinus1;
            }

            augmented[i - 1][i - 1] = 2.0 * (hIMinus1 + hI);

            if (i < n - 2) {
                augmented[i - 1][i] = hI;
            }

            double forwardDiff = (points[i + 1][1] - points[i][1]) / hI;
            double backwardDiff = (points[i][1] - points[i - 1][1]) / hIMinus1;

            double rhs = 3.0 * (hIMinus1 * forwardDiff + hI * backwardDiff);
            augmented[i - 1][size] = rhs;
        }
        System.err.println(Matrix.matrixToString(new Matrix(augmented)));
        return new Matrix(augmented);
    }
}

// class Main {
// public static void main(String[] args) {
// double[][] points = {
// { 1, 1 },
// { 2, 4 },
// { 3, 9 },
// { 4, 16 },
// { 5, 25 }
// };

// Matrix m = InterpolasiSolver.buatMatriksSplina(points);
// }
// }