package algeo.modules;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

import algeo.modules.matrix.Matrix;

public class Input {
    public static Matrix inputSPL(Scanner sc) {
        System.out.println("Pilih metode input:");
        System.out.println("1. Manual");
        System.out.println("2. File");
        System.out.print("Masukkan perintah: ");
        String scanner = sc.nextLine();
        if (scanner.equalsIgnoreCase("1") || scanner.equalsIgnoreCase("Manual")) {
            return inputManualAugmented(sc);
        } else if (scanner.equalsIgnoreCase("2") || scanner.equalsIgnoreCase("File")) {
            System.out.println("Input dari file dipilih.");
        } else {
            System.out.println("Perintah tidak valid. Kembali ke menu utama.");
            return null;
        }
        return null;
    }

    public static Matrix inputInverseDeterminan(Scanner sc) {
        System.out.println("Pilih metode input:");
        System.out.println("1. Manual");
        System.out.println("2. File");
        System.out.print("Masukkan perintah: ");
        String scanner = sc.nextLine();
        if (scanner.equalsIgnoreCase("1") || scanner.equalsIgnoreCase("Manual")) {
            return inputManualInverseDeterminan(sc);
        } else if (scanner.equalsIgnoreCase("2") || scanner.equalsIgnoreCase("File")) {
            System.out.println("Input dari file dipilih.");
        } else {
            System.out.println("Perintah tidak valid. Kembali ke menu utama.");
            return null;
        }
        return null;
    }

    public static Matrix inputManualAugmented(Scanner sc) {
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
                    String token = tokens[i];
                    if (token.contains("/")) {
                        String[] fracStrings = token.split("/");
                        if (fracStrings.length != 2) {
                            throw new Exception(
                                    "Format pecahan tidak valid pada baris " + token);
                        }

                        double num = Double.parseDouble(fracStrings[0]);
                        double den = Double.parseDouble(fracStrings[1]);

                        if (den == 0) {
                            throw new Exception("Penyebut tidak boleh nol pada baris " + token);
                        }
                        row[i] = num / den;
                    } else {
                        row[i] = Double.parseDouble(token);
                    }
                }

                rows.add(row);

                if (rows.size() > 11) {
                    System.out.println("Input maksmial 11 baris (11 persamaan) tercapai.");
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

    public static Matrix inputManualInverseDeterminan(Scanner sc) {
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

                lineNumber++;
                String[] tokens = line.split("\\s+");

                if (tokens.length > 11) {
                    System.out.println(
                            "Maksimum 11 kolom diperbolehkan pada baris " + lineNumber);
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
                    String token = tokens[i];
                    if (token.contains("/")) {
                        String[] fracStrings = token.split("/");
                        if (fracStrings.length != 2) {
                            throw new Exception(
                                    "Format pecahan tidak valid pada baris " + token);
                        }

                        double num = Double.parseDouble(fracStrings[0]);
                        double den = Double.parseDouble(fracStrings[1]);

                        if (den == 0) {
                            throw new Exception("Penyebut tidak boleh nol pada baris " + token);
                        }
                        row[i] = num / den;
                    } else {
                        row[i] = Double.parseDouble(token);
                    }
                }

                rows.add(row);

                if (rows.size() >= ekspektasiKolom) {
                    System.out.println("Input maksimal " + ekspektasiKolom + " baris tercapai.");
                    break;
                }
            }

            if (rows.isEmpty()) {
                System.out.println("Tidak ada data yang dimasukkan.");
                return null;
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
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
}
