package algeo;

import java.util.Scanner;
import java.io.File;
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
                            } else {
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
                            } else {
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
                    System.out.println("2. Metode Berzier Kubik");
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
                                    continue;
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
                    Input.RegressionInput inputData = Input.inputRegresiPolinomialBerganda(sc,
                            saveData);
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
                        RegresiSolver.evaluasiModel(hasilRegresi.beta, hasilRegresi.termExponents,
                                A.getKolom() - 1,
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
                    System.out.print("Apakah anda ingin menyimpan data? [Y / n] : ");
                    String save = sc.nextLine();
                    if (save.equalsIgnoreCase("Y")) {
                        System.out.print("Masukkan nama file yang akan disimpan : ");
                        String filename = sc.nextLine();

                        String folderName = "output";
                        File folder = new File(folderName);
                        if (!folder.exists()) {
                            if (folder.mkdirs()) {
                                System.out.println("Folder '" + folderName + "' berhasil dibuat.");
                            } else {
                                System.out.println("Gagal membuat folder '" + folderName + "'.");
                            }
                        }

                        if (!filename.endsWith(".txt")) {
                            filename += ".txt";
                        }

                        File file = new File(folder, filename);

                        try (FileWriter writer = new FileWriter(file)) {
                            writer.write(saveData.toString());
                            System.out.println("Data berhasil disimpan ke file: " + file.getAbsolutePath());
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

// import java.io.IOException;
// import java.io.OutputStream;
// import java.nio.file.Files;
// import java.nio.file.Path;
// import java.nio.file.Paths;
// import java.util.List;
// import java.util.Locale;

// import algeo.modules.Input;
// import algeo.modules.Input.RegressionInput;
// import algeo.modules.matrix.DeterminanSolver;
// import algeo.modules.matrix.InterpolasiSolver;
// import algeo.modules.matrix.InverseSolver;
// import algeo.modules.matrix.Matrix;
// import algeo.modules.matrix.RegresiSolver;
// import algeo.modules.matrix.SPLSolver;
// import javafx.application.Application;
// import javafx.application.Platform;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.layout.*;
// import javafx.stage.Modality;
// import javafx.stage.Stage;
// import javafx.scene.Node;
// import javafx.beans.value.ChangeListener;
// import javafx.fxml.FXML;
// import javafx.fxml.FXMLLoader;
// import javafx.geometry.Insets;

// public class App extends Application {
//     @FXML
//     private Button btnSPL;
//     @FXML
//     private Button btnDet;
//     @FXML
//     private Button btnInv;
//     @FXML
//     private Button btnInterp;
//     @FXML
//     private Button btnReg;
//     @FXML
//     private Button btnPoisson;
//     @FXML
//     private Button btnKeluar;
//     @FXML
//     private Button btnEval;
//     @FXML
//     private TextField tfRow;
//     @FXML
//     private TextField tfCol;
//     @FXML
//     private TextField tfEval;
//     @FXML
//     private TextField tfEvaly;
//     @FXML
//     private TextField tfDeg;
//     @FXML
//     private ComboBox<String> cbMethod;
//     @FXML
//     private GridPane matrixGrid;
//     @FXML
//     private Button btnStart;
//     @FXML
//     private Button btnSave;
//     @FXML
//     private Button btnBack;
//     @FXML
//     private HBox evalContainer;
//     @FXML
//     private TextArea outputArea;
//     private StringBuilder saveData = new StringBuilder();
//     private double[] lastPolinomialKoef = null;
//     private boolean loadingFromFile = false;

//     @Override
//     public void start(Stage stage) throws Exception {
//         FXMLLoader loader = new FXMLLoader(getClass().getResource("/ui/Menu.fxml"));
//         loader.setController(this);
//         Scene sceneMenu = new Scene(loader.load());

//         // Handler tombol
//         btnSPL.setOnAction(e -> {
//             try {
//                 Scene sceneSPL = loadSPLScene(stage, sceneMenu);
//                 stage.setScene(sceneSPL);
//             } catch (Exception ex) {
//                 ex.printStackTrace();
//             }
//         });
//         btnDet.setOnAction(e -> {
//             try {
//                 Scene sceneSPL = loadDetScene(stage, sceneMenu);
//                 stage.setScene(sceneSPL);
//             } catch (Exception ex) {
//                 ex.printStackTrace();
//             }
//         });
//         btnInv.setOnAction(e -> {
//             try {
//                 Scene sceneSPL = loadInverseScene(stage, sceneMenu);
//                 stage.setScene(sceneSPL);
//             } catch (Exception ex) {
//                 ex.printStackTrace();
//             }
//         });
//         btnInterp.setOnAction(e -> {
//             try {
//                 Scene sceneSPL = loadInterpolasiScene(stage, sceneMenu);
//                 stage.setScene(sceneSPL);
//             } catch (Exception ex) {
//                 ex.printStackTrace();
//             }
//         });
//         btnReg.setOnAction(e -> {
//             try {
//                 Scene sceneSPL = loadRegresiScene(stage, sceneMenu);
//                 stage.setScene(sceneSPL);
//             } catch (Exception ex) {
//                 ex.printStackTrace();
//             }
//         });
//         // btnPoisson.setOnAction(e -> stage.setScene(createPoissonScene(stage,
//         // sceneMenu)));
//         btnKeluar.setOnAction(e -> stage.close());

//         stage.setTitle("Matrix Calculator");
//         stage.setScene(sceneMenu);
//         stage.show();
//     }

//     private void regenerateGrid() {
//         matrixGrid.getChildren().clear();
//         try {
//             int rows = Integer.parseInt(tfRow.getText());
//             int cols = Integer.parseInt(tfCol.getText());

//             if (rows > 11)
//                 rows = 11;
//             if (cols > 11)
//                 cols = 11;

//             for (int i = 0; i < rows; i++) {
//                 for (int j = 0; j < cols; j++) {
//                     TextField tf = new TextField();
//                     tf.setPrefWidth(50);
//                     matrixGrid.add(tf, j, i);
//                 }
//             }
//         } catch (NumberFormatException ignored) {
//         }
//     }

//     private void regenerateGridForRegresi() {
//         matrixGrid.getChildren().clear();
//         try {
//             int rows = Integer.parseInt(tfRow.getText());
//             int cols = Integer.parseInt(tfCol.getText());

//             if (cols > 4)
//                 cols = 4;

//             for (int i = 0; i < rows; i++) {
//                 for (int j = 0; j < cols; j++) {
//                     TextField tf = new TextField();
//                     tf.setPrefWidth(50);
//                     matrixGrid.add(tf, j, i);
//                 }
//             }
//         } catch (NumberFormatException ignored) {
//         }
//     }

//     private Scene loadSPLScene(Stage stage, Scene sceneMenu) throws Exception {
//         FXMLLoader loader = new FXMLLoader(getClass().getResource("/ui/Spl.fxml"));
//         loader.setController(this); // gunakan controller yang sama
//         VBox root = loader.load();

//         cbMethod.getItems().addAll(
//                 "Eliminasi Gauss",
//                 "Eliminasi Gauss-Jordan",
//                 "Cramer",
//                 "Matriks Balikan");
//         cbMethod.setValue("Eliminasi Gauss");

//         ChangeListener<String> regenerate = (obs, oldVal, newVal) -> regenerateGrid();
//         tfRow.textProperty().addListener(regenerate);
//         tfCol.textProperty().addListener(regenerate);

//         btnBack.setOnAction(e -> stage.setScene(sceneMenu));

//         btnSave.setOnAction(e -> {
//             try {
//                 showSavePopup(outputArea, saveData);
//             } catch (IOException ex) {
//                 ex.printStackTrace();
//             }
//         });
//         Button btnFile = new Button("Input dari File");
//         btnFile.setOnAction(e -> {
//             try {
//                 handleFileInput(matrixGrid, tfRow, tfCol, outputArea, "spl");
//             } catch (IOException ex) {
//                 ex.printStackTrace();
//             }
//         });
//         VBox.setMargin(btnFile, new Insets(10, 0, 10, 0));
//         root.getChildren().add(2, btnFile);
//         btnStart.setOnAction(e -> jalankanSPL(saveData));

//         return new Scene(root, 700, 700);
//     }

//     private void jalankanSPL(StringBuilder saveData) {
//         try {
//             saveData.setLength(0);
//             int rows = Integer.parseInt(tfRow.getText());
//             int cols = Integer.parseInt(tfCol.getText());

//             Matrix m = new Matrix(rows, cols);

//             for (Node node : matrixGrid.getChildren()) {
//                 if (node instanceof TextField tf) {
//                     int row = GridPane.getRowIndex(node) != null ? GridPane.getRowIndex(node) : 0;
//                     int col = GridPane.getColumnIndex(node) != null ? GridPane.getColumnIndex(node) : 0;
//                     String text = tf.getText().trim();
//                     double value = 0;
//                     try {
//                         if (!text.isEmpty()) {
//                             value = Input.parseToken(text);
//                         }
//                     } catch (Exception e) {
//                         outputArea.appendText("Input tidak valid: " + e.getMessage() + "\n");
//                         return; // atau break; sesuai konteks
//                     }
//                     m.setElement(row, col, value);
//                 }
//             }

//             String result = "=== Jalankan SPL ===\n"
//                     + "Metode: " + cbMethod.getValue() + "\n"
//                     + "Matrix input:\n"
//                     + Matrix.matrixToString(m);

//             switch (cbMethod.getValue()) {
//                 case "Eliminasi Gauss" -> {
//                     saveData.append("=== SPL Metode Eliminasi Gauss ===\n\n");
//                     saveData.append("=== Input ===\n");
//                     for (int i = 0; i < m.getBaris(); i++) {
//                         for (int j = 0; j < m.getKolom(); j++) {
//                             saveData.append(Matrix.formatAngka(m.getElement(i, j)) + " ");
//                         }
//                         saveData.append("\n");
//                     }
//                     result += "\nHasil:\n" + SPLSolver.eliminasiGauss(m, saveData);
//                 }
//                 case "Eliminasi Gauss-Jordan" -> {
//                     saveData.append("=== SPL Metode Eliminasi Gauss-Jordan ===\n\n");
//                     saveData.append("=== Input ===\n");
//                     for (int i = 0; i < m.getBaris(); i++) {
//                         for (int j = 0; j < m.getKolom(); j++) {
//                             saveData.append(Matrix.formatAngka(m.getElement(i, j)) + " ");
//                         }
//                         saveData.append("\n");
//                     }
//                     result += "\nHasil:\n" + SPLSolver.eliminasiGaussJordan(m, saveData);
//                 }
//                 case "Cramer" -> {
//                     try {
//                         saveData.append("=== SPL Metode Cramer ===\n\n");
//                         saveData.append("=== Input ===\n");
//                         for (int i = 0; i < m.getBaris(); i++) {
//                             for (int j = 0; j < m.getKolom(); j++) {
//                                 saveData.append(m.getElement(i, j) + " ");
//                             }
//                             saveData.append("\n");
//                         }
//                         result += "\nHasil:\n" + SPLSolver.kaidahCramer(m, false, saveData);
//                     } catch (Exception ex) {
//                         result += "\nError: " + ex.getMessage();
//                     }
//                 }
//                 case "Matriks Balikan" -> {
//                     try {
//                         System.setOut(new java.io.PrintStream(new ConsoleRedirect(outputArea),
//                                 true));
//                         System.setErr(new java.io.PrintStream(new ConsoleRedirect(outputArea),
//                                 true));
//                         saveData.append("=== SPL Metode Matriks Balikan ===\n\n");
//                         saveData.append("=== Input ===\n");
//                         for (int i = 0; i < m.getBaris(); i++) {
//                             for (int j = 0; j < m.getKolom(); j++) {
//                                 saveData.append(m.getElement(i, j) + " ");
//                             }
//                             saveData.append("\n");
//                         }
//                         SPLSolver.metodeMatriksBalikan(m, true, saveData);
//                         result += "\nHasil metode matriks balikan ditampilkan di output.";
//                     } catch (IllegalArgumentException ex) {
//                         result += "\nError: " + ex.getMessage();
//                     }
//                 }
//                 default -> result += "\nMetode tidak dikenal.";
//             }

//             outputArea.setText(result);

//         } catch (NumberFormatException ex) {
//             Alert alert = new Alert(Alert.AlertType.ERROR, "Masukkan angka valid!");
//             alert.showAndWait();
//         }
//     }

//     private Scene loadDetScene(Stage stage, Scene sceneMenu) throws Exception {
//         FXMLLoader loader = new FXMLLoader(getClass().getResource("/ui/Determinan.fxml"));
//         loader.setController(this);
//         VBox root = loader.load();

//         cbMethod.getItems().addAll(
//                 "Reduksi Baris",
//                 "Ekspansi Kofaktor");
//         cbMethod.setValue("Reduksi Baris");

//         ChangeListener<String> regenerate = (obs, oldVal, newVal) -> regenerateGrid();
//         tfRow.textProperty().addListener(regenerate);
//         tfCol.textProperty().addListener(regenerate);

//         btnBack.setOnAction(e -> stage.setScene(sceneMenu));
//         btnSave.setOnAction(e -> {
//             try {
//                 showSavePopup(outputArea, saveData);
//             } catch (IOException ex) {
//                 ex.printStackTrace();
//             }
//         });
//         Button btnFile = new Button("Input dari File");
//         btnFile.setOnAction(e -> {
//             try {
//                 handleFileInput(matrixGrid, tfRow, tfCol, outputArea, "determinan");
//             } catch (IOException ex) {
//                 ex.printStackTrace();
//             }
//         });
//         VBox.setMargin(btnFile, new Insets(10, 0, 10, 0));
//         root.getChildren().add(2, btnFile);
//         btnStart.setOnAction(e -> jalankanDet(saveData));

//         return new Scene(root, 700, 700);
//     }

//     private void jalankanDet(StringBuilder saveData) {
//         try {
//             saveData.setLength(0);
//             System.setOut(new java.io.PrintStream(new ConsoleRedirect(outputArea),
//                     true));
//             System.setErr(new java.io.PrintStream(new ConsoleRedirect(outputArea),
//                     true));
//             int rows = Integer.parseInt(tfRow.getText());
//             int cols = Integer.parseInt(tfCol.getText());

//             Matrix m = new Matrix(rows, cols);

//             for (Node node : matrixGrid.getChildren()) {
//                 if (node instanceof TextField) {
//                     Integer colIndex = GridPane.getColumnIndex(node);
//                     Integer rowIndex = GridPane.getRowIndex(node);
//                     int col = (colIndex == null) ? 0 : colIndex;
//                     int row = (rowIndex == null) ? 0 : rowIndex;

//                     String text = ((TextField) node).getText().trim();
//                     double value = 0;
//                     try {
//                         if (!text.isEmpty()) {
//                             value = Input.parseToken(text);
//                         }
//                     } catch (Exception e) {
//                         outputArea.appendText("Input tidak valid: " + e.getMessage() + "\n");
//                         return;
//                     }
//                     m.setElement(row, col, value);
//                 }
//             }
//             String result = "=== Jalankan Determinan ===\n"
//                     + "Metode: " + cbMethod.getValue() + "\n"
//                     + "Matrix input:\n"
//                     + Matrix.matrixToString(m);

//             if (rows != cols) {
//                 Alert alert = new Alert(Alert.AlertType.ERROR,
//                         "Determinan hanya bisa dihitung untuk matrix persegi!");
//                 alert.showAndWait();
//                 return;
//             }

//             switch (cbMethod.getValue()) {
//                 case "Reduksi Baris":
//                     try {
//                         saveData.append("=== Determinan Metode Reduksi Baris ===\n\n");
//                         saveData.append("=== Input ===\n");
//                         for (int i = 0; i < m.getBaris(); i++) {
//                             for (int j = 0; j < m.getKolom(); j++) {
//                                 saveData.append(m.getElement(i, j) + " ");
//                             }
//                             saveData.append("\n");
//                         }
//                         DeterminanSolver.DeterminantResult r1 = DeterminanSolver.langkahReduksiBaris(m, saveData);
//                         r1.displayLangkah();
//                     } catch (Exception ex) {
//                         result += "\nError: " + ex.getMessage();
//                     }
//                     break;

//                 case "Ekspansi Kofaktor":
//                     try {
//                         saveData.append("=== Determinan Metode Ekspansi Kofaktor ===\n\n");
//                         saveData.append("=== Input ===\n");
//                         for (int i = 0; i < m.getBaris(); i++) {
//                             for (int j = 0; j < m.getKolom(); j++) {
//                                 saveData.append(m.getElement(i, j) + " ");
//                             }
//                             saveData.append("\n");
//                         }
//                         DeterminanSolver.DeterminantResult r2 = DeterminanSolver.langkahEkspansiKofaktor(m,
//                                 saveData);
//                         r2.displayLangkah();
//                     } catch (Exception ex) {
//                         result += "\nError: " + ex.getMessage();
//                     }
//                     break;

//                 default:
//                     result += "\nMetode tidak dikenal.";
//                     break;
//             }

//             outputArea.setText(result);

//         } catch (NumberFormatException ex) {
//             Alert alert = new Alert(Alert.AlertType.ERROR, "Masukkan angka valid!");
//             alert.showAndWait();
//         }
//     }

//     private Scene loadInverseScene(Stage stage, Scene sceneMenu) throws Exception {
//         FXMLLoader loader = new FXMLLoader(getClass().getResource("/ui/Inverse.fxml"));
//         loader.setController(this); // gunakan controller yang sama
//         VBox root = loader.load();

//         cbMethod.getItems().addAll(
//                 "Metode Augmented",
//                 "Metode Adjoin");
//         cbMethod.setValue("Metode Augmented");

//         ChangeListener<String> regenerate = (obs, oldVal, newVal) -> regenerateGrid();
//         tfRow.textProperty().addListener(regenerate);
//         tfCol.textProperty().addListener(regenerate);
//         btnBack.setOnAction(e -> stage.setScene(sceneMenu));
//         btnSave.setOnAction(e -> {
//             try {
//                 showSavePopup(outputArea, saveData);
//             } catch (IOException ex) {
//                 ex.printStackTrace();
//             }
//         });
//         Button btnFile = new Button("Input dari File");
//         btnFile.setOnAction(e -> {
//             try {
//                 handleFileInput(matrixGrid, tfRow, tfCol, outputArea, "invers");
//             } catch (IOException ex) {
//                 ex.printStackTrace();
//             }
//         });
//         VBox.setMargin(btnFile, new Insets(10, 0, 10, 0));
//         root.getChildren().add(2, btnFile);
//         btnStart.setOnAction(e -> jalankanInverse(saveData));

//         return new Scene(root, 700, 700);
//     }

//     private void jalankanInverse(StringBuilder saveData) {
//         try {
//             saveData.setLength(0);
//             System.setOut(new java.io.PrintStream(new ConsoleRedirect(outputArea),
//                     true));
//             System.setErr(new java.io.PrintStream(new ConsoleRedirect(outputArea),
//                     true));
//             int rows = Integer.parseInt(tfRow.getText());
//             int cols = Integer.parseInt(tfCol.getText());

//             Matrix m = new Matrix(rows, cols);

//             for (Node node : matrixGrid.getChildren()) {
//                 if (node instanceof TextField) {
//                     Integer colIndex = GridPane.getColumnIndex(node);
//                     Integer rowIndex = GridPane.getRowIndex(node);
//                     int col = (colIndex == null) ? 0 : colIndex;
//                     int row = (rowIndex == null) ? 0 : rowIndex;

//                     String text = ((TextField) node).getText().trim();
//                     double value = 0;
//                     try {
//                         if (!text.isEmpty()) {
//                             value = Input.parseToken(text);
//                         }
//                     } catch (Exception e) {
//                         outputArea.appendText("Input tidak valid: " + e.getMessage() + "\n");
//                         return; // atau break; sesuai konteks
//                     }
//                     m.setElement(row, col, value);
//                 }
//             }
//             String result = "=== Jalankan Determinan ===\n"
//                     + "Metode: " + cbMethod.getValue() + "\n"
//                     + "Matrix input:\n"
//                     + Matrix.matrixToString(m);

//             if (rows != cols) {
//                 Alert alert = new Alert(Alert.AlertType.ERROR,
//                         "Inverse hanya bisa dihitung untuk matrix persegi!");
//                 alert.showAndWait();
//                 return;
//             }

//             switch (cbMethod.getValue()) {
//                 case "Metode Augmented":
//                     try {
//                         saveData.append("=== Inverse Metode Polinom ===\n\n");
//                         saveData.append("=== Input ===\n");
//                         for (int i = 0; i < m.getBaris(); i++) {
//                             for (int j = 0; j < m.getKolom(); j++) {
//                                 saveData.append(m.getElement(i, j) + " ");
//                             }
//                             saveData.append("\n");
//                         }
//                         Matrix inv1 = InverseSolver.inverseMetodeAugment(m);
//                         System.out
//                                 .println("=== Hasil Inverse Metode Augmented ===\n" +
//                                         Matrix.matrixToString(inv1));

//                         saveData.append("\n=== Hasil Inverse Metode Augmented ===\n");
//                         saveData.append(Matrix.matrixToString(inv1));
//                     } catch (Exception ex) {
//                         result += "\nError: " + ex.getMessage();
//                     }
//                     break;

//                 case "Metode Adjoin":
//                     try {
//                         saveData.append("=== Inverse Metode Adjoin ===\n\n");
//                         saveData.append("=== Input ===\n");
//                         for (int i = 0; i < m.getBaris(); i++) {
//                             for (int j = 0; j < m.getKolom(); j++) {
//                                 saveData.append(m.getElement(i, j) + " ");
//                             }
//                             saveData.append("\n");
//                         }

//                         Matrix inv2 = InverseSolver.inverseMetodeAdjoin(m);
//                         System.out
//                                 .println("=== Hasil Inverse Metode Adjoin ===\n" +
//                                         Matrix.matrixToString(inv2));
//                         saveData.append("\n=== Hasil Inverse Metode Augmented ===\n");
//                         saveData.append(Matrix.matrixToString(inv2));
//                     } catch (Exception ex) {
//                         result += "\nError: " + ex.getMessage();
//                     }
//                     break;

//                 default:
//                     result += "\nMetode tidak dikenal.";
//                     break;
//             }

//             outputArea.setText(result);

//         } catch (NumberFormatException ex) {
//             Alert alert = new Alert(Alert.AlertType.ERROR, "Masukkan angka valid!");
//             alert.showAndWait();
//         }
//     }

//     private Scene loadInterpolasiScene(Stage stage, Scene sceneMenu) throws Exception {
//         FXMLLoader loader = new FXMLLoader(getClass().getResource("/ui/Interpolasi.fxml"));
//         loader.setController(this);
//         VBox root = loader.load();

//         cbMethod.getItems().addAll("Interpolasi Polinom", "Interpolasi Bezier Kubik");
//         cbMethod.setValue("Interpolasi Polinom");

//         System.setOut(new java.io.PrintStream(new ConsoleRedirect(outputArea),
//                 true));
//         System.setErr(new java.io.PrintStream(new ConsoleRedirect(outputArea),
//                 true));

//         tfRow.textProperty().addListener((obs, oldVal, newVal) -> {
//             if (loadingFromFile)
//                 return;
//             matrixGrid.getChildren().clear();
//             try {
//                 int n = Integer.parseInt(newVal);
//                 if (n <= 0)
//                     return;

//                 matrixGrid.add(new Label("x"), 0, 0);
//                 matrixGrid.add(new Label("y"), 1, 0);

//                 for (int i = 0; i < n; i++) {
//                     TextField xField = new TextField();
//                     TextField yField = new TextField();
//                     matrixGrid.add(xField, 0, i + 1);
//                     matrixGrid.add(yField, 1, i + 1);
//                 }
//             } catch (NumberFormatException e) {
//                 // ignore
//             }
//         });
//         btnStart.setOnAction(e -> jalankanInterpolasi(saveData));
//         btnSave.setOnAction(e -> {
//             try {
//                 showSavePopup(outputArea, saveData);
//             } catch (IOException ex) {
//                 ex.printStackTrace();
//             }
//         });
//         Button btnFile = new Button("Input dari File");
//         btnFile.setOnAction(e -> {
//             try {
//                 handleFileInput(matrixGrid, tfRow, tfCol, outputArea, "interpolasi");
//             } catch (IOException ex) {
//                 ex.printStackTrace();
//             }
//         });
//         VBox.setMargin(btnFile, new Insets(10, 0, 10, 0));
//         root.getChildren().add(2, btnFile);
//         btnBack.setOnAction(e -> stage.setScene(sceneMenu));

//         return new Scene(root, 600, 550);
//     }

//     private void jalankanInterpolasi(StringBuilder saveData) {
//         outputArea.clear();
//         try {
//             saveData.setLength(0);
//             int n = Integer.parseInt(tfRow.getText());
//             if (n <= 0) {
//                 outputArea.setText("Jumlah titik harus lebih dari 0!");
//                 return;
//             }

//             // Ambil data titik dari grid
//             double range[] = new double[2];
//             double[] x = new double[n];
//             double[] y = new double[n];
//             for (int i = 0; i < n; i++) {
//                 TextField xField = (TextField) getNodeFromGridPane(matrixGrid, 0, i + 1);
//                 TextField yField = (TextField) getNodeFromGridPane(matrixGrid, 1, i + 1);
//                 x[i] = Input.parseToken(xField.getText());
//                 y[i] = Input.parseToken(yField.getText());
//             }

//             String method = cbMethod.getValue();

//             switch (method) {
//                 case "Interpolasi Polinom":
//                     saveData.append("=== Interpolasi Metode Polinom ===\n\n");
//                     saveData.append("=== Input ===\n");
//                     Matrix polinom = new Matrix(n, n + 1);
//                     for (int i = 0; i < n; i++) {
//                         for (int j = 0; j < n; j++)
//                             polinom.setElement(i, j, Math.pow(x[i], j));
//                         polinom.setElement(i, n, y[i]);
//                         if (i == 0) {
//                             range[0] = x[i];
//                             range[1] = x[i];
//                         } else {
//                             if (range[0] > x[i]) {
//                                 range[0] = x[i];
//                             }
//                             if (range[1] < x[i]) {
//                                 range[1] = x[i];
//                             }
//                         }
//                         saveData.append(String.format(Locale.US, "%.3f %.3f\n", x[i], y[i]));
//                     }
//                     InterpolasiSolver solver1 = new InterpolasiSolver(polinom);
//                     lastPolinomialKoef = solver1.interpolasiPolinom(saveData);
//                     break;

//                 case "Interpolasi Bezier Kubik":
//                     saveData.append("=== Interpolasi Bezier Kubik ===\n\n");
//                     saveData.append("=== Input ===\n");
//                     double[][] points = new double[n][2];
//                     for (int i = 0; i < n; i++) {
//                         points[i][0] = x[i];
//                         points[i][1] = y[i];
//                         saveData.append(String.format(Locale.US, "%.3f %.3f\n", x[i], y[i]));
//                     }
//                     InterpolasiSolver solver2 = new InterpolasiSolver(null);
//                     solver2.interpolasiSplinaBezierKubik(points, saveData);
//                     lastPolinomialKoef = null;
//                     break;

//                 default:
//                     saveData.append("Metode belum dipilih!");
//             }

//             outputArea.setText(saveData.toString());

//             btnEval.setOnAction(ev -> {
//                 try {
//                     double xEval;
//                     try {
//                         xEval = Input.parseToken(tfEval.getText());
//                     } catch (Exception e) {
//                         outputArea.appendText("ERROR: Nilai x tidak valid.\n");
//                         return;
//                     }
//                     String result;
//                     switch (method) {
//                         case "Interpolasi Polinom":
//                             if (xEval >= range[0] && xEval <= range[1]) {
//                                 if (lastPolinomialKoef == null)
//                                     result = "ERROR: Polinom belum dihitung.\n";
//                                 else
//                                     result = InterpolasiSolver.evaluasiPolinom(lastPolinomialKoef, xEval);
//                             } else {
//                                 result = String.format(Locale.US, "Nilai X diluar range [%.3f, %.3f]\n",
//                                         range[0],
//                                         range[1]);
//                             }
//                             break;

//                         case "Interpolasi Bezier Kubik":
//                             result = InterpolasiSolver.evaluasiSplinaBezier(xEval);
//                             break;

//                         default:
//                             result = "ERROR: Metode interpolasi belum dipilih!\n";
//                     }
//                     outputArea.appendText(result);
//                 } catch (NumberFormatException ex) {
//                     outputArea.appendText("ERROR: Masukkan nilai x yang valid.\n");
//                 }
//             });

//         } catch (

//         Exception ex) {
//             outputArea.setText("Terjadi kesalahan: " + ex.getMessage());
//             ex.printStackTrace();
//         }
//     }

//     private Scene loadRegresiScene(Stage stage, Scene sceneMenu) throws Exception {
//         FXMLLoader loader = new FXMLLoader(getClass().getResource("/ui/Regresi.fxml"));
//         loader.setController(this);
//         VBox root = loader.load();

//         // Set metode regresi
//         cbMethod.getItems().addAll("Regresi Polinomial Berganda");
//         cbMethod.setValue("Regresi Polinomial Berganda");

//         // Redirect output ke TextArea
//         System.setOut(new java.io.PrintStream(new ConsoleRedirect(outputArea), true));
//         System.setErr(new java.io.PrintStream(new ConsoleRedirect(outputArea), true));

//         // Regenerasi grid kalau jumlah baris/kolom berubah
//         ChangeListener<String> regenerate = (obs, oldVal, newVal) -> regenerateGridForRegresi();
//         tfRow.textProperty().addListener(regenerate);
//         tfCol.textProperty().addListener(regenerate);

//         Button btnFile = new Button("Input dari File");
//         btnFile.setOnAction(e -> {
//             try {
//                 handleFileInput(matrixGrid, tfRow, tfCol, outputArea, "regresi");
//             } catch (IOException ex) {
//                 ex.printStackTrace();
//             }
//         });
//         VBox.setMargin(btnFile, new Insets(10, 0, 10, 0));
//         root.getChildren().add(2, btnFile); // taruh di atas tombol Start
//         btnStart.setOnAction(e -> jalankanRegresi(saveData));

//         btnSave.setOnAction(e -> {
//             try {
//                 showSavePopup(outputArea, saveData);
//             } catch (IOException ex) {
//                 ex.printStackTrace();
//             }
//         });

//         btnBack.setOnAction(e -> stage.setScene(sceneMenu));

//         tfCol.textProperty().addListener((obs, oldVal, newVal) -> {
//             evalContainer.getChildren().clear();
//             try {
//                 int col = Integer.parseInt(newVal.trim());
//                 int numX = Math.max(col - 1, 1);
//                 for (int i = 1; i <= numX; i++) {
//                     TextField tfX = new TextField();
//                     tfX.setPromptText("x" + i);
//                     tfX.setPrefWidth(60);
//                     evalContainer.getChildren().add(tfX);
//                 }
//             } catch (NumberFormatException ignored) {
//                 evalContainer.getChildren().clear();
//             }
//         });

//         return new Scene(root, 700, 700);
//     }

//     private void jalankanRegresi(StringBuilder saveData) {
//         outputArea.clear();
//         saveData.setLength(0);

//         try {
//             int n = Integer.parseInt(tfRow.getText());
//             int m = Integer.parseInt(tfCol.getText());

//             if (n <= 0 || m <= 1) {
//                 outputArea.setText("Jumlah baris dan kolom tidak valid!");
//                 return;
//             }

//             saveData.append("=== Regresi Polinomial Berganda ===\n\n");
//             saveData.append("=== Input ===\n");

//             Matrix dataMatrix = new Matrix(n, m);
//             for (Node node : matrixGrid.getChildren()) {
//                 if (node instanceof TextField) {
//                     Integer colIndex = GridPane.getColumnIndex(node);
//                     Integer rowIndex = GridPane.getRowIndex(node);
//                     int col = (colIndex == null) ? 0 : colIndex;
//                     int row = (rowIndex == null) ? 0 : rowIndex;

//                     String text = ((TextField) node).getText().trim();
//                     if (text.isEmpty())
//                         continue;

//                     saveData.append(text).append(" ");
//                     double value = Input.parseToken(text);
//                     dataMatrix.setElement(row, col, value);
//                     if (colIndex + 1 == m) {
//                         saveData.append("\n");
//                     }
//                 }
//             }

//             int derajat = 1;

//             try {
//                 derajat = Integer.parseInt(tfDeg.getText().trim());
//                 saveData.append("Derajat : ").append(derajat).append("\n");
//             } catch (Exception ignored) {
//             }

//             if (derajat > 3) {
//                 System.out.println("Derajat terbatas <= 3\n");
//                 return;
//             }

//             Input.RegressionInput inputData = new Input.RegressionInput(dataMatrix, derajat);

//             RegresiSolver.RegressionResult hasilRegresi = RegresiSolver.regresiPolinomialBerganda(
//                     inputData.dataMatrix, inputData.derajat);

//             if (hasilRegresi.equation != null) {
//                 saveData.append("\n=== Persamaan Regresi Polinomial Berganda ===\n");
//                 saveData.append(hasilRegresi.equation).append("\n");
//             }

//             outputArea.setText(saveData.toString());

//             btnEval.setOnAction(ev -> {
//                 try {
//                     int numX = inputData.dataMatrix.getKolom() - 1;
//                     double[] xVals = new double[numX];

//                     for (int i = 0; i < numX; i++) {
//                         TextField tfX = (TextField) evalContainer.getChildren().get(i);
//                         xVals[i] = Input.parseToken(tfX.getText());
//                     }

//                     String yInput = tfEvaly.getText(); // ambil nilai Y opsional

//                     String result = RegresiSolver.evaluasiModel(
//                             hasilRegresi.beta, hasilRegresi.termExponents, numX, xVals, yInput);

//                     outputArea.appendText("\n" + result + "\n");

//                 } catch (Exception ex) {
//                     outputArea.appendText("ERROR: " + ex.getMessage() + "\n");
//                 }
//             });

//         } catch (Exception ex) {
//             ex.printStackTrace();
//             outputArea.setText("Terjadi kesalahan: " + ex.getMessage());
//         }
//     }

//     private Node getNodeFromGridPane(GridPane grid, int col, int row) {
//         for (Node node : grid.getChildren()) {
//             if (GridPane.getColumnIndex(node) == col && GridPane.getRowIndex(node) == row) {
//                 return node;
//             }
//         }
//         return null;
//     }

//     private void showSavePopup(TextArea outputArea, StringBuilder saveData)
//             throws IOException {
//         if (outputArea.getText().isEmpty()) {
//             Alert alert = new Alert(Alert.AlertType.ERROR);
//             alert.setTitle("Error");
//             alert.setHeaderText("TextArea kosong!");
//             alert.setContentText("Tidak ada data untuk disimpan.");
//             alert.showAndWait();
//             return;
//         }

//         FXMLLoader loader = new FXMLLoader(getClass().getResource("/ui/SaveForm.fxml"));
//         VBox root = loader.load();

//         TextField tfFileName = (TextField) root.lookup("#tfFileName");
//         Button btnOk = (Button) root.lookup("#btnOk");
//         Button btnCancel = (Button) root.lookup("#btnCancel");

//         Stage stage = new Stage();
//         stage.setTitle("Simpan File");
//         stage.setScene(new Scene(root));
//         stage.initModality(Modality.APPLICATION_MODAL);

//         btnOk.setOnAction(e -> {
//             String fileName = tfFileName.getText().trim();
//             String folderName = "output";
//             if (!fileName.isEmpty()) {
//                 try {
//                     // buat folder kalau belum ada
//                     Path folderPath = Paths.get(folderName);
//                     if (!Files.exists(folderPath)) {
//                         Files.createDirectories(folderPath);
//                     }

//                     // buat path lengkap untuk file
//                     Path filePath = folderPath.resolve(fileName + ".txt");

//                     // tulis saveData ke file
//                     Files.writeString(filePath, saveData);

//                     // tampilkan di outputArea
//                     outputArea.appendText("File berhasil disimpan: " + filePath.toString() +
//                             "\n");

//                     // alert sukses
//                     Alert success = new Alert(Alert.AlertType.INFORMATION);
//                     success.setTitle("Sukses");
//                     success.setHeaderText("File berhasil disimpan!");
//                     success.setContentText("Lokasi: " + filePath.toString());
//                     success.showAndWait();

//                     stage.close();
//                 } catch (IOException ex) {
//                     ex.printStackTrace();
//                     outputArea.appendText("Gagal menyimpan file: " + ex.getMessage() + "\n");
//                     Alert error = new Alert(Alert.AlertType.ERROR);
//                     error.setTitle("Error");
//                     error.setHeaderText("Gagal menyimpan file!");
//                     error.setContentText(ex.getMessage());
//                     error.showAndWait();
//                 }
//             } else {
//                 outputArea.appendText("Nama file kosong!\n");
//                 Alert error = new Alert(Alert.AlertType.ERROR);
//                 error.setTitle("Error");
//                 error.setHeaderText("Nama file kosong!");
//                 error.showAndWait();
//             }
//         });

//         btnCancel.setOnAction(e -> stage.close());

//         stage.showAndWait();
//     }

//     public static void main(String[] args) {
//         launch(args);
//     }

//     public class ConsoleRedirect extends OutputStream {
//         private TextArea output;

//         public ConsoleRedirect(TextArea ta) {
//             this.output = ta;
//         }

//         @Override
//         public void write(int b) {
//             // Panggil di JavaFX Thread biar aman
//             Platform.runLater(() -> output.appendText(String.valueOf((char) b)));
//         }
//     }

//     private void handleFileInput(GridPane grid, TextField tfRow, TextField tfCol, TextArea outputArea, String mode)
//             throws IOException {
//         javafx.stage.FileChooser fileChooser = new javafx.stage.FileChooser();
//         fileChooser.setTitle("Pilih File Input");
//         fileChooser.getExtensionFilters().add(new javafx.stage.FileChooser.ExtensionFilter("Text Files", "*.txt"));
//         java.io.File file = fileChooser.showOpenDialog(null);
//         if (file == null)
//             return;

//         List<String> lines = java.nio.file.Files.readAllLines(file.toPath());
//         if (lines.isEmpty()) {
//             outputArea.appendText("File kosong.\n");
//             return;
//         }

//         grid.getChildren().clear();

//         int rows = lines.size();
//         int cols = lines.get(0).trim().split("\\s+").length;

//         loadingFromFile = true;
//         tfRow.setText(String.valueOf(rows));
//         if (!mode.equals("interpolasi")) {
//             if (tfCol != null)
//                 tfCol.setText(String.valueOf(cols));
//         }
//         loadingFromFile = false;

//         outputArea.appendText("Membaca file: " + file.getName() + "\n");

//         switch (mode.toLowerCase()) {

//             case "spl":
//             case "determinan":
//             case "invers": {
//                 outputArea.appendText("Mode: Matriks (SPL/Determinan/Invers)\n");

//                 for (int i = 0; i < rows; i++) {
//                     String[] tokens = lines.get(i).trim().split("\\s+");
//                     for (int j = 0; j < cols; j++) {
//                         TextField tf = new TextField(tokens[j]);
//                         tf.setPrefWidth(50);
//                         grid.add(tf, j, i);
//                     }
//                 }

//                 if (rows != cols && (mode.equals("determinan") || mode.equals("invers"))) {
//                     outputArea.appendText("Peringatan: Matriks tidak persegi, operasi mungkin tidak valid.\n");
//                 } else {
//                     outputArea.appendText("Matriks dimuat dengan ukuran: " + rows + "x" + cols + "\n");
//                 }
//                 break;
//             }

//             case "interpolasi": {
//                 outputArea.appendText("Mode: Interpolasi (titik x, y)\n");

//                 if (cols != 2) {
//                     outputArea.appendText("Error: Format file interpolasi harus 2 kolom (x dan y).\n");
//                     return;
//                 }

//                 grid.add(new Label("x"), 0, 0);
//                 grid.add(new Label("y"), 1, 0);

//                 for (int i = 0; i < rows; i++) {
//                     String[] tokens = lines.get(i).trim().split("\\s+");
//                     TextField tfX = new TextField(tokens[0]);
//                     TextField tfY = new TextField(tokens[1]);
//                     grid.add(tfX, 0, i + 1);
//                     grid.add(tfY, 1, i + 1);
//                 }

//                 outputArea.appendText(rows + " titik (x, y) berhasil dimuat.\n");
//                 break;
//             }

//             case "regresi": {
//                 outputArea.appendText("Mode: Regresi Polinomial Berganda\n");

//                 boolean adaDerajat = false;
//                 int derajat = 1;
//                 String[] lastRow = lines.get(rows - 1).trim().split("\\s+");
//                 if (lastRow.length == 1) {
//                     adaDerajat = true;
//                     derajat = Integer.parseInt(lastRow[0]);
//                     rows -= 1;
//                 }

//                 tfRow.setText(String.valueOf(rows));
//                 tfCol.setText(String.valueOf(cols));

//                 for (int i = 0; i < rows; i++) {
//                     String[] tokens = lines.get(i).trim().split("\\s+");
//                     for (int j = 0; j < cols; j++) {
//                         TextField tf = new TextField(tokens[j]);
//                         tf.setPrefWidth(50);
//                         grid.add(tf, j, i);
//                     }
//                 }

//                 if (adaDerajat) {
//                     outputArea.appendText("Data regresi dimuat (" + rows + " baris, " + cols
//                             + " kolom), derajat: " + derajat + "\n");
//                 } else {
//                     outputArea.appendText("Data regresi dimuat (" + rows + " baris, " + cols + " kolom)\n");
//                 }

//                 if (tfDeg != null && adaDerajat) {
//                     tfDeg.setText(String.valueOf(derajat));
//                 }

//                 break;
//             }

//             default:
//                 outputArea.appendText("Mode tidak dikenali: " + mode + "\n");
//                 break;
//         }
//     }
// }
