package algeo;

import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

import algeo.modules.*;
import algeo.modules.matrix.*;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // cuma sekali buat semua input

        while (true) {
            try {
                boolean isSave = false;
                System.out.println("=== TBA System ===");
                System.out.println("Pilih modul yang ingin digunakan:");
                System.out.println("1. SPL (Sistem Persamaan Linear)");
                System.out.println("2. Determinan");
                System.out.println("3. Invers Matriks");
                System.out.println("4. Interpolasi");
                System.out.println("5. Regresi Linier Berganda");
                System.out.println("6. Keluar");
                System.out.print("Masukkan perintah: ");

                if (!sc.hasNextLine()) {
                    System.out.println("Input tertutup. Keluar dari program.");
                    break;
                }
                String command = sc.nextLine().trim();
                StringBuilder saveData = new StringBuilder();
                if (command.equalsIgnoreCase("1") || command.equalsIgnoreCase("SPL")) {
                    System.out.println("=== Modul SPL ===");
                    System.out.println("Pilih metode penyelesaian SPL:");
                    System.out.println("1. Metode Eliminasi Gauss");
                    System.out.println("2. Metode Eliminasi Gauss-Jordan");
                    System.out.println("3. Metode Cramer");
                    System.out.println("4. Metode Matriks Balikan");
                    System.out.print("Masukkan Tipe SPL: ");

                    if (!sc.hasNextLine()) {
                        System.out.println("Input tertutup. Kembali ke menu utama.");
                        continue;
                    }
                    String splType = sc.nextLine().trim();

                    if (splType.equals("1")) {
                        saveData.append("=== SPL Metode Eliminasi Gauss ===\n\n");
                        saveData.append("=== Input ===\n");
                        Matrix augmented = Input.inputSPL(sc, saveData);
                        if (augmented == null) {
                            System.out.println("Input SPL gagal. Kembali ke menu utama.");
                            continue;
                        }
                        System.out.println(SPLSolver.eliminasiGauss(augmented, saveData));
                        isSave = true;
                    } else if (splType.equals("2")) {
                        saveData.append("=== SPL Metode Eliminasi Gauss-Jordan ===\n\n");
                        saveData.append("=== Input ===\n");
                        Matrix augmented = Input.inputSPL(sc, saveData);
                        if (augmented == null) {
                            System.out.println("Input SPL gagal. Kembali ke menu utama.");
                            continue;
                        }
                        System.out.println(SPLSolver.eliminasiGaussJordan(augmented, saveData));
                        isSave = true;

                    } else if (splType.equals("3")) {
                        saveData.append("=== SPL Metode Cramer ===\n\n");
                        System.out.println("Metode Cramer dipilih.");
                        System.out.println("Pilih metode pencarian determinan: ");
                        System.out.println("1. Metode Reduksi Baris");
                        System.out.println("2. Metode Ekspansi Kofaktor");
                        System.out.print("Masukkan Tipe Determinan: ");
                        if (!sc.hasNextLine()) {
                            System.out.println("Input tertutup. Kembali ke menu utama.");
                            continue;
                        }
                        String detType = sc.nextLine().trim();
                        if (!detType.equals("1") && !detType.equals("2")) {
                            System.out.println("Perintah tidak valid. Kembali ke menu utama.");
                            continue;
                        }
                        ;
                        boolean proceed;
                        if (detType.equals("1")) {
                            System.out.println("Metode Reduksi Baris dipilih untuk pencarian determinan.");
                            proceed = false;
                        } else {
                            System.out.println("Metode Ekspansi Kofaktor dipilih untuk pencarian determinan.");
                            proceed = true;
                        }

                        saveData.append("=== Input ===\n");
                        Matrix augmented = Input.inputSPL(sc, saveData);
                        if (augmented == null) {
                            System.out.println("Input SPL gagal. Kembali ke menu utama.");
                            continue;
                        }
                        try {
                            System.out.println(SPLSolver.kaidahCramer(augmented, proceed, saveData));
                            isSave = true;
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                            continue;
                        }

                    } else if (splType.equals("4")) {
                        saveData.append("=== SPL Metode Matriks Balikan ===\n\n");
                        System.out.println("Metode Matriks Balikan dipilih.");
      
                        System.out.println("Pilih metode pencarian invers matriks: ");
                        System.out.println("1. Metode Augment (Eliminasi Gauss-Jordan)");
                        System.out.println("2. Metode Adjoint");
                        System.out.print("Masukkan Tipe Invers: ");

                        String inverseType = sc.nextLine().trim();
                        if (!inverseType.equals("1") && !inverseType.equals("2")) {
                            System.out.println("Perintah tidak valid. Kembali ke menu utama.");
                            continue;
                        }

                        boolean useAugmentMethod;
                        if (inverseType.equals("1")) {
                            System.out.println("Metode Augment dipilih untuk pencarian invers.");
                            useAugmentMethod = true;
                        } else {
                            System.out.println("Metode Adjoint dipilih untuk pencarian invers.");
                            useAugmentMethod = false;
                        }

                        saveData.append("=== Input ===\n");
                        Matrix augmented = Input.inputSPL(sc, saveData);
                        if (augmented == null) {
                            System.out.println("Input SPL gagal. Kembali ke menu utama.");
                            continue;
                        }

                        try {
                            // Panggil solver dengan membawa pilihan pengguna
                            SPLSolver.metodeMatriksBalikan(augmented, useAugmentMethod, saveData);
                            isSave = true;
                        } catch (IllegalArgumentException e) {
                            System.out.println("Error: " + e.getMessage());
                            continue;
                        }

                    } else {
                        System.out.println("Perintah tidak valid. Kembali ke menu utama.");
                        continue;
                    }

                } else if (command.equals("2") || command.equalsIgnoreCase("Determinan")) {
                    System.out.println("=== Modul Determinan ===");
                    System.out.println("Pilih metode penyelesaian Determinan:");
                    System.out.println("1. Metode Reduksi Baris");
                    System.out.println("2. Metode Ekspansi Kofaktor");
                    System.out.print("Masukkan Tipe Determinan: ");

                    if (!sc.hasNextLine()) {
                        System.out.println("Input tertutup. Kembali ke menu utama.");
                        continue;
                    }

                    String detType = sc.nextLine().trim();
                    if (detType.equals("1")) {
                        saveData.append("=== Determinan Metode Reduksi Baris ===\n\n");
                        saveData.append("=== Input ===\n");
                        Matrix A = Input.inputInverseDeterminan(sc, saveData);
                        if (A == null) {
                            System.out.println("Input Matriks gagal. Kembali ke menu utama.");
                            continue;
                        }
                        try {
                            DeterminanSolver.DeterminantResult result = DeterminanSolver.langkahReduksiBaris(A,
                                    saveData);
                            result.displayLangkah();
                            isSave = true;
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                            continue;
                        }
                    } else if (detType.equals("2")) {
                        saveData.append("=== Determinan Metode Ekpansi Kofaktor Baris ===\n\n");
                        saveData.append("=== Input ===\n");
                        Matrix A = Input.inputInverseDeterminan(sc, saveData);
                        if (A == null) {
                            System.out.println("Input Matriks gagal. Kembali ke menu utama.");
                            continue;
                        }
                        try {
                            DeterminanSolver.DeterminantResult result = DeterminanSolver.langkahEkspansiKofaktor(A,
                                    saveData);
                            result.displayLangkah();
                            isSave = true;
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                            continue;
                        }
                    } else {
                        System.out.println("Perintah tidak valid. Kembali ke menu utama.");
                        continue;
                    }
                } else if (command.equals("3") || command.equalsIgnoreCase("Invers")) {
                    System.out.println("=== Modul Invers Matriks ===");
                    System.out.println("Pilih metode penyelesaian Invers:");
                    System.out.println("1. Metode Augment");
                    System.out.println("2. Metode Adjoint");
                    System.out.print("Masukkan Tipe Invers: ");

                    if (!sc.hasNextLine()) {
                        System.out.println("Input tertutup. Kembali ke menu utama.");
                        continue;
                    }

                    String detType = sc.nextLine().trim();
                    if (detType.equals("1")) {
                        saveData.append("=== Invers Metode Augment ===\n\n");
                        saveData.append("=== Input ===\n");
                        Matrix A = Input.inputInverseDeterminan(sc, saveData);
                        if (A == null) {
                            System.out.println("Input Matriks gagal. Kembali ke menu utama.");
                            continue;
                        }
                        try {
                            Matrix result = InverseSolver.inverseMetodeAugment(A);
                            if (result != null) {
                                System.out.println("\nMatriks Hasil Invers:");
                                System.out.println(Matrix.matrixToString(result));
                                saveData.append("\n=== Matriks Hasil Invers Metode Augment ===\n");
                                saveData.append(Matrix.matrixToString(result));
                                isSave = true;
                            }
                            else{
                                saveData.append("\n=== Matriks Hasil Invers Metode Augment ===\n");
                                saveData.append("Matriks tidak memiliki invers (bersifat singular).\n");
                                isSave = true;
                            }
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                            saveData.append("\n" + e.getMessage());
                        }
                    } else if (detType.equals("2")) {
                        saveData.append("=== Invers Metode Adjoint ===\n\n");
                        saveData.append("=== Input ===\n");
                        Matrix A = Input.inputInverseDeterminan(sc, saveData);
                        if (A == null) {
                            System.out.println("Input Matriks gagal. Kembali ke menu utama.");
                            continue;
                        }
                        try {
                            Matrix result = InverseSolver.inverseMetodeAdjoin(A);
                            if (result != null) {
                                System.out.println("\nMatriks Hasil Invers:");
                                System.out.println(Matrix.matrixToString(result));
                                saveData.append("\n=== Matriks Hasil Invers Metode Adjoint ===\n");
                                saveData.append(Matrix.matrixToString(result));
                                isSave = true;
                            }
                             else{
                                saveData.append("\n=== Matriks Hasil Invers Metode Adjoint ===\n");
                                saveData.append("Matriks tidak memiliki invers karena determinanya 0.\n");
                                isSave = true;
                            }
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                            continue;
                        }
                    } else {
                        System.out.println("Perintah tidak valid. Kembali ke menu utama.");
                        continue;
                    }
                } else if (command.equals("4") || command.equalsIgnoreCase("Interpolasi")) {
                    System.out.println("=== Modul Interpolasi ===");
                    System.out.println("Pilih metode penyelesaian Interpolasi:");
                    System.out.println("1. Metode Interpolasi Polinom");
                    System.out.println("2. Metode Berzier Kubik (Coming Soon)");
                    System.out.print("Masukkan Tipe Interpolasi: ");
                    if (!sc.hasNextLine()) {
                        System.out.println("Input tertutup. Kembali ke menu utama.");
                        continue;
                    }
                    String interpType = sc.nextLine().trim();
                    if (interpType.equals("1")) {
                        saveData.append("=== Interpolasi Metode Polinom ===\n\n");
                        saveData.append("=== Input ===\n");

                        double[] range = new double[2];

                        Matrix A = Input.inputInterpolasi(sc, range, saveData);

                        saveData.append("[" + range[0] + "," + range[1] + "]\n");
                        if (A == null) {
                            System.out.println("Input Matriks gagal. Kembali ke menu utama.");
                            continue;
                        }
                        InterpolasiSolver solver = new InterpolasiSolver(A);
                        double[] koefisien = solver.interpolasiPolinom(saveData);

                        while (true) {
                            try {
                                System.out.print(
                                        "Masukkan nilai x untuk evaluasi polinom (atau ketik 'exit' untuk kembali):");
                                if (!sc.hasNextLine()) {
                                    System.out.println("Input tertutup. Kembali ke menu utama.");
                                    break;
                                }
                                String line = sc.nextLine().trim();
                                if (line.equalsIgnoreCase("exit")) {
                                    break;
                                }
                                double x = Double.parseDouble(line);
                                if (x < range[0] || x > range[1]) {
                                    System.out.println("Nilai X diluar domain batas interpolasi : [" + range[0] +
                                            ","
                                            + range[1] + "]\n");
                                    break;
                                }
                                System.out.println(InterpolasiSolver.evaluasiPolinom(koefisien, x));
                            } catch (Exception e) {
                                System.out.println("Input tidak valid. Silakan coba lagi.");
                            }
                        }
                        isSave = true;
                    } else if (interpType.equals("2")) {
                        saveData.append("=== Interpolasi Metode Splina Berzier Kubik ===\n\n");
                        saveData.append("=== Input ===\n");
                        double[][] points = Input.inputTitikSplina(sc, saveData);

                        if (points != null) {
                            InterpolasiSolver solver = new InterpolasiSolver(null);
                            solver.interpolasiSplinaBezierKubik(points, saveData);
                        }

                        while (true) {
                            try {
                                System.out.print(
                                        "Masukkan nilai x untuk evaluasi splina (atau ketik 'exit' untuk kembali):");
                                if (!sc.hasNextLine()) {
                                    System.out.println("Input tertutup. Kembali ke menu utama.");
                                    break;
                                }
                                String line = sc.nextLine().trim();
                                if (line.equalsIgnoreCase("exit")) {
                                    break;
                                }
                                double x = Input.parseToken(line);

                                System.out.println(InterpolasiSolver.evaluasiSplinaBezier(x));
                            } catch (Exception e) {
                                System.out.println("Input tidak valid. Silakan coba lagi.");
                            }
                        }
                        isSave = true;
                    } else {
                        System.out.println("Perintah tidak valid. Kembali ke menu utama.");
                        continue;
                    }
                } else if (command.equals("5") || command.equalsIgnoreCase("Regresi")) {
                    System.out.println("=== Modul Regresi Polinomial Berganda ===");
                    saveData.append("=== Regresi Polinomial Berganda ===\n\n");
                    saveData.append("=== Input ===\n");
                    Input.RegressionInput inputData = Input.inputRegresiPolinomialBerganda(sc, saveData);
                    if (inputData == null) {
                        System.out.println("Input Matriks gagal. Kembali ke menu utama.");
                        continue;
                    }

                    Matrix A = inputData.dataMatrix;
                    int derajat = inputData.derajat;

                    try {
                        RegresiSolver.RegressionResult hasilRegresi = RegresiSolver.regresiPolinomialBerganda(A,
                                derajat);
                        if (hasilRegresi.equation != null) {
                            saveData.append("\n=== Persamaan Regresi Polinomial Berganda ===\n");
                            saveData.append(hasilRegresi.equation);
                            isSave = true;
                        }
                        RegresiSolver.evaluasiModel(hasilRegresi.beta, hasilRegresi.termExponents, A.getKolom() - 1,
                                sc);
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                        saveData.append("\n" + e.getMessage());
                        continue;
                    }

                } else if (command.equals("6") || command.equalsIgnoreCase("exit")) {
                    System.out.println("Keluar dari TBA System.");
                    break;
                } else {
                    System.out.println("Perintah tidak valid. Silakan coba lagi.");
                }

                if (isSave) {
                    System.out.println();
                    System.out.println("Apakah anda ingin menyimpan data? [Y / n] : ");
                    String save = sc.nextLine();
                    if (save.equalsIgnoreCase("Y")) {
                        System.out.println("Masukkan nama file yang akan di simpan : ");
                        String filename = sc.nextLine();
                        if (!filename.endsWith(".txt")) {
                            filename += ".txt";
                        }
                        try (FileWriter writer = new FileWriter(filename)) {
                            writer.write(saveData.toString());
                            System.out.println("Data berhasil disimpan ke file: " + filename);
                        } catch (IOException e) {
                            System.out.println("Terjadi error saat menyimpan file: " + e.getMessage());
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                break;
            }
        }
        sc.close();
    }
}

// ====== MAIN GUI EXAMPLE ======
// Be sure to uncoment the section below and follow the steps written in README
// package algeo;

// import java.io.OutputStream;

// import algeo.modules.matrix.DeterminanSolver;
// import algeo.modules.matrix.InverseSolver;
// import algeo.modules.matrix.Matrix;
// import algeo.modules.matrix.SPLSolver;
// import javafx.application.Application;
// import javafx.application.Platform;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.layout.*;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.scene.text.Text;
// import javafx.stage.Stage;
// import javafx.scene.Node;
// import javafx.beans.value.ChangeListener;

// public class App extends Application {

// @Override
// public void start(Stage stage) {
// // ================= SCENE MENU =================
// Text title = new Text("TBA Kalkulator Matriks");
// title.setFont(Font.font("Arial", FontWeight.BOLD, 24));

// GridPane grid = new GridPane();
// grid.setAlignment(Pos.CENTER);
// grid.setHgap(10);
// grid.setVgap(10);

// Button btnSPL = new Button("SPL");
// Button btnDet = new Button("Determinan");
// Button btnInv = new Button("Inverse");
// Button btnInterp = new Button("Interpolasi");
// Button btnReg = new Button("Regresi");
// Button btnExit = new Button("Keluar");

// Button[] buttons = { btnSPL, btnDet, btnInv, btnInterp, btnReg, btnExit };
// for (Button b : buttons) {
// b.setPrefSize(120, 40);
// }

// grid.add(btnSPL, 0, 0);
// grid.add(btnDet, 1, 0);
// grid.add(btnInv, 0, 1);
// grid.add(btnInterp, 1, 1);
// grid.add(btnReg, 0, 2);
// grid.add(btnExit, 1, 2);

// VBox layoutMenu = new VBox(20, title, grid);
// layoutMenu.setAlignment(Pos.TOP_CENTER);
// layoutMenu.setPadding(new Insets(20));
// layoutMenu.setStyle("-fx-background-color: lightblue");

// Scene sceneMenu = new Scene(layoutMenu, 500, 400);

// btnSPL.setOnAction(e -> stage.setScene(createSPLScene(stage, sceneMenu)));
// btnDet.setOnAction(e -> stage.setScene(createDetScene(stage, sceneMenu)));
// btnInv.setOnAction(e -> stage.setScene(createInverseScene(stage,
// sceneMenu)));
// btnExit.setOnAction(e -> stage.close());

// stage.setTitle("Matrix Calculator");
// stage.setScene(sceneMenu);
// stage.show();
// }

// // ==================== FUNGSI SCENE SPL ====================
// private Scene createSPLScene(Stage stage, Scene sceneMenu) {
// Text splTitle = new Text("Modul SPL");
// splTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20));

// Label lblRow = new Label("Jumlah baris:");
// TextField tfRow = new TextField();
// tfRow.setPrefWidth(60);

// Label lblCol = new Label("Jumlah kolom:");
// TextField tfCol = new TextField();
// tfCol.setPrefWidth(60);

// HBox sizeBox = new HBox(10, lblRow, tfRow, lblCol, tfCol);
// sizeBox.setAlignment(Pos.CENTER);

// // Dropdown metode SPL
// Label lblMethod = new Label("Metode:");
// ComboBox<String> cbMethod = new ComboBox<>();
// cbMethod.getItems().addAll(
// "Eliminasi Gauss",
// "Eliminasi Gauss-Jordan",
// "Cramer",
// "Matriks Balikan");
// cbMethod.setValue("Eliminasi Gauss");

// HBox methodBox = new HBox(10, lblMethod, cbMethod);
// methodBox.setAlignment(Pos.CENTER);

// // Tempat grid matrix
// GridPane matrixGrid = new GridPane();
// matrixGrid.setAlignment(Pos.CENTER);
// matrixGrid.setHgap(5);
// matrixGrid.setVgap(5);

// Button btnStart = new Button("Start");
// Button btnBack = new Button("Back");

// HBox buttonBox = new HBox(15, btnStart, btnBack);
// buttonBox.setAlignment(Pos.CENTER);

// TextArea outputArea = new TextArea();
// outputArea.setEditable(false);
// outputArea.setPrefHeight(400);

// VBox layoutSPL = new VBox(20, splTitle, sizeBox, methodBox, matrixGrid,
// buttonBox, outputArea);
// layoutSPL.setAlignment(Pos.TOP_CENTER);
// layoutSPL.setPadding(new Insets(20));
// layoutSPL.setStyle("-fx-background-color: #f0f8ff");

// Scene sceneSPL = new Scene(layoutSPL, 600, 600);

// btnBack.setOnAction(e -> stage.setScene(sceneMenu));

// ChangeListener<String> regenerate = (obs, oldVal, newVal) -> {
// matrixGrid.getChildren().clear();
// try {
// int rows = Integer.parseInt(tfRow.getText());
// int cols = Integer.parseInt(tfCol.getText());

// if (rows > 11) {
// rows = 11;
// tfRow.setText("11");
// Alert alert = new Alert(Alert.AlertType.WARNING, "Jumlah baris maksimal
// 11!");
// alert.showAndWait();
// }

// if (cols > 11) {
// cols = 11;
// tfCol.setText("11");
// Alert alert = new Alert(Alert.AlertType.WARNING, "Jumlah kolom maksimal
// 11!");
// alert.showAndWait();
// }

// for (int i = 0; i < rows; i++) {
// for (int j = 0; j < cols; j++) {
// TextField tf = new TextField();
// tf.setPrefWidth(50);
// matrixGrid.add(tf, j, i);
// }
// }
// } catch (NumberFormatException ignored) {
// }
// };

// tfRow.textProperty().addListener(regenerate);
// tfCol.textProperty().addListener(regenerate);

// // Jalankan SPL
// btnStart.setOnAction(e -> {
// try {
// int rows = Integer.parseInt(tfRow.getText());
// int cols = Integer.parseInt(tfCol.getText());

// Matrix m = new Matrix(rows, cols);

// for (Node node : matrixGrid.getChildren()) {
// if (node instanceof TextField) {
// Integer colIndex = GridPane.getColumnIndex(node);
// Integer rowIndex = GridPane.getRowIndex(node);
// int col = (colIndex == null) ? 0 : colIndex;
// int row = (rowIndex == null) ? 0 : rowIndex;

// String text = ((TextField) node).getText().trim();
// double value = text.isEmpty() ? 0 : Double.parseDouble(text);
// m.setElement(row, col, value);
// }
// }
// StringBuilder savedata = new StringBuilder();
// String result = "=== Jalankan SPL ===\n"
// + "Metode: " + cbMethod.getValue() + "\n"
// + "Matrix input:\n"
// + Matrix.matrixToString(m);

// switch (cbMethod.getValue()) {
// case "Eliminasi Gauss":
// result += "\nHasil:\n" + SPLSolver.eliminasiGauss(m, savedata);
// break;

// case "Eliminasi Gauss-Jordan":
// result += "\nHasil:\n" + SPLSolver.eliminasiGaussJordan(m, savedata);
// break;

// case "Cramer":
// try {
// result += "\nHasil:\n" + SPLSolver.kaidahCramer(m, true, savedata);
// } catch (Exception ex) {
// result += "\nError: " + ex.getMessage();
// }
// break;

// case "Matriks Balikan":
// try {
// System.setOut(new java.io.PrintStream(new ConsoleRedirect(outputArea),
// true));
// System.setErr(new java.io.PrintStream(new ConsoleRedirect(outputArea),
// true));
// SPLSolver.metodeMatriksBalikan(m, savedata);
// } catch (IllegalArgumentException ex) {
// result += "\nError: " + ex.getMessage();
// }
// break;

// default:
// result += "\nMetode tidak dikenal.";
// break;
// }

// outputArea.setText(result);

// } catch (NumberFormatException ex) {
// Alert alert = new Alert(Alert.AlertType.ERROR, "Masukkan angka valid!");
// alert.showAndWait();
// }
// });

// return sceneSPL;
// }

// private Scene createDetScene(Stage stage, Scene sceneMenu) {
// Text splTitle = new Text("Modul Determinan");
// splTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20));

// Label lblRow = new Label("Jumlah baris:");
// TextField tfRow = new TextField();
// tfRow.setPrefWidth(60);

// Label lblCol = new Label("Jumlah kolom:");
// TextField tfCol = new TextField();
// tfCol.setPrefWidth(60);

// HBox sizeBox = new HBox(10, lblRow, tfRow, lblCol, tfCol);
// sizeBox.setAlignment(Pos.CENTER);

// Label lblMethod = new Label("Metode:");
// ComboBox<String> cbMethod = new ComboBox<>();
// cbMethod.getItems().addAll(
// "Reduksi Baris",
// "Ekspansi Kofaktor");
// cbMethod.setValue("Reduksi Baris");

// HBox methodBox = new HBox(10, lblMethod, cbMethod);
// methodBox.setAlignment(Pos.CENTER);

// GridPane matrixGrid = new GridPane();
// matrixGrid.setAlignment(Pos.CENTER);
// matrixGrid.setHgap(5);
// matrixGrid.setVgap(5);

// Button btnStart = new Button("Start");
// Button btnBack = new Button("Back");

// HBox buttonBox = new HBox(15, btnStart, btnBack);
// buttonBox.setAlignment(Pos.CENTER);

// TextArea outputArea = new TextArea();
// outputArea.setEditable(false);
// outputArea.setPrefHeight(400);

// VBox layoutDeterminan = new VBox(20, splTitle, sizeBox, methodBox,
// matrixGrid, buttonBox, outputArea);
// layoutDeterminan.setAlignment(Pos.TOP_CENTER);
// layoutDeterminan.setPadding(new Insets(20));
// layoutDeterminan.setStyle("-fx-background-color: #f0f8ff");

// Scene sceneDeterminan = new Scene(layoutDeterminan, 600, 600);

// btnBack.setOnAction(e -> stage.setScene(sceneMenu));

// ChangeListener<String> regenerate = (obs, oldVal, newVal) -> {
// matrixGrid.getChildren().clear();
// try {
// int rows = Integer.parseInt(tfRow.getText());
// int cols = Integer.parseInt(tfCol.getText());

// if (rows > 11) {
// rows = 11;
// tfRow.setText("11");
// Alert alert = new Alert(Alert.AlertType.WARNING, "Jumlah baris maksimal
// 11!");
// alert.showAndWait();
// }

// if (cols > 11) {
// cols = 11;
// tfCol.setText("11");
// Alert alert = new Alert(Alert.AlertType.WARNING, "Jumlah kolom maksimal
// 11!");
// alert.showAndWait();
// }

// for (int i = 0; i < rows; i++) {
// for (int j = 0; j < cols; j++) {
// TextField tf = new TextField();
// tf.setPrefWidth(50);
// matrixGrid.add(tf, j, i);
// }
// }
// } catch (NumberFormatException ignored) {
// }
// };
// System.setOut(new java.io.PrintStream(new ConsoleRedirect(outputArea),
// true));
// System.setErr(new java.io.PrintStream(new ConsoleRedirect(outputArea),
// true));
// tfRow.textProperty().addListener(regenerate);
// tfCol.textProperty().addListener(regenerate);

// btnStart.setOnAction(e -> {
// try {
// int rows = Integer.parseInt(tfRow.getText());
// int cols = Integer.parseInt(tfCol.getText());

// Matrix m = new Matrix(rows, cols);

// for (Node node : matrixGrid.getChildren()) {
// if (node instanceof TextField) {
// Integer colIndex = GridPane.getColumnIndex(node);
// Integer rowIndex = GridPane.getRowIndex(node);
// int col = (colIndex == null) ? 0 : colIndex;
// int row = (rowIndex == null) ? 0 : rowIndex;

// String text = ((TextField) node).getText().trim();
// double value = text.isEmpty() ? 0 : Double.parseDouble(text);
// m.setElement(row, col, value);
// }
// }
// StringBuilder savedata = new StringBuilder();
// String result = "=== Jalankan Determinan ===\n"
// + "Metode: " + cbMethod.getValue() + "\n"
// + "Matrix input:\n"
// + Matrix.matrixToString(m);

// if (rows != cols) {
// Alert alert = new Alert(Alert.AlertType.ERROR,
// "Determinan hanya bisa dihitung untuk matrix persegi!");
// alert.showAndWait();
// return;
// }

// switch (cbMethod.getValue()) {
// case "Reduksi Baris":
// try {
// DeterminanSolver.DeterminantResult r1 =
// DeterminanSolver.langkahReduksiBaris(m, savedata);
// r1.displayLangkah();
// } catch (Exception ex) {
// result += "\nError: " + ex.getMessage();
// }
// break;

// case "Ekspansi Kofaktor":
// try {
// DeterminanSolver.DeterminantResult r2 =
// DeterminanSolver.langkahEkspansiKofaktor(m,
// savedata);
// r2.displayLangkah();
// } catch (Exception ex) {
// result += "\nError: " + ex.getMessage();
// }
// break;

// default:
// result += "\nMetode tidak dikenal.";
// break;
// }

// outputArea.setText(result);

// } catch (NumberFormatException ex) {
// Alert alert = new Alert(Alert.AlertType.ERROR, "Masukkan angka valid!");
// alert.showAndWait();
// }
// });

// return sceneDeterminan;
// }

// private Scene createInverseScene(Stage stage, Scene sceneMenu) {
// Text splTitle = new Text("Modul Inverse");
// splTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20));

// Label lblRow = new Label("Jumlah baris:");
// TextField tfRow = new TextField();
// tfRow.setPrefWidth(60);

// Label lblCol = new Label("Jumlah kolom:");
// TextField tfCol = new TextField();
// tfCol.setPrefWidth(60);

// HBox sizeBox = new HBox(10, lblRow, tfRow, lblCol, tfCol);
// sizeBox.setAlignment(Pos.CENTER);

// Label lblMethod = new Label("Metode:");
// ComboBox<String> cbMethod = new ComboBox<>();
// cbMethod.getItems().addAll(
// "Metode Augmented",
// "Metode Adjoin");
// cbMethod.setValue("Metode Augmented");

// HBox methodBox = new HBox(10, lblMethod, cbMethod);
// methodBox.setAlignment(Pos.CENTER);

// GridPane matrixGrid = new GridPane();
// matrixGrid.setAlignment(Pos.CENTER);
// matrixGrid.setHgap(5);
// matrixGrid.setVgap(5);

// Button btnStart = new Button("Start");
// Button btnBack = new Button("Back");

// HBox buttonBox = new HBox(15, btnStart, btnBack);
// buttonBox.setAlignment(Pos.CENTER);

// TextArea outputArea = new TextArea();
// outputArea.setEditable(false);
// outputArea.setPrefHeight(400);

// VBox layoutInverse = new VBox(20, splTitle, sizeBox, methodBox, matrixGrid,
// buttonBox, outputArea);
// layoutInverse.setAlignment(Pos.TOP_CENTER);
// layoutInverse.setPadding(new Insets(20));
// layoutInverse.setStyle("-fx-background-color: #f0f8ff");

// Scene sceneInverse = new Scene(layoutInverse, 600, 600);

// btnBack.setOnAction(e -> stage.setScene(sceneMenu));

// ChangeListener<String> regenerate = (obs, oldVal, newVal) -> {
// matrixGrid.getChildren().clear();
// try {
// int rows = Integer.parseInt(tfRow.getText());
// int cols = Integer.parseInt(tfCol.getText());

// if (rows > 11) {
// rows = 11;
// tfRow.setText("11");
// Alert alert = new Alert(Alert.AlertType.WARNING, "Jumlah baris maksimal
// 11!");
// alert.showAndWait();
// }

// if (cols > 11) {
// cols = 11;
// tfCol.setText("11");
// Alert alert = new Alert(Alert.AlertType.WARNING, "Jumlah kolom maksimal
// 11!");
// alert.showAndWait();
// }

// for (int i = 0; i < rows; i++) {
// for (int j = 0; j < cols; j++) {
// TextField tf = new TextField();
// tf.setPrefWidth(50);
// matrixGrid.add(tf, j, i);
// }
// }
// } catch (NumberFormatException ignored) {
// }
// };
// System.setOut(new java.io.PrintStream(new ConsoleRedirect(outputArea),
// true));
// System.setErr(new java.io.PrintStream(new ConsoleRedirect(outputArea),
// true));
// tfRow.textProperty().addListener(regenerate);
// tfCol.textProperty().addListener(regenerate);

// btnStart.setOnAction(e -> {
// try {
// int rows = Integer.parseInt(tfRow.getText());
// int cols = Integer.parseInt(tfCol.getText());

// Matrix m = new Matrix(rows, cols);

// for (Node node : matrixGrid.getChildren()) {
// if (node instanceof TextField) {
// Integer colIndex = GridPane.getColumnIndex(node);
// Integer rowIndex = GridPane.getRowIndex(node);
// int col = (colIndex == null) ? 0 : colIndex;
// int row = (rowIndex == null) ? 0 : rowIndex;

// String text = ((TextField) node).getText().trim();
// double value = text.isEmpty() ? 0 : Double.parseDouble(text);
// m.setElement(row, col, value);
// }
// }
// StringBuilder savedata = new StringBuilder();
// String result = "=== Jalankan Determinan ===\n"
// + "Metode: " + cbMethod.getValue() + "\n"
// + "Matrix input:\n"
// + Matrix.matrixToString(m);

// if (rows != cols) {
// Alert alert = new Alert(Alert.AlertType.ERROR,
// "Inverse hanya bisa dihitung untuk matrix persegi!");
// alert.showAndWait();
// return;
// }

// switch (cbMethod.getValue()) {
// case "Metode Augmented":
// try {
// Matrix inv1 = InverseSolver.inverseMetodeAugment(m);
// System.out
// .println("=== Hasil Inverse Metode Augmented ===\n" +
// Matrix.matrixToString(inv1));
// } catch (Exception ex) {
// result += "\nError: " + ex.getMessage();
// }
// break;

// case "Metode Adjoin":
// try {
// Matrix inv2 = InverseSolver.inverseMetodeAdjoin(m);
// System.out
// .println("=== Hasil Inverse Metode Adjoin ===\n" +
// Matrix.matrixToString(inv2));
// } catch (Exception ex) {
// result += "\nError: " + ex.getMessage();
// }
// break;

// default:
// result += "\nMetode tidak dikenal.";
// break;
// }

// outputArea.setText(result);

// } catch (NumberFormatException ex) {
// Alert alert = new Alert(Alert.AlertType.ERROR, "Masukkan angka valid!");
// alert.showAndWait();
// }
// });

// return sceneInverse;
// }

// public static void main(String[] args) {
// launch(args);
// }

// public class ConsoleRedirect extends OutputStream {
// private TextArea output;

// public ConsoleRedirect(TextArea ta) {
// this.output = ta;
// }

// @Override
// public void write(int b) {
// // Panggil di JavaFX Thread biar aman
// Platform.runLater(() -> output.appendText(String.valueOf((char) b)));
// }
// }
// }
