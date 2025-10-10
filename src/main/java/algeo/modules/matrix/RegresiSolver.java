package algeo.modules.matrix;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import java.util.Collections;

public class RegresiSolver {

    public static List<int[]> generateKombinasiExp(int n, int derajat) {
        List<int[]> kombinasi = new ArrayList<>();
        int[] currentKombinasi = new int[n];
        generateKombinasiRec(0, derajat, currentKombinasi, kombinasi);
        Collections.sort(kombinasi, (a, b) -> {
            int sumA = 0;
            for (int x : a)
                sumA += x;
            int sumB = 0;
            for (int y : b)
                sumB += y;
            if (sumA != sumB)
                return Integer.compare(sumA, sumB);
            for (int i = 0; i < a.length; i++) {
                if (a[i] != b[i])
                    return Integer.compare(b[i], a[i]);
            }
            return 0;
        });
        return kombinasi;
    }

    public static void generateKombinasiRec(int index, int derajat, int[] currentKombinasi, List<int[]> kombinasi) {
        if (index == currentKombinasi.length) {
            kombinasi.add(currentKombinasi.clone());
            return;
        }

        for (int i = 0; i <= derajat; i++) {
            currentKombinasi[index] = i;
            generateKombinasiRec(index + 1, derajat - i, currentKombinasi, kombinasi);
        }
    }

    public static String buildEquationString(Matrix beta, List<int[]> termExponents) {
        StringBuilder sb = new StringBuilder();
        sb.append("y = ");

        for (int i = 0; i < beta.getBaris(); i++) {
            double koefisien = beta.getElement(i, 0);
            int[] pangkat = termExponents.get(i);

            if (Math.abs(koefisien) < 1e-10) {
                continue;
            }

            if (i == 0) {
                sb.append(String.format(Locale.US, "%.3f", koefisien));
            } else {
                if (koefisien > 0) {
                    sb.append(" + ");
                    sb.append(String.format(Locale.US, "%.3f", koefisien));
                } else {
                    sb.append(" - ");
                    sb.append(String.format(Locale.US, "%.3f", Math.abs(koefisien)));
                }
            }

            boolean isIntercept = true;
            for (int j = 0; j < pangkat.length; j++) {
                if (pangkat[j] > 0) {
                    isIntercept = false;
                    sb.append("*x" + (j + 1));
                    if (pangkat[j] > 1) {
                        sb.append("^" + pangkat[j]);
                    }
                }
            }
            sb.append(" ");
        }
        return sb.toString();
    }

    public static class RegressionResult {
        public Matrix beta;
        public List<int[]> termExponents;
        public String equation;

        public RegressionResult(Matrix b, List<int[]> t, String eq) {
            beta = b;
            termExponents = t;
            equation = eq;
        }
    }

    public static RegressionResult regresiPolinomialBerganda(Matrix M, int derajat) {

        System.out.println("\n=====Mencari Regresi Polinomial Berganda=====");
        System.out.println("Jumlah data: " + M.getBaris());
        System.out.println("Jumlah variabel independen: " + (M.getKolom() - 1));
        System.out.println("Derajat regresi: " + derajat);
        System.out.println(
                "\nMembentuk matriks augmented data, dengan jumlah baris sebanyak data dan jumlah kolom sebanyak variable independen + 1 (variabel dependen)");
        System.out.println("Matriks Augmented Data:");
        System.out.println(Matrix.matrixToString(M));
        System.out.println("\nMembentuk persamaan matriks XT X Res = XT Y");
        System.out.println("Y adalah matriks data variable dependen (kolom terakhir matriks augmented data)");
        System.out.println(
                "X adalah matriks yang berisi semua kombinasi variable independen (selain kolom terakhir) dengan pangkat 0 sampai derajat");

        int nX = M.getBaris();
        int banyakVariabel = M.getKolom() - 1;
        List<int[]> kombinasi = generateKombinasiExp(banyakVariabel, derajat);
        int mX = kombinasi.size();

        Matrix X = new Matrix(nX, mX);
        Matrix Y = new Matrix(nX, 1);

        System.out.println("\nMatriks Y:");
        for (int i = 0; i < nX; i++) {
            Y.setElement(i, 0, M.getElement(i, M.getKolom() - 1));
        }
        System.out.println(Matrix.matrixToString(Y));

        System.out.println("\nMatriks X: ");
        for (int i = 0; i < nX; i++) {
            for (int j = 0; j < mX; j++) {
                int[] pangkat = kombinasi.get(j);
                double nilaiSuku = 1.0;
                for (int k = 0; k < banyakVariabel; k++) {
                    double nilaiX = M.getElement(i, k);
                    nilaiSuku *= Math.pow(nilaiX, pangkat[k]);
                }
                X.setElement(i, j, nilaiSuku);
            }
        }
        System.out.println(Matrix.matrixToString(X));
        System.out.println("=====Daftar Suku Polinomial (Kolom Matriks X)=====");
        for (int j = 0; j < mX; j++) {
            int[] pangkat = kombinasi.get(j);
            StringBuilder suku = new StringBuilder();
            boolean isIntercept = true;

            for (int k = 0; k < banyakVariabel; k++) {
                if (pangkat[k] > 0) {
                    isIntercept = false;
                    if (suku.length() > 0) {
                        suku.append("*");
                    }
                    suku.append("x").append(k + 1);
                    if (pangkat[k] > 1) {
                        suku.append("^").append(pangkat[k]);
                    }
                }
            }

            if (isIntercept) {
                System.out.println("Kolom " + j + ": 1");
            } else {
                System.out.println("Kolom " + j + ": " + suku.toString());
            }
        }
        System.out.println("");

        System.out.println("\nMatriks X Transpose: ");
        Matrix XT = Matrix.transpose(X);
        System.out.println(Matrix.matrixToString(XT));

        System.out.println("\nPerkalian Matriks XT X: ");
        Matrix XTX = Matrix.kali(XT, X);
        System.out.println(Matrix.matrixToString(XTX));

        System.out.println("\nMembentuk persamaan Res = (XT X)^-1 (XT Y)");
        System.out.println("Res adalah matriks yang berisi koefisien dari masing-masing suku polinomial");

        System.out.println("\nInverse Matriks (XT X): ");
        Matrix XTXInv = InverseSolver.inverseMetodeAugment(XTX);
        System.out.println(Matrix.matrixToString(XTXInv));

        System.out.println("\nPerkalian Matriks XT Y: ");
        Matrix XTY = Matrix.kali(XT, Y);
        System.out.println(Matrix.matrixToString(XTY));

        System.out.println("\nPerkalian Matriks (XT X)^-1 (XT Y): ");
        Matrix Res = Matrix.kali(XTXInv, XTY);
        System.out.println(Matrix.matrixToString(Res));

        System.out.println("\nPersamaan Regresi Polinomial Berganda: ");
        String persamaan = buildEquationString(Res, kombinasi);
        System.out.println(persamaan);

        return new RegressionResult(Res, kombinasi, persamaan);
    }

