// package algeo;

// import java.util.Scanner;
// import java.io.FileWriter;
// import java.io.IOException;

// import algeo.modules.*;
// import algeo.modules.matrix.*;

// public class App {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in); // cuma sekali buat semua input

//         while (true) {
//             try {
//                 boolean isSave = false;
//                 System.out.println("=== TBA System ===");
//                 System.out.println("Pilih modul yang ingin digunakan:");
//                 System.out.println("1. SPL (Sistem Persamaan Linear)");
//                 System.out.println("2. Determinan");
//                 System.out.println("3. Inverse Matriks");
//                 System.out.println("4. Interpolasi");
//                 System.out.println("5. Regresi Linier Berganda");
//                 System.out.println("6. Keluar");
//                 System.out.print("Masukkan perintah: ");

//                 if (!sc.hasNextLine()) {
//                     System.out.println("Input tertutup. Keluar dari program.");
//                     break;
//                 }
//                 String command = sc.nextLine().trim();
//                 StringBuilder saveData = new StringBuilder();
//                 if (command.equalsIgnoreCase("1") || command.equalsIgnoreCase("SPL")) {
//                     System.out.println("=== Modul SPL ===");
//                     System.out.println("Pilih metode penyelesaian SPL:");
//                     System.out.println("1. Metode Eliminasi Gauss");
//                     System.out.println("2. Metode Eliminasi Gauss-Jordan");
//                     System.out.println("3. Metode Cramer");
//                     System.out.println("4. Metode Matriks Balikan");
//                     System.out.print("Masukkan Tipe SPL: ");

//                     if (!sc.hasNextLine()) {
//                         System.out.println("Input tertutup. Kembali ke menu utama.");
//                         continue;
//                     }
//                     String splType = sc.nextLine().trim();

//                     if (splType.equals("1")) {
//                         saveData.append("=== SPL Metode Eliminasi Gauss ===\n\n");
//                         saveData.append("=== Input ===\n");
//                         Matrix augmented = Input.inputSPL(sc, saveData);
//                         if (augmented == null) {
//                             System.out.println("Input SPL gagal. Kembali ke menu utama.");
//                             continue;
//                         }
//                         System.out.println(SPLSolver.eliminasiGauss(augmented, saveData));
//                         isSave = true;
//                     } else if (splType.equals("2")) {
//                         saveData.append("=== SPL Metode Eliminasi Gauss-Jordan ===\n\n");
//                         saveData.append("=== Input ===\n");
//                         Matrix augmented = Input.inputSPL(sc, saveData);
//                         if (augmented == null) {
//                             System.out.println("Input SPL gagal. Kembali ke menu utama.");
//                             continue;
//                         }
//                         System.out.println(SPLSolver.eliminasiGaussJordan(augmented, saveData));
//                         isSave = true;

//                     } else if (splType.equals("3")) {
//                         saveData.append("=== SPL Metode Cramer ===\n\n");
//                         System.out.println("Metode Cramer dipilih.");
//                         System.out.println("Pilih metode pencarian determinan: ");
//                         System.out.println("1. Metode Reduksi Baris");
//                         System.out.println("2. Metode Ekspansi Kofaktor");
//                         System.out.print("Masukkan Tipe Determinan: ");
//                         if (!sc.hasNextLine()) {
//                             System.out.println("Input tertutup. Kembali ke menu utama.");
//                             continue;
//                         }
//                         String detType = sc.nextLine().trim();
//                         if (!detType.equals("1") && !detType.equals("2")) {
//                             System.out.println("Perintah tidak valid. Kembali ke menu utama.");
//                             continue;
//                         }
//                         ;
//                         boolean proceed;
//                         if (detType.equals("1")) {
//                             System.out.println("Metode Reduksi Baris dipilih untuk pencarian determinan.");
//                             proceed = false;
//                         } else {
//                             System.out.println("Metode Ekspansi Kofaktor dipilih untuk pencarian determinan.");
//                             proceed = true;
//                         }

//                         saveData.append("=== Input ===\n");
//                         Matrix augmented = Input.inputSPL(sc, saveData);
//                         if (augmented == null) {
//                             System.out.println("Input SPL gagal. Kembali ke menu utama.");
//                             continue;
//                         }
//                         try {
//                             System.out.println(SPLSolver.kaidahCramer(augmented, proceed, saveData));
//                             isSave = true;
//                         } catch (Exception e) {
//                             System.out.println("Error: " + e.getMessage());
//                             continue;
//                         }

