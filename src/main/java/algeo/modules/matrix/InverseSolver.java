package algeo.modules.matrix;

import java.util.Locale;

public class InverseSolver {

    public static void printAugmentedMatrix(Matrix augmented) {
        int n = augmented.getBaris(); // Ukuran matriks asli
        String matriksAsString = Matrix.matrixToString(augmented);
        String formatted = matriksAsString.replaceAll("(?m)^(\\[(?:\\s*\\S+){" + n + "})", "$1  |");

        System.out.println(formatted);
    }

    public static Matrix createSubmatrix(Matrix M, int removedRow, int removedCol) {
        int n = M.getBaris();
        Matrix subMatrix = new Matrix(n - 1, n - 1);
        int r = 0;
        for (int i = 0; i < n; i++) {
            if (i == removedRow)
                continue;
            int c = 0;
            for (int j = 0; j < n; j++) {
                if (j == removedCol)
                    continue;
                subMatrix.setElement(r, c, M.getElement(i, j));
                c++;
            }
            r++;
        }
        return subMatrix;
    }

    public static Matrix transpose(Matrix M) {
        int n = M.getBaris();
        int m = M.getKolom();
        Matrix transposed = new Matrix(m, n);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                transposed.setElement(j, i, M.getElement(i, j));
            }
        }
        return transposed;
    }

    public static Matrix inverseMetodeAugment(Matrix M) {
        int n = M.getBaris();
        int m = M.getKolom();
        if (n != m) {
            throw new IllegalArgumentException("Matrix harus berbentuk persegi (NxN).");
        }

        // Membuat matriks augmented [M|I]
        Matrix augmented = new Matrix(n, 2 * n);
        Matrix identitas = Matrix.identitas(n);

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                augmented.setElement(i, j, M.getElement(i, j));
                augmented.setElement(i, j + n, identitas.getElement(i, j));
            }
        }
        System.out.println("Matriks Augmented Awal [M | I]:");
        printAugmentedMatrix(augmented);
        System.out.println("----------------------------------------");

        // Proses eliminasi Gauss-Jordan
        for (int i = 0; i < n; i++) {
            // Apabila belum ada leading 1 di baris i kolom i
            if (augmented.getElement(i, i) != 1) {
                // Cari pivot dan menukar baris
                int pivotRow = Matrix.cariPivotBaris(augmented, i);
                if (pivotRow != i) {
                    System.out.println(String.format("\n-> Tukar R%d dengan R%d", i + 1, pivotRow + 1));
                    Matrix.tukarBaris(augmented, i, pivotRow);
                    printAugmentedMatrix(augmented);
                }
                // Menjadikan elemen pivot = 1
                double pivot = augmented.getElement(i, i);
                if (Math.abs(pivot) < 1e-10) {
                    throw new IllegalArgumentException("Matrix bersifat singular dan tidak memiliki invers.");
                }
                System.out.println(String.format(Locale.US, "\n-> R%d / %.3f", i + 1, pivot));
                for (int j = i; j < 2 * n; j++) {
                    augmented.setElement(i, j, augmented.getElement(i, j) / pivot);
                }
                printAugmentedMatrix(augmented);
            }

            // Membuat elemen di kolom pivot selain di baris i menjadi 0
            for (int k = 0; k < n; k++) {
                if (k != i) {
                    double factor = augmented.getElement(k, i);
                    System.out.println(String.format(Locale.US, "\n-> R%d - (%.3f * R%d)", k + 1, factor, i + 1));
                    for (int j = i; j < 2 * n; j++) {
                        double value = augmented.getElement(k, j) - factor * augmented.getElement(i, j);
                        augmented.setElement(k, j, value);
                    }
                    printAugmentedMatrix(augmented);
                }
            }
            System.out.println("----------------------------------------");
        }

        Matrix inverse = new Matrix(n, n);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                inverse.setElement(i, j, augmented.getElement(i, j + n));
            }
        }
        return inverse;
    }

    public static Matrix inverseMetodeAdjoin(Matrix M) {
        int n = M.getBaris();
        int m = M.getKolom();
        if (n != m) {
            throw new IllegalArgumentException("Matrix harus berbentuk persegi (NxN).");
        }

        double determinan = DeterminanSolver.ekspansiKofaktor(M);
        System.out.println(String.format("\n-> Determinan dari matriks di atas adalah %.3f", determinan));
        if (Math.abs(determinan) < 1e-10) {
            throw new IllegalArgumentException("Determinannya 0, matriks tidak memiliki inverse.");
        }

        Matrix matriksKofaktor = new Matrix(n, n);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.println(String.format(Locale.US, "\n>> Menghitung Kofaktor C(%d,%d)", i + 1, j + 1));
                Matrix subMatrix = createSubmatrix(M, i, j);
                System.out.println("Submatriks Minor M(" + (i + 1) + "," + (j + 1) + ") (dibuat dengan menghapus baris "
                        + (i + 1) + " dan kolom " + (j + 1) + "):");
                System.out.println(Matrix.matrixToString(subMatrix));
                double minor = DeterminanSolver.rekursifKofaktor(subMatrix);
                System.out.println(
                        String.format(Locale.US, "Minor M(%d,%d) = det(Submatriks) = %.3f", i + 1, j + 1, minor));
                double sign = ((i + j) % 2 == 0) ? 1 : -1;
                System.out.println(String.format(Locale.US, "Tanda = (-1)^(%d+%d) = %d", i + 1, j + 1, (int) sign));
                double kofaktor = sign * minor;
                System.out.println(
                        String.format(Locale.US, "Kofaktor C(%d,%d) = Tanda * Minor = %.3f", i + 1, j + 1, kofaktor));
                matriksKofaktor.setElement(i, j, kofaktor);
            }
        }
        System.out.println("\n Hasil Matriks Kofaktor:");
        System.out.println(Matrix.matrixToString(matriksKofaktor));

        Matrix matriksAdjoin = transpose(matriksKofaktor);
        System.out.println("\n Melakukan tranpose pada Matriks Kofaktor");
        System.out.println(Matrix.matrixToString(matriksAdjoin));

        Matrix inverse = new Matrix(n, n);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                inverse.setElement(i, j, matriksAdjoin.getElement(i, j) / determinan);
            }
        }

        return inverse;
    }
}