    public static void evaluasiModel(Matrix beta, List<int[]> resepSuku, int jumlahVariabel, Scanner sc) {
        while (true) {
            System.out.print("\nApakah Anda ingin mengevaluasi model? (Y/n): ");
            String jawaban = sc.nextLine().trim();

            if (!jawaban.equalsIgnoreCase("Y")) {
                System.out.println("Selesai.");
                break;
            }

            double[] xBaru = new double[jumlahVariabel];
            System.out.println("Masukkan nilai variabel independen yang baru untuk prediksi nilai variabel dependen");
            System.out.println(
                    "Masukkan nilai variabel independen dan variabel dependen yang sama dengan data yang dimiliki untuk menghitung sisaan");
            System.out.println("Masukkan nilai untuk setiap variabel independen:");
            for (int i = 0; i < jumlahVariabel; i++) {
                while (true) {
                    try {
                        System.out.print("Masukkan nilai untuk x" + (i + 1) + ": ");
                        String val = sc.nextLine().replace(',', '.');
                        xBaru[i] = Double.parseDouble(val);
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Input harus berupa angka. Silakan coba lagi.");
                    }
                }
            }

            double yPrediksi = 0;
            for (int i = 0; i < beta.getBaris(); i++) {
                double koefisien = beta.getElement(i, 0);
                int[] pangkat = resepSuku.get(i);

                double nilaiSuku = 1.0;
                for (int k = 0; k < jumlahVariabel; k++) {
                    nilaiSuku *= Math.pow(xBaru[k], pangkat[k]);
                }
                yPrediksi += koefisien * nilaiSuku;
            }

            System.out.println(String.format(Locale.US, "\nHasil Prediksi: %.3f", yPrediksi));

            System.out.print("\n" + //
                    "Masukkan nilai y sesuai dengan data yang dimiliki (kosongkan jika tidak ada):");
            String yAktualStr = sc.nextLine().trim();
            if (!yAktualStr.isEmpty()) {
                try {
                    double yAktual = Double.parseDouble(yAktualStr.replace(',', '.'));
                    double sisaan = yAktual - yPrediksi;
                    System.out.println(String.format(Locale.US, "Nilai y aktual: %.3f", yAktual));
                    System.out.println(String.format(Locale.US, "Nilai Absolut sisaan (mendekati 0 lebih baik): %.3f",
                            Math.abs(sisaan)));
                } catch (NumberFormatException e) {
                    System.out.println("Input y aktual tidak valid, perhitungan sisaan dilewati.");
                }
            }
        }
    }

    // Versi Gui
    public static String evaluasiModel(Matrix beta, List<int[]> termExponents, int numX, double[] xVals,
            String yInput) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== EVALUASI MODEL REGRESI ===\n");

        // Hitung nilai hasil prediksi
        double predictedY = 0;
        for (int i = 0; i < termExponents.size(); i++) {
            int[] term = termExponents.get(i);
            double termValue = 1.0;
            for (int j = 0; j < numX; j++) {
                termValue *= Math.pow(xVals[j], term[j]);
            }
            predictedY += termValue * beta.getElement(i, 0);
        }

        sb.append(String.format("Nilai hasil prediksi f(x) = %.3f\n", predictedY));

        // Jika user memasukkan nilai Y sebenarnya
        if (yInput != null && !yInput.trim().isEmpty()) {
            try {
                double actualY = Double.parseDouble(yInput.trim());
                double sisaan = Math.abs(actualY - predictedY);
                sb.append(String.format("Nilai sebenarnya Y = %.3f\n", actualY));
                sb.append(String.format("sisaan absolut = %.3f\n", sisaan));
            } catch (NumberFormatException e) {
                sb.append("⚠️ Input Y tidak valid, sisaan tidak dapat dihitung.\n");
            }
        } else {
            sb.append("(Tidak ada input Y, sisaan tidak dihitung)\n");
        }

        sb.append("==============================\n");
        return sb.toString();
    }
}