//                     } else if (splType.equals("4")) {
//                         saveData.append("=== SPL Metode Matriks Balikan ===\n\n");
//                         System.out.println("Metode Matriks Balikan dipilih.");
//                         saveData.append("=== Input ===\n");
//                         Matrix augmented = Input.inputSPL(sc, saveData);
//                         if (augmented == null) {
//                             System.out.println("Input SPL gagal. Kembali ke menu utama.");
//                             continue;
//                         }

//                         try {
//                             SPLSolver.metodeMatriksBalikan(augmented, saveData);
//                             isSave = true;
//                         } catch (IllegalArgumentException e) {
//                             System.out.println("Error: " + e.getMessage());
//                             continue;
//                         }

//                     } else {
//                         System.out.println("Perintah tidak valid. Kembali ke menu utama.");
//                         continue;
//                     }

//                 } else if (command.equals("2") || command.equalsIgnoreCase("Determinan")) {
//                     System.out.println("=== Modul Determinan ===");
//                     System.out.println("Pilih metode penyelesaian Determinan:");
//                     System.out.println("1. Metode Reduksi Baris");
//                     System.out.println("2. Metode Ekspansi Kofaktor");
//                     System.out.print("Masukkan Tipe Determinan: ");

//                     if (!sc.hasNextLine()) {
//                         System.out.println("Input tertutup. Kembali ke menu utama.");
//                         continue;
//                     }

//                     String detType = sc.nextLine().trim();
//                     if (detType.equals("1")) {
//                         saveData.append("=== Determinan Metode Reduksi Baris ===\n\n");
//                         saveData.append("===Input ===\n");
//                         Matrix A = Input.inputInverseDeterminan(sc, saveData);
//                         if (A == null) {
//                             System.out.println("Input Matriks gagal. Kembali ke menu utama.");
//                             continue;
//                         }
//                         try {
//                             DeterminanSolver.DeterminantResult result = DeterminanSolver.langkahReduksiBaris(A,
//                                     saveData);
//                             result.displayLangkah();
//                             isSave = true;
//                         } catch (Exception e) {
//                             System.out.println("Error: " + e.getMessage());
//                             continue;
//                         }
//                     } else if (detType.equals("2")) {
//                         saveData.append("=== Determinan Metode Ekpansi Kofaktor Baris ===\n\n");
//                         saveData.append("=== Input ===\n");
//                         Matrix A = Input.inputInverseDeterminan(sc, saveData);
//                         if (A == null) {
//                             System.out.println("Input Matriks gagal. Kembali ke menu utama.");
//                             continue;
//                         }
//                         try {
//                             DeterminanSolver.DeterminantResult result = DeterminanSolver.langkahEkspansiKofaktor(A,
//                                     saveData);
//                             result.displayLangkah();
//                             isSave = true;
//                         } catch (Exception e) {
//                             System.out.println("Error: " + e.getMessage());
//                             continue;
//                         }
//                     } else {
//                         System.out.println("Perintah tidak valid. Kembali ke menu utama.");
//                         continue;
//                     }
//                 } else if (command.equals("3") || command.equalsIgnoreCase("Inverse")) {
//                     System.out.println("=== Modul Inverse Matriks ===");
//                     System.out.println("Pilih metode penyelesaian Invers:");
//                     System.out.println("1. Metode Augment");
//                     System.out.println("2. Metode Adjoin");
//                     System.out.print("Masukkan Tipe Invers: ");

//                     if (!sc.hasNextLine()) {
//                         System.out.println("Input tertutup. Kembali ke menu utama.");
//                         continue;
//                     }

