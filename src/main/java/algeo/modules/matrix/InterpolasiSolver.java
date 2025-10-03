package algeo.modules.matrix;

public class InterpolasiSolver {
    private Matrix polinomial;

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

        saveData.append("\n===Hasil Interpolasi Polinom===\n");
        saveData.append("P(x) = ").append(formatPolinomial(solusi)).append("\n");

        System.out.println(sb.toString());
        return solusi;
    }

    public String interpolasiSplinaBezierKubik() {
        // TODO: Implementasi interpolasi splina Bezier kubik
        throw new UnsupportedOperationException("Interpolasi Splina Bezier Kubik belum diimplementasi.");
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
                    sb.append(String.format("%.0f", coef));
                } else {
                    sb.append(String.format("%.3f", coef));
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
            augmented[i][n] = y; // Kolom terakhir = y
        }

        return new Matrix(augmented);
    }

    public static Matrix buatMatriksSplina(double[][] points) {
        int n = points.length;

    }
}

// class Main {
// public static void main(String[] args) {
// double[][] points = {
// { 1, 1 },
// { 2, 4 },
// { 3, 9 }
// };

// System.out.println("=== INTERPOLASI POLINOM ===");
// Matrix mat = InterpolasiSolver.buatMatriksVandermonde(points);
// InterpolasiSolver solver = new InterpolasiSolver(mat);
// double[] koefisien = solver.interpolasiPolinom();
// while (true) {
// try {
// Scanner sc = new Scanner(System.in);
// System.out.print("Masukkan nilai x untuk evaluasi polinom: ");
// double x = sc.nextDouble();
// System.out.println(InterpolasiSolver.evaluasiPolinom(koefisien, x));
// } catch (Exception e) {
// System.out.println("Input tidak valid. Program dihentikan.");
// break;
// }
// }
// }
// }