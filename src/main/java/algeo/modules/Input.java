package algeo.modules;

import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

import algeo.modules.matrix.InterpolasiSolver;
import algeo.modules.matrix.Matrix;
import algeo.modules.matrix.RegresiSolver;

public class Input {
    public static Matrix inputSPL(Scanner sc, StringBuilder saveData) {
        System.out.println("Pilih metode input:");
        System.out.println("1. Manual");
        System.out.println("2. File");
        System.out.print("Masukkan perintah: ");
        String scanner = sc.nextLine();
        if (scanner.equalsIgnoreCase("1") || scanner.equalsIgnoreCase("Manual")) {
            return inputManualSPL(sc, saveData);
        } else if (scanner.equalsIgnoreCase("2") || scanner.equalsIgnoreCase("File")) {
            return inputFileSPL(sc, saveData);
        } else {
            System.out.println("Perintah tidak valid. Kembali ke menu utama.");
            return null;
        }
    }

    public static Matrix inputInverseDeterminan(Scanner sc, StringBuilder saveData) {
        System.out.println("Pilih metode input:");
        System.out.println("1. Manual");
        System.out.println("2. File");
        System.out.print("Masukkan perintah: ");
        String scanner = sc.nextLine();
        if (scanner.equalsIgnoreCase("1") || scanner.equalsIgnoreCase("Manual")) {
            return inputManualInverseDeterminan(sc, saveData);
        } else if (scanner.equalsIgnoreCase("2") || scanner.equalsIgnoreCase("File")) {
            return inputFileInverseDeterminan(sc, saveData);
        } else {
            System.out.println("Perintah tidak valid. Kembali ke menu utama.");
            return null;
        }
    }

    public static Matrix inputInterpolasi(Scanner sc, double[] range, StringBuilder saveData) {
        System.out.println("Pilih metode input:");
        System.out.println("1. Manual");
        System.out.println("2. File");
        System.out.print("Masukkan perintah: ");
        String scanner = sc.nextLine();
        if (scanner.equalsIgnoreCase("1") || scanner.equalsIgnoreCase("Manual")) {
            return inputManualInterpolasiPolinomial(sc, range, saveData);
        } else if (scanner.equalsIgnoreCase("2") || scanner.equalsIgnoreCase("File")) {
            return inputFileInterpolasiPolinomial(sc, range, saveData);
        } else {
            System.out.println("Perintah tidak valid. Kembali ke menu utama.");
            return null;
        }
    }

    public static double[][] inputTitikSplina(Scanner sc, StringBuilder saveData) {
        System.out.println("Pilih metode input titik data (x, y):");
        System.out.println("1. Manual");
        System.out.println("2. File");
        System.out.print("Masukkan perintah: ");
        String scanner = sc.nextLine();

        if (scanner.equalsIgnoreCase("1") || scanner.equalsIgnoreCase("Manual")) {
            return inputManualPoints(sc, saveData);
        } else if (scanner.equalsIgnoreCase("2") || scanner.equalsIgnoreCase("File")) {
            System.out.println("Input dari file untuk interpolasi belum diimplementasikan.");
            return inputFilePoints(sc, saveData);
        } else {
            System.out.println("Perintah tidak valid. Kembali ke menu utama.");
            return null;
        }
    }

    public static RegressionInput inputRegresiPolinomialBerganda(Scanner sc, StringBuilder saveData) {
        System.out.println("Pilih metode input:");
        System.out.println("1. Manual");
        System.out.println("2. File");
        System.out.print("Masukkan perintah: ");
        String pilihan = sc.nextLine();

        if (pilihan.equals("1") || pilihan.equalsIgnoreCase("Manual")) {
            
            Matrix dataMatrix = inputManualRegresiPolinomialBerganda(sc, saveData);
            if (dataMatrix == null) return null;

            // Validasi derajat
            int derajat = -1;
            while (true) {
                System.out.print("\nMasukkan derajat regresi (integer >= 1): ");
                String line = sc.nextLine();
                try {
                    derajat = Integer.parseInt(line.trim());
                    // Validasi p <= n
                    int n = dataMatrix.getBaris();
                    int k = dataMatrix.getKolom() - 1;
                    int p = RegresiSolver.generateKombinasiExp(k, derajat).size();

                    if (p > n) {
                        System.out.println("Error: Derajat terlalu tinggi. Butuh minimal " + p + " data, sementara hanya ada " + n + ".");
                    } else {
                        saveData.append("Derajat: " + derajat + "\n");
                        break; 
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Error: Input bukan integer.");
                }
            }
            return new RegressionInput(dataMatrix, derajat);

        } else if (pilihan.equals("2") || pilihan.equalsIgnoreCase("File")) {
            return inputFileRegresiPolinomialBerganda(sc, saveData); 
        } else {
            System.out.println("Perintah tidak valid.");
            return null;
        }
    }

    public static double[][] inputManualPoints(Scanner sc, StringBuilder saveData) {
        try {
            System.out.print("Masukkan titik (x y) baris demi baris (ketik 'end' untuk selesai):\n");

            List<double[]> points = new ArrayList<>();
            int lineNumber = 0;
            saveData.append("=== Input ===\n");

            while (true) {
                String line = sc.nextLine().trim();

                if (line.equalsIgnoreCase("end")) {
                    break;
                }

                if (line.trim().isEmpty()) {
                    System.out.println("Baris kosong diabaikan.");
                    continue;
                }

                saveData.append(line + "\n");

                lineNumber++;
                String[] tokens = line.split("\\s+");

                if (tokens.length != 2) {
                    System.out.println("Setiap baris harus berisi tepat 2 nilai (x dan y) pada baris " + lineNumber);
                    continue;
                }

                double[] point = new double[2];

                for (int i = 0; i < 2; i++) {
                    point[i] = parseToken(tokens[i]);
                }
                points.add(point);

                if (points.size() > 11) {
                    System.out.println("Input maksimal 12 titik tercapai. Baris berikutnya diabaikan.");
                    break;
                }
            }

            if (points.isEmpty()) {
                System.out.println("Tidak ada data yang dimasukkan.");
                return null;
            }

            int nPoints = points.size();
            // Splina Kubik Natural/Bezier minimal memerlukan 3 titik
            if (nPoints < 3) {
                System.out.println(
                        "Splina Bezier Kubik minimal memerlukan 3 titik data. Ditemukan " + nPoints + " titik.");
                return null;
            }

            double[][] matrixData = new double[nPoints][2];
            for (int i = 0; i < nPoints; i++) {
                matrixData[i] = points.get(i);
            }

            return matrixData;

        } catch (Exception e) {
            System.out.println("Error membaca input manual: " + e.getMessage());
            return null;
        }
    }

    public static double[][] inputFilePoints(Scanner sc, StringBuilder saveData) {
        System.out.println("Masukkan nama file (termasuk ekstensi .txt): ");
        String filename = sc.nextLine().trim();
        System.out.println("Membaca file: " + filename);

        List<double[]> points = new ArrayList<>();
        int lineNumber = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                if (line.isEmpty()) {
                    System.out.println("Baris kosong diabaikan.");
                    continue;
                }

                saveData.append(line + "\n");
                String[] tokens = line.split("\\s+");
                if (tokens.length != 2) {
                    throw new Exception("Setiap baris harus berisi tepat 2 nilai (x dan y) pada baris " + lineNumber);
                }

                double[] point = new double[2];
                for (int i = 0; i < 2; i++) {
                    point[i] = parseToken(tokens[i]);
                }
                points.add(point);

                if (points.size() > 1000) {
                    System.out.println("Input maksimal 1001 baris (1001 Titik) tercapai.");
                    break;
                }
            }

            if (points.isEmpty()) {
                System.out.println("Tidak ada data yang dimasukkan.");
                return null;
            }

            int nPoints = points.size();
            if (nPoints < 3) {
                System.out.println(
                        "Splina Bezier Kubik minimal memerlukan 3 titik data. Ditemukan " + nPoints + " titik.");
                return null;
            }

            double[][] matrixData = new double[nPoints][2];
            for (int i = 0; i < nPoints; i++) {
                matrixData[i] = points.get(i);
            }
            return matrixData;
        } catch (Exception e) {
            System.out.println("Error membaca file: " + e.getMessage());
            return null;
        }
    }

    public static Matrix inputManualInterpolasiPolinomial(Scanner sc, double[] range, StringBuilder saveData) {
        System.out.print("Masukkan titik (x y) baris demi baris (ketik 'end' untuk selesai):\n");

        List<double[]> points = new ArrayList<>();

        int lineNumber = 0;

        try {
            while (true) {
                String line = sc.nextLine().trim();

                if (line.equalsIgnoreCase("end")) {
                    break;
                }

                if (line.trim().isEmpty()) {
                    System.out.println("Baris kosong diabaikan.");
                    continue;
                }

                saveData.append(line + "\n");

                lineNumber++;
                String[] tokens = line.split("\\s+");

                if (tokens.length != 2) {
                    System.out.println("Setiap baris harus berisi tepat 2 nilai (x dan y) pada baris " + lineNumber);
                    continue;
                }

                double[] point = new double[2];

                for (int i = 0; i < 2; i++) {
                    point[i] = parseToken(tokens[i]);
                }
                points.add(point);

                if (lineNumber == 1) {
                    range[0] = point[0];
                    range[1] = point[0];
                } else {
                    if (range[0] > point[0]) {
                        range[0] = point[0];
                    }
                    if (range[1] < point[0]) {
                        range[1] = point[0];
                    }
                }

                if (points.size() > 11) {
                    System.out.println("Input maksimal 11 titik tercapai.");
                    break;
                }
            }

            if (points.isEmpty()) {
                System.out.println("Tidak ada data yang dimasukkan.");
                return null;
            }
            int nPoints = points.size();

            double[][] matrixData = new double[nPoints][2];
            for (int i = 0; i < nPoints; i++) {
                matrixData[i] = points.get(i);
            }

            return InterpolasiSolver.buatMatriksVandermonde(matrixData);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    public static Matrix inputFileInterpolasiPolinomial(Scanner sc, double[] range, StringBuilder saveData) {
        System.out.println("Masukkan nama file (termasuk ekstensi .txt): ");
        String filename = sc.nextLine().trim();
        System.out.println("Membaca file: " + filename);

        List<double[]> points = new ArrayList<>();
        int lineNumber = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                if (line.isEmpty()) {
                    System.out.println("Baris kosong diabaikan.");
                    continue;
                }

                saveData.append(line + "\n");
                String[] tokens = line.split("\\s+");
                if (tokens.length != 2) {
                    throw new Exception("Setiap baris harus berisi tepat 2 nilai (x dan y) pada baris " + lineNumber);
                }

                double[] point = new double[2];
                for (int i = 0; i < 2; i++) {
                    point[i] = parseToken(tokens[i]);
                }
                points.add(point);

                if (lineNumber == 1) {
                    range[0] = point[0];
                    range[1] = point[0];
                } else {
                    if (range[0] > point[0]) {
                        range[0] = point[0];
                    }
                    if (range[1] < point[0]) {
                        range[1] = point[0];
                    }
                }

                if (points.size() > 1000) {
                    System.out.println("Input maksimal 1001 baris (1001 Titik) tercapai.");
                    break;
                }
            }

            if (points.isEmpty()) {
                System.out.println("Tidak ada data yang dimasukkan.");
                return null;
            }

            int nPoints = points.size();
            double[][] matrixData = new double[nPoints][2];
            for (int i = 0; i < nPoints; i++) {
                matrixData[i] = points.get(i);
            }
            return InterpolasiSolver.buatMatriksVandermonde(matrixData);
        } catch (Exception e) {
            System.out.println("Error membaca file: " + e.getMessage());
            return null;
        }
    }

    public static Matrix inputManualSPL(Scanner sc, StringBuilder saveData) {
        System.out.print("Masukkan persamaan baris demi baris (ketik 'end' untuk selesai):\n");

        List<double[]> rows = new ArrayList<>();

        int ekspektasiKolom = -1;
        int lineNumber = 0;

        try {
            while (true) {
                String line = sc.nextLine().trim();
                if (line.equalsIgnoreCase("end")) {
                    break;
                }

                if (line.trim().isEmpty()) {
                    System.out.println("Baris kosong diabaikan.");
                    continue;
                }
                saveData.append(line + "\n");

                lineNumber++;
                String[] tokens = line.split("\\s+");

                if (tokens.length > 11) {
                    System.out.println(
                            "Maksimum 11 kolom (10 variabel + 1 konstanta) diperbolehkan pada baris " + lineNumber);
                    continue;
                }

                if (ekspektasiKolom == -1) {
                    ekspektasiKolom = tokens.length;
                } else if (tokens.length != ekspektasiKolom) {
                    System.out.println("Jumlah kolom tidak konsisten pada baris " + lineNumber + ". Diharapkan "
                            + ekspektasiKolom + " kolom.");
                    return null;
                }

                double[] row = new double[tokens.length];

                for (int i = 0; i < tokens.length; i++) {
                    row[i] = parseToken(tokens[i]);
                }
                rows.add(row);

                if (rows.size() > 11) {
                    System.out.println("Input maksimal 11 baris (11 persamaan) tercapai.");
                    break;
                }
            }

            if (rows.isEmpty()) {
                System.out.println("Tidak ada data yang dimasukkan.");
                return null;
            }
            int nKolom = ekspektasiKolom;
            int nBaris = rows.size();

            double[][] matrixData = new double[nBaris][nKolom];
            for (int i = 0; i < nBaris; i++) {
                matrixData[i] = rows.get(i);
            }

            return new Matrix(matrixData);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    public static Matrix inputFileSPL(Scanner sc, StringBuilder saveData) {
        System.out.print("Masukkan nama file (termasuk ekstensi .txt): ");
        String filename = sc.nextLine().trim();
        System.out.println("Membaca file: " + filename);

        List<double[]> rows = new ArrayList<>();
        int ekspektasiKolom = -1;
        int lineNumber = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                if (line.isEmpty()) {
                    System.out.println("Baris kosong diabaikan.");
                    continue;
                }

                saveData.append(line + "\n");

                String[] tokens = line.split("\\s+");
                if (tokens.length > 11) {
                    throw new Exception(
                            "Maksimum 11 kolom diperbolehkan pada baris " + lineNumber);
                }

                if (ekspektasiKolom == -1) {
                    ekspektasiKolom = tokens.length;
                } else if (tokens.length != ekspektasiKolom) {
                    throw new Exception("Jumlah kolom tidak konsisten pada baris " + lineNumber + ". Diharapkan "
                            + ekspektasiKolom + " kolom.");
                }

                double[] row = new double[tokens.length];
                for (int i = 0; i < tokens.length; i++) {
                    row[i] = parseToken(tokens[i]);
                }
                rows.add(row);
                if (rows.size() > 1000) {
                    System.out.println("Input maksimal 1001 baris (1001 persamaan) tercapai.");
                    break;
                }
            }

            if (rows.isEmpty()) {
                System.out.println("Tidak ada data yang dimasukkan.");
                return null;
            }

            int nBaris = rows.size();
            int nKolom = rows.get(0).length;
            double[][] matrixData = new double[nBaris][nKolom];
            for (int i = 0; i < nBaris; i++) {
                matrixData[i] = rows.get(i);
            }
            return new Matrix(matrixData);

        } catch (Exception e) {
            System.out.println("Error membaca file: " + e.getMessage());
            return null;
        }
    }

    public static Matrix inputManualInverseDeterminan(Scanner sc, StringBuilder saveData) {
        System.out.print("Masukkan elemen matriks baris demi baris (ketik 'end' untuk selesai):\n");

        List<double[]> rows = new ArrayList<>();

        int ekspektasiKolom = -1;
        int lineNumber = 0;

        try {
            while (true) {
                String line = sc.nextLine().trim();

                if (line.equalsIgnoreCase("end")) {
                    break;
                }

                if (line.trim().isEmpty()) {
                    System.out.println("Baris kosong diabaikan.");
                    continue;
                }
                saveData.append(line + "\n");
                lineNumber++;
                String[] tokens = line.split("\\s+");

                if (tokens.length > 11) {
                    throw new Exception(
                            "Maksimum 11 kolom diperbolehkan pada baris " + lineNumber);
                }

                if (ekspektasiKolom == -1) {
                    ekspektasiKolom = tokens.length;
                } else if (tokens.length != ekspektasiKolom) {
                    throw new Exception("Jumlah kolom tidak konsisten pada baris " + lineNumber + ". Diharapkan "
                            + ekspektasiKolom + " kolom.");
                }

                double[] row = new double[tokens.length];

                for (int i = 0; i < tokens.length; i++) {
                    row[i] = parseToken(tokens[i]);
                }

                rows.add(row);
            }

            if (rows.isEmpty()) {
                System.out.println("Tidak ada data yang dimasukkan.");
                return null;
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }

        int nBaris = rows.size();

        int nKolom = rows.get(0).length;
        if (nBaris != nKolom) {
            System.out.println("Matriks harus persegi. Ditemukan " + nBaris + " baris dan " + nKolom + " kolom.");
            return null;
        }

        double[][] matrixData = new double[nBaris][nKolom];
        for (int i = 0; i < nBaris; i++) {
            matrixData[i] = rows.get(i);
        }
        return new Matrix(matrixData);
    }

    public static Matrix inputFileInverseDeterminan(Scanner sc, StringBuilder saveData) {
        System.out.print("Masukkan nama file (termasuk ekstensi .txt): ");
        String filename = sc.nextLine().trim();
        System.out.println("Membaca file: " + filename);

        List<double[]> rows = new ArrayList<>();
        int ekspektasiKolom = -1;
        int lineNumber = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                if (line.isEmpty()) {
                    System.out.println("Baris kosong diabaikan.");
                    continue;
                }

                saveData.append(line + "\n");

                String[] tokens = line.split("\\s+");
                if (tokens.length > 11) {
                    throw new Exception(
                            "Maksimum 11 kolom diperbolehkan pada baris " + lineNumber);
                }

                if (ekspektasiKolom == -1) {
                    ekspektasiKolom = tokens.length;
                } else if (tokens.length != ekspektasiKolom) {
                    throw new Exception("Jumlah kolom tidak konsisten pada baris " + lineNumber + ". Diharapkan "
                            + ekspektasiKolom + " kolom.");
                }

                double[] row = new double[tokens.length];
                for (int i = 0; i < tokens.length; i++) {
                    row[i] = parseToken(tokens[i]);
                }
                rows.add(row);

                if (rows.size() > 1000) {
                    System.out.println("Input maksimal 1001 baris (1001 persamaan) tercapai.");
                    break;
                }

            }

            if (rows.isEmpty()) {
                System.out.println("Tidak ada data yang dimasukkan.");
                return null;
            }

            int nBaris = rows.size();
            int nKolom = rows.get(0).length;
            if (nBaris != nKolom) {
                System.out.println("Matriks harus persegi. Ditemukan " + nBaris + " baris dan " + nKolom + " kolom.");
                return null;
            }
            double[][] matrixData = new double[nBaris][nKolom];
            for (int i = 0; i < nBaris; i++) {
                matrixData[i] = rows.get(i);
            }
            return new Matrix(matrixData);
        } catch (Exception e) {
            System.out.println("Error membaca file: " + e.getMessage());
            return null;
        }
    }

    public static Matrix inputManualRegresiPolinomialBerganda(Scanner sc, StringBuilder saveData) {
        System.out.print("Masukkan matriks dengan ukuran kolom maksimum adalah 4 (3 variabel independen + 1 variable dependen)\n");
        System.out.print("Masukkan elemen matriks baris demi baris (ketik 'end' untuk selesai):\n");

        List<double[]> rows = new ArrayList<>();

        int ekspektasiKolom = -1;
        int lineNumber = 0;

        try {
            while (true) {
                String line = sc.nextLine().trim();

                if (line.equalsIgnoreCase("end")) {
                    break;
                }

                if (line.trim().isEmpty()) {
                    System.out.println("Baris kosong diabaikan.");
                    continue;
                }
                saveData.append(line + "\n");
                lineNumber++;
                String[] tokens = line.split("\\s+");

                if (ekspektasiKolom == -1) {
                    ekspektasiKolom = tokens.length;
                    if (ekspektasiKolom > 6) {
                        throw new Exception("Melebihi ukuran kolom maksimum yaitu 4 elemen saja");
                    }
                } else if (tokens.length != ekspektasiKolom) {
                    throw new Exception("Jumlah kolom tidak konsisten pada baris " + lineNumber + ". Diharapkan "
                            + ekspektasiKolom + " kolom.");
                }

                double[] row = new double[tokens.length];

                for (int i = 0; i < tokens.length; i++) {
                    row[i] = parseToken(tokens[i]);
                }

                rows.add(row);
            }

            if (rows.isEmpty()) {
                System.out.println("Tidak ada data yang dimasukkan.");
                return null;
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }

        int nBaris = rows.size();

        int nKolom = rows.get(0).length;

        double[][] matrixData = new double[nBaris][nKolom];
        for (int i = 0; i < nBaris; i++) {
            matrixData[i] = rows.get(i);
        }
        return new Matrix(matrixData);
    }

    public static class RegressionInput {
        public final Matrix dataMatrix;
        public final int derajat;

        public RegressionInput(Matrix matrix, int degree) {
            this.dataMatrix = matrix;
            this.derajat = degree;
        }
    }

    public static RegressionInput inputFileRegresiPolinomialBerganda(Scanner sc, StringBuilder saveData) {
        System.out.println("File .txt harus berisi data matriks dengan ukuran kolom maksimum adalah 4 dan diakhiri dengan 1 baris berisi derajat regresi.");
        System.out.print("Masukkan path file (misal: test/data.txt): ");
        String filename = sc.nextLine().trim();
        saveData.append("Membaca file: " + filename + "\n");
        System.out.println("Membaca file: " + filename);

        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    lines.add(line);
                }
            }

            if (lines.size() < 2) {
                throw new Exception("File harus berisi setidaknya 1 baris data dan 1 baris derajat.");
            }

            String barisDerajat = lines.remove(lines.size() - 1);
            int derajat = Integer.parseInt(barisDerajat);
            saveData.append("\nDerajat Polinomial dari file: " + derajat + "\n\n");
            
            // Proses sisa matriks sebagai matriks
            List<double[]> rows = new ArrayList<>();
            int ekspektasiKolom = -1;
            
            for(int i = 0; i < lines.size(); i++) {
                String matrixLine = lines.get(i);
                saveData.append(matrixLine + "\n");
                String[] tokens = matrixLine.split("\\s+");

                if (ekspektasiKolom == -1) {
                    ekspektasiKolom = tokens.length;
                    if (ekspektasiKolom > 6) {
                        throw new Exception("Melebihi ukuran kolom maksimum yaitu 4.");
                    }
                } else if (tokens.length != ekspektasiKolom) {
                    throw new Exception("Jumlah kolom tidak konsisten pada baris " + (i + 1));
                }
                
                double[] row = new double[tokens.length];
                for (int j = 0; j < tokens.length; j++) {
                    row[j] = parseToken(tokens[j]);
                }
                rows.add(row);
            }
            
            if (rows.isEmpty()) {
                throw new Exception("Tidak ada data matriks yang valid di dalam file.");
            }
            
            // Validasi p <= n
            int n = rows.size();
            int k = rows.get(0).length - 1;
            int p = RegresiSolver.generateKombinasiExp(k, derajat).size();

            System.out.println("\nMemvalidasi data dari file...");
            System.out.println("  Jumlah data (n) = " + n);
            System.out.println("  Jumlah koefisien yang dibutuhkan (p) = " + p);

            if (p > n) {
                throw new Exception("Derajat (" + derajat + ") terlalu tinggi. Butuh minimal " + p + " data, sementara hanya ada " + n + ".");
            }
            System.out.println("Validasi berhasil (n >= p).");

            // Buat objek Matriks
            double[][] matrixData = new double[rows.size()][rows.get(0).length];
            for (int i = 0; i < rows.size(); i++) {
                matrixData[i] = rows.get(i);
            }
            Matrix dataMatrix = new Matrix(matrixData);
            
            return new RegressionInput(dataMatrix, derajat);

        } catch (java.io.FileNotFoundException e) {
            System.out.println("Error: File '" + filename + "' tidak ditemukan.");
            return null;
        } catch (NumberFormatException e) {
            System.out.println("Error: Terdapat data non-numerik atau format data salah (tidak ada derajat regresi atau ada baris yang datanya tidak lengkap).");
            return null;
        } catch (Exception e) {
            System.out.println("Error membaca file: " + e.getMessage());
            return null;
        }
    }
    
    public static double parseToken(String token) throws Exception {
        // Normalisasi simbol minus dan koma
        token = token
                .replace("−", "-") // Unicode minus
                .replace("–", "-") // en dash
                .replace("—", "-") // em dash
                .replace(",", "."); // koma → titik

        if (token.contains("/")) {
            String[] fracStrings = token.split("/");
            if (fracStrings.length != 2) {
                throw new Exception("Format pecahan tidak valid pada token: " + token);
            }

            double num = Double.parseDouble(fracStrings[0]);
            double den = Double.parseDouble(fracStrings[1]);

            if (den == 0) {
                throw new Exception("Penyebut tidak boleh nol pada token: " + token);
            }
            return num / den;
        } else {
            return Double.parseDouble(token);
        }
    }
}