//                     String detType = sc.nextLine().trim();
//                     if (detType.equals("1")) {
//                         saveData.append("=== Inverse Metode Augment ===\n\n");
//                         saveData.append("=== Input ===\n");
//                         Matrix A = Input.inputInverseDeterminan(sc, saveData);
//                         if (A == null) {
//                             System.out.println("Input Matriks gagal. Kembali ke menu utama.");
//                             continue;
//                         }
//                         try {
//                             Matrix result = InverseSolver.inverseMetodeAugment(A);
//                             if (result != null) {
//                                 System.out.println("\nMatriks Hasil Invers:");
//                                 System.out.println(Matrix.matrixToString(result));
//                                 saveData.append("\n=== Matriks Hasil Invers Metode Augment ===\n");
//                                 saveData.append(Matrix.matrixToString(result));
//                                 isSave = true;
//                             }
//                         } catch (Exception e) {
//                             System.out.println("Error: " + e.getMessage());
//                             saveData.append("\n" + e.getMessage());
//                         }
//                     } else if (detType.equals("2")) {
//                         saveData.append("=== Inverse Metode Adjoint ===\n\n");
//                         saveData.append("=== Input ===\n");
//                         Matrix A = Input.inputInverseDeterminan(sc, saveData);
//                         if (A == null) {
//                             System.out.println("Input Matriks gagal. Kembali ke menu utama.");
//                             continue;
//                         }
//                         try {
//                             Matrix result = InverseSolver.inverseMetodeAdjoin(A);
//                             if (result != null) {
//                                 System.out.println("\nMatriks Hasil Invers:");
//                                 System.out.println(Matrix.matrixToString(result));
//                                 saveData.append("\n=== Matriks Hasil Invers Metode Adjoin ===\n");
//                                 saveData.append(Matrix.matrixToString(result));
//                                 isSave = true;
//                             }
//                         } catch (Exception e) {
//                             System.out.println("Error: " + e.getMessage());
//                             continue;
//                         }
//                     } else {
//                         System.out.println("Perintah tidak valid. Kembali ke menu utama.");
//                         continue;
//                     }
//                 } else if (command.equals("4") || command.equalsIgnoreCase("Interpolasi")) {
//                     System.out.println("=== Modul Interpolasi ===");
//                     System.out.println("Pilih metode penyelesaian Interpolasi:");
//                     System.out.println("1. Metode Interpolasi Polinom");
//                     System.out.println("2. Metode Berzier Kubik (Coming Soon)");
//                     System.out.print("Masukkan Tipe Interpolasi: ");
//                     if (!sc.hasNextLine()) {
//                         System.out.println("Input tertutup. Kembali ke menu utama.");
//                         continue;
//                     }
//                     String interpType = sc.nextLine().trim();
//                     if (interpType.equals("1")) {
//                         saveData.append("=== Interpolasi Metode Polinom ===\n\n");
//                         saveData.append("=== Input ===\n");

//                         double[] range = new double[2];

//                         Matrix A = Input.inputInterpolasi(sc, range, saveData);

//                         saveData.append("[" + range[0] + "," + range[1] + "]\n");
//                         if (A == null) {
//                             System.out.println("Input Matriks gagal. Kembali ke menu utama.");
//                             continue;
//                         }
//                         InterpolasiSolver solver = new InterpolasiSolver(A);
//                         double[] koefisien = solver.interpolasiPolinom(saveData);

//                         while (true) {
//                             try {
//                                 System.out.print(
//                                         "Masukkan nilai x untuk evaluasi polinom (atau ketik 'exit' untuk kembali): ");
//                                 if (!sc.hasNextLine()) {
//                                     System.out.println("Input tertutup. Kembali ke menu utama.");
//                                     break;
//                                 }
//                                 String line = sc.nextLine().trim();
//                                 if (line.equalsIgnoreCase("exit")) {
//                                     break;
//                                 }
//                                 double x = Double.parseDouble(line);
//                                 if (x < range[0] || x > range[1]) {
//                                     System.out.println("Nilai X diluar domain batas interpolasi : [" + range[0] + ","
//                                             + range[1] + "]\n");
//                                     break;
//                                 }
//                                 System.out.println(InterpolasiSolver.evaluasiPolinom(koefisien, x));
//                             } catch (Exception e) {
//                                 System.out.println("Input tidak valid. Silakan coba lagi.");
//                             }
//                         }
//                         isSave = true;
//                     } else if (interpType.equals("2")) {
//                         saveData.append("=== Interpolasi Metode Splina Berzier Kubik ===\n\n");
//                         saveData.append("=== Input ===\n");
//                         double[][] points = Input.inputTitikSplina(sc, saveData);

//                         if (points != null) {
//                             InterpolasiSolver solver = new InterpolasiSolver(null);
//                             solver.interpolasiSplinaBezierKubik(points, saveData);
//                         }

//                         while (true) {
//                             try {
//                                 System.out.print(
//                                         "Masukkan nilai x untuk evaluasi splina (atau ketik 'exit' untuk kembali): ");
//                                 if (!sc.hasNextLine()) {
//                                     System.out.println("Input tertutup. Kembali ke menu utama.");
//                                     break;
//                                 }
//                                 String line = sc.nextLine().trim();
//                                 if (line.equalsIgnoreCase("exit")) {
//                                     break;
//                                 }
//                                 double x = Input.parseToken(line);

//                                 System.out.println(InterpolasiSolver.evaluasiSplinaBezier(x));
//                             } catch (Exception e) {
//                                 System.out.println("Input tidak valid. Silakan coba lagi.");
//                             }
//                         }
//                         isSave = true;
//                     } else {
//                         System.out.println("Perintah tidak valid. Kembali ke menu utama.");
//                         continue;
//                     }
//                 } else if (command.equals("5") || command.equalsIgnoreCase("Regresi")) {
//                     System.out.println("=== Modul Regresi Linier Berganda ===");
//                 } else if (command.equals("6") || command.equalsIgnoreCase("exit")) {
//                     System.out.println("Keluar dari TBA System.");
//                     break;
//                 } else {
//                     System.out.println("Perintah tidak valid. Silakan coba lagi.");
//                 }

//                 System.out.println();
//                 System.out.println("Apakah anda ingin menyimpan data? [Y / n] : ");
//                 String save = sc.nextLine();
//                 if (isSave) {
//                     if (save.equalsIgnoreCase("Y")) {
//                         System.out.println("Masukkan nama file yang akan di simpan : ");
//                         String filename = sc.nextLine();
//                         if (!filename.endsWith(".txt")) {
//                             filename += ".txt";
//                         }
//                         try (FileWriter writer = new FileWriter(filename)) {
//                             writer.write(saveData.toString());
//                             System.out.println("Data berhasil disimpan ke file: " + filename);
//                         } catch (IOException e) {
//                             System.out.println("Terjadi error saat menyimpan file: " + e.getMessage());
//                         }
//                     }
//                 }
//             } catch (Exception e) {
//                 System.out.println("Error: " + e.getMessage());
//                 break;
//             }
//         }
//         sc.close();
//     }
// }

// // ====== MAIN GUI EXAMPLE ======
// // Be sure to uncoment the section below and follow the steps written in README

// // import javafx.application.Application;
// // import javafx.scene.Scene;
// // import javafx.scene.control.Label;
// // import javafx.stage.Stage;
// // public class App extends Application {

// // @Override
// // public void start(Stage stage) {
// // ModuleContoh m = new ModuleContoh();

// // Label label = new Label("Hello JavaFX from Algeo 1!");
// // Scene scene = new Scene(label, 300, 200);

// // stage.setTitle("Matrix Calculator");
// // stage.setScene(scene);
// // stage.show();
// // }

// // public static void main(String[] args) {
// // launch(args);
// // }
// // }












package algeo;

import algeo.modules.matrix.Matrix;
import algeo.modules.matrix.*; // Pastikan nama package sesuai

public class App {

    public static void main(String[] args) {
        try {
            // --- Langkah 1: Siapkan Data ---
            // Data diambil dari beberapa baris contoh kasus pertumbuhan alga.
            // Kolom: Light(x1), Temperature(x2), pH(x3), Population(y)
            double[][] data = {
                {0.1, 0.61},
                {0.4, 0.92},
                {0.5, 0.99},
                {0.7, 1.52},
                {0.7, 1.47},
                {0.9, 2.03}

                // Menambahkan lebih banyak data akan meningkatkan akurasi model
            };
            
            // Buat objek Matrix dari data mentah
            Matrix dataMatrix = new Matrix(data);
            
            // Tentukan derajat polinomial (sesuai soal adalah 3, kita coba 2 untuk tes)
            int derajat = 1;

            // System.out.println("=== Menjalankan Regresi Polinomial Berganda ===");
            // System.out.println("Jumlah data: " + dataMatrix.getBaris());
            // System.out.println("Jumlah variabel independen: " + (dataMatrix.getKolom() - 1));
            // System.out.println("Derajat polinomial: " + derajat);
            
            // --- Langkah 2: Panggil Solver ---
            RegresiSolver.regresiPolinomialBerganda(dataMatrix, derajat);

        } catch (Exception e) {
            // Menangkap error jika matriks tidak bisa di-inverse atau masalah lain
            System.err.println("\n--- TERJADI ERROR ---");
            System.err.println(e.getMessage());
            e.printStackTrace(); // Untuk debugging
        }
    }
}