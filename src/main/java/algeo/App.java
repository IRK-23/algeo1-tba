// package algeo;

// import java.util.Scanner;
// import java.io.FileWriter;
// import java.io.IOException;

// import algeo.modules.*;
// import algeo.modules.matrix.*;

// public class App {
// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in); // cuma sekali buat semua input

// while (true) {
// try {
// boolean isSave = false;
// System.out.println("=== TBA System ===");
// System.out.println("Pilih modul yang ingin digunakan:");
// System.out.println("1. SPL (Sistem Persamaan Linear)");
// System.out.println("2. Determinan");
// System.out.println("3. Invers Matriks");
// System.out.println("4. Interpolasi");
// System.out.println("5. Regresi Linier Berganda");
// System.out.println("6. Keluar");
// System.out.print("Masukkan perintah: ");

// if (!sc.hasNextLine()) {
// System.out.println("Input tertutup. Keluar dari program.");
// break;
// }
// String command = sc.nextLine().trim();
// StringBuilder saveData = new StringBuilder();
// if (command.equalsIgnoreCase("1") || command.equalsIgnoreCase("SPL")) {
// System.out.println("=== Modul SPL ===");
// System.out.println("Pilih metode penyelesaian SPL:");
// System.out.println("1. Metode Eliminasi Gauss");
// System.out.println("2. Metode Eliminasi Gauss-Jordan");
// System.out.println("3. Metode Cramer");
// System.out.println("4. Metode Matriks Balikan");
// System.out.print("Masukkan Tipe SPL: ");

// if (!sc.hasNextLine()) {
// System.out.println("Input tertutup. Kembali ke menu utama.");
// continue;
// }
// String splType = sc.nextLine().trim();

// if (splType.equals("1")) {
// saveData.append("=== SPL Metode Eliminasi Gauss ===\n\n");
// saveData.append("=== Input ===\n");
// Matrix augmented = Input.inputSPL(sc, saveData);
// if (augmented == null) {
// System.out.println("Input SPL gagal. Kembali ke menu utama.");
// continue;
// }
// System.out.println(SPLSolver.eliminasiGauss(augmented, saveData));
// isSave = true;
// } else if (splType.equals("2")) {
// saveData.append("=== SPL Metode Eliminasi Gauss-Jordan ===\n\n");
// saveData.append("=== Input ===\n");
// Matrix augmented = Input.inputSPL(sc, saveData);
// if (augmented == null) {
// System.out.println("Input SPL gagal. Kembali ke menu utama.");
// continue;
// }
// System.out.println(SPLSolver.eliminasiGaussJordan(augmented, saveData));
// isSave = true;

// } else if (splType.equals("3")) {
// saveData.append("=== SPL Metode Cramer ===\n\n");
// System.out.println("Metode Cramer dipilih.");
// System.out.println("Pilih metode pencarian determinan: ");
// System.out.println("1. Metode Reduksi Baris");
// System.out.println("2. Metode Ekspansi Kofaktor");
// System.out.print("Masukkan Tipe Determinan: ");
// if (!sc.hasNextLine()) {
// System.out.println("Input tertutup. Kembali ke menu utama.");
// continue;
// }
// String detType = sc.nextLine().trim();
// if (!detType.equals("1") && !detType.equals("2")) {
// System.out.println("Perintah tidak valid. Kembali ke menu utama.");
// continue;
// }
// ;
// boolean proceed;
// if (detType.equals("1")) {
// System.out.println("Metode Reduksi Baris dipilih untuk pencarian
// determinan.");
// proceed = false;
// } else {
// System.out.println("Metode Ekspansi Kofaktor dipilih untuk pencarian
// determinan.");
// proceed = true;
// }

// saveData.append("=== Input ===\n");
// Matrix augmented = Input.inputSPL(sc, saveData);
// if (augmented == null) {
// System.out.println("Input SPL gagal. Kembali ke menu utama.");
// continue;
// }
// try {
// System.out.println(SPLSolver.kaidahCramer(augmented, proceed, saveData));
// isSave = true;
// } catch (Exception e) {
// System.out.println("Error: " + e.getMessage());
// continue;
// }

// } else if (splType.equals("4")) {
// saveData.append("=== SPL Metode Matriks Balikan ===\n\n");
// System.out.println("Metode Matriks Balikan dipilih.");

// System.out.println("Pilih metode pencarian invers matriks: ");
// System.out.println("1. Metode Augment (Eliminasi Gauss-Jordan)");
// System.out.println("2. Metode Adjoint");
// System.out.print("Masukkan Tipe Invers: ");

// String inverseType = sc.nextLine().trim();
// if (!inverseType.equals("1") && !inverseType.equals("2")) {
// System.out.println("Perintah tidak valid. Kembali ke menu utama.");
// continue;
// }

// boolean useAugmentMethod;
// if (inverseType.equals("1")) {
// System.out.println("Metode Augment dipilih untuk pencarian invers.");
// useAugmentMethod = true;
// } else {
// System.out.println("Metode Adjoint dipilih untuk pencarian invers.");
// useAugmentMethod = false;
// }

// saveData.append("=== Input ===\n");
// Matrix augmented = Input.inputSPL(sc, saveData);
// if (augmented == null) {
// System.out.println("Input SPL gagal. Kembali ke menu utama.");
// continue;
// }

// try {
// // Panggil solver dengan membawa pilihan pengguna
// SPLSolver.metodeMatriksBalikan(augmented, useAugmentMethod, saveData);
// isSave = true;
// } catch (IllegalArgumentException e) {
// System.out.println("Error: " + e.getMessage());
// continue;
// }

// } else {
// System.out.println("Perintah tidak valid. Kembali ke menu utama.");
// continue;
// }

// } else if (command.equals("2") || command.equalsIgnoreCase("Determinan")) {
// System.out.println("=== Modul Determinan ===");
// System.out.println("Pilih metode penyelesaian Determinan:");
// System.out.println("1. Metode Reduksi Baris");
// System.out.println("2. Metode Ekspansi Kofaktor");
// System.out.print("Masukkan Tipe Determinan: ");

// if (!sc.hasNextLine()) {
// System.out.println("Input tertutup. Kembali ke menu utama.");
// continue;
// }

// String detType = sc.nextLine().trim();
// if (detType.equals("1")) {
// saveData.append("=== Determinan Metode Reduksi Baris ===\n\n");
// saveData.append("=== Input ===\n");
// Matrix A = Input.inputInverseDeterminan(sc, saveData);
// if (A == null) {
// System.out.println("Input Matriks gagal. Kembali ke menu utama.");
// continue;
// }
// try {
// DeterminanSolver.DeterminantResult result =
// DeterminanSolver.langkahReduksiBaris(A,
// saveData);
// result.displayLangkah();
// isSave = true;
// } catch (Exception e) {
// System.out.println("Error: " + e.getMessage());
// continue;
// }
// } else if (detType.equals("2")) {
// saveData.append("=== Determinan Metode Ekpansi Kofaktor Baris ===\n\n");
// saveData.append("=== Input ===\n");
// Matrix A = Input.inputInverseDeterminan(sc, saveData);
// if (A == null) {
// System.out.println("Input Matriks gagal. Kembali ke menu utama.");
// continue;
// }
// try {
// DeterminanSolver.DeterminantResult result =
// DeterminanSolver.langkahEkspansiKofaktor(A,
// saveData);
// result.displayLangkah();
// isSave = true;
// } catch (Exception e) {
// System.out.println("Error: " + e.getMessage());
// continue;
// }
// } else {
// System.out.println("Perintah tidak valid. Kembali ke menu utama.");
// continue;
// }
// } else if (command.equals("3") || command.equalsIgnoreCase("Invers")) {
// System.out.println("=== Modul Invers Matriks ===");
// System.out.println("Pilih metode penyelesaian Invers:");
// System.out.println("1. Metode Augment");
// System.out.println("2. Metode Adjoint");
// System.out.print("Masukkan Tipe Invers: ");

// if (!sc.hasNextLine()) {
// System.out.println("Input tertutup. Kembali ke menu utama.");
// continue;
// }

// String detType = sc.nextLine().trim();
// if (detType.equals("1")) {
// saveData.append("=== Invers Metode Augment ===\n\n");
// saveData.append("=== Input ===\n");
// Matrix A = Input.inputInverseDeterminan(sc, saveData);
// if (A == null) {
// System.out.println("Input Matriks gagal. Kembali ke menu utama.");
// continue;
// }
// try {
// Matrix result = InverseSolver.inverseMetodeAugment(A);
// if (result != null) {
// System.out.println("\nMatriks Hasil Invers:");
// System.out.println(Matrix.matrixToString(result));
// saveData.append("\n=== Matriks Hasil Invers Metode Augment ===\n");
// saveData.append(Matrix.matrixToString(result));
// isSave = true;
// }
// else{
// saveData.append("\n=== Matriks Hasil Invers Metode Augment ===\n");
// saveData.append("Matriks tidak memiliki invers (bersifat singular).\n");
// isSave = true;
// }
// } catch (Exception e) {
// System.out.println("Error: " + e.getMessage());
// saveData.append("\n" + e.getMessage());
// }
// } else if (detType.equals("2")) {
// saveData.append("=== Invers Metode Adjoint ===\n\n");
// saveData.append("=== Input ===\n");
// Matrix A = Input.inputInverseDeterminan(sc, saveData);
// if (A == null) {
// System.out.println("Input Matriks gagal. Kembali ke menu utama.");
// continue;
// }
// try {
// Matrix result = InverseSolver.inverseMetodeAdjoin(A);
// if (result != null) {
// System.out.println("\nMatriks Hasil Invers:");
// System.out.println(Matrix.matrixToString(result));
// saveData.append("\n=== Matriks Hasil Invers Metode Adjoint ===\n");
// saveData.append(Matrix.matrixToString(result));
// isSave = true;
// }
// else{
// saveData.append("\n=== Matriks Hasil Invers Metode Adjoint ===\n");
// saveData.append("Matriks tidak memiliki invers karena determinanya 0.\n");
// isSave = true;
// }
// } catch (Exception e) {
// System.out.println("Error: " + e.getMessage());
// continue;
// }
// } else {
// System.out.println("Perintah tidak valid. Kembali ke menu utama.");
// continue;
// }
// } else if (command.equals("4") || command.equalsIgnoreCase("Interpolasi")) {
// System.out.println("=== Modul Interpolasi ===");
// System.out.println("Pilih metode penyelesaian Interpolasi:");
// System.out.println("1. Metode Interpolasi Polinom");
// System.out.println("2. Metode Berzier Kubik (Coming Soon)");
// System.out.print("Masukkan Tipe Interpolasi: ");
// if (!sc.hasNextLine()) {
// System.out.println("Input tertutup. Kembali ke menu utama.");
// continue;
// }
// String interpType = sc.nextLine().trim();
// if (interpType.equals("1")) {
// saveData.append("=== Interpolasi Metode Polinom ===\n\n");
// saveData.append("=== Input ===\n");

// double[] range = new double[2];

// Matrix A = Input.inputInterpolasi(sc, range, saveData);

// saveData.append("[" + range[0] + "," + range[1] + "]\n");
// if (A == null) {
// System.out.println("Input Matriks gagal. Kembali ke menu utama.");
// continue;
// }
// InterpolasiSolver solver = new InterpolasiSolver(A);
// double[] koefisien = solver.interpolasiPolinom(saveData);

// while (true) {
// try {
// System.out.print(
// "Masukkan nilai x untuk evaluasi polinom (atau ketik 'exit' untuk
// kembali):");
// if (!sc.hasNextLine()) {
// System.out.println("Input tertutup. Kembali ke menu utama.");
// break;
// }
// String line = sc.nextLine().trim();
// if (line.equalsIgnoreCase("exit")) {
// break;
// }
// double x = Double.parseDouble(line);
// if (x < range[0] || x > range[1]) {
// System.out.println("Nilai X diluar domain batas interpolasi : [" + range[0] +
// ","
// + range[1] + "]\n");
// break;
// }
// System.out.println(InterpolasiSolver.evaluasiPolinom(koefisien, x));
// } catch (Exception e) {
// System.out.println("Input tidak valid. Silakan coba lagi.");
// }
// }
// isSave = true;
// } else if (interpType.equals("2")) {
// saveData.append("=== Interpolasi Metode Splina Berzier Kubik ===\n\n");
// saveData.append("=== Input ===\n");
// double[][] points = Input.inputTitikSplina(sc, saveData);

// if (points != null) {
// InterpolasiSolver solver = new InterpolasiSolver(null);
// solver.interpolasiSplinaBezierKubik(points, saveData);
// }

// while (true) {
// try {
// System.out.print(
// "Masukkan nilai x untuk evaluasi splina (atau ketik 'exit' untuk kembali):");
// if (!sc.hasNextLine()) {
// System.out.println("Input tertutup. Kembali ke menu utama.");
// break;
// }
// String line = sc.nextLine().trim();
// if (line.equalsIgnoreCase("exit")) {
// break;
// }
// double x = Input.parseToken(line);

// System.out.println(InterpolasiSolver.evaluasiSplinaBezier(x));
// } catch (Exception e) {
// System.out.println("Input tidak valid. Silakan coba lagi.");
// }
// }
// isSave = true;
// } else {
// System.out.println("Perintah tidak valid. Kembali ke menu utama.");
// continue;
// }
// } else if (command.equals("5") || command.equalsIgnoreCase("Regresi")) {
// System.out.println("=== Modul Regresi Polinomial Berganda ===");
// saveData.append("=== Regresi Polinomial Berganda ===\n\n");
// saveData.append("=== Input ===\n");
// Input.RegressionInput inputData = Input.inputRegresiPolinomialBerganda(sc,
// saveData);
// if (inputData == null) {
// System.out.println("Input Matriks gagal. Kembali ke menu utama.");
// continue;
// }

// Matrix A = inputData.dataMatrix;
// int derajat = inputData.derajat;

// try {
// RegresiSolver.RegressionResult hasilRegresi =
// RegresiSolver.regresiPolinomialBerganda(A,
// derajat);
// if (hasilRegresi.equation != null) {
// saveData.append("\n=== Persamaan Regresi Polinomial Berganda ===\n");
// saveData.append(hasilRegresi.equation);
// isSave = true;
// }
// RegresiSolver.evaluasiModel(hasilRegresi.beta, hasilRegresi.termExponents,
// A.getKolom() - 1,
// sc);
// } catch (Exception e) {
// System.out.println("Error: " + e.getMessage());
// saveData.append("\n" + e.getMessage());
// continue;
// }

// } else if (command.equals("6") || command.equalsIgnoreCase("exit")) {
// System.out.println("Keluar dari TBA System.");
// break;
// } else {
// System.out.println("Perintah tidak valid. Silakan coba lagi.");
// }

// if (isSave) {
// System.out.println();
// System.out.println("Apakah anda ingin menyimpan data? [Y / n] : ");
// String save = sc.nextLine();
// if (save.equalsIgnoreCase("Y")) {
// System.out.println("Masukkan nama file yang akan di simpan : ");
// String filename = sc.nextLine();
// if (!filename.endsWith(".txt")) {
// filename += ".txt";
// }
// try (FileWriter writer = new FileWriter(filename)) {
// writer.write(saveData.toString());
// System.out.println("Data berhasil disimpan ke file: " + filename);
// } catch (IOException e) {
// System.out.println("Terjadi error saat menyimpan file: " + e.getMessage());
// }
// }
// }
// } catch (Exception e) {
// System.out.println("Error: " + e.getMessage());
// break;
// }
// }
// sc.close();
// }
// }

// ====== MAIN GUI EXAMPLE ======
// Be sure to uncoment the section below and follow the steps written in README
package algeo;

import java.io.OutputStream;

import algeo.modules.matrix.DeterminanSolver;
import algeo.modules.matrix.InterpolasiSolver;
import algeo.modules.matrix.InverseSolver;
import algeo.modules.matrix.Matrix;
import algeo.modules.matrix.SPLSolver;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.beans.value.ChangeListener;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;

public class App extends Application {
    @FXML
    private Button btnSPL;
    @FXML
    private Button btnDet;
    @FXML
    private Button btnInv;
    @FXML
    private Button btnInterp;
    @FXML
    private Button btnReg;
    @FXML
    private Button btnPoisson;
    @FXML
    private Button btnKeluar;
    @FXML
    private TextField tfRow;
    @FXML
    private TextField tfCol;
    @FXML
    private ComboBox<String> cbMethod;
    @FXML
    private GridPane matrixGrid;
    @FXML
    private Button btnStart;
    @FXML
    private Button btnSave;
    @FXML
    private Button btnBack;
    @FXML
    private TextArea outputArea;

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/ui/Menu.fxml"));
        loader.setController(this);
        Scene sceneMenu = new Scene(loader.load());

        // Handler tombol
        btnSPL.setOnAction(e -> {
            try {
                Scene sceneSPL = loadSPLScene(stage, sceneMenu);
                stage.setScene(sceneSPL);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        btnDet.setOnAction(e -> {
            try {
                Scene sceneSPL = loadDetScene(stage, sceneMenu);
                stage.setScene(sceneSPL);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        btnInv.setOnAction(e -> {
            try {
                Scene sceneSPL = loadInverseScene(stage, sceneMenu);
                stage.setScene(sceneSPL);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        btnInterp.setOnAction(e -> {
            try {
                Scene sceneSPL = loadInterpolasiScene(stage, sceneMenu);
                stage.setScene(sceneSPL);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        // btnReg.setOnAction(e -> stage.setScene(createRegresiScene(stage,
        // sceneMenu)));
        // btnPoisson.setOnAction(e -> stage.setScene(createPoissonScene(stage,
        // sceneMenu)));
        btnKeluar.setOnAction(e -> stage.close());

        stage.setTitle("Matrix Calculator");
        stage.setScene(sceneMenu);
        stage.show();
    }

    private void regenerateGrid() {
        matrixGrid.getChildren().clear();
        try {
            int rows = Integer.parseInt(tfRow.getText());
            int cols = Integer.parseInt(tfCol.getText());

            if (rows > 11)
                rows = 11;
            if (cols > 11)
                cols = 11;

            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    TextField tf = new TextField();
                    tf.setPrefWidth(50);
                    matrixGrid.add(tf, j, i);
                }
            }
        } catch (NumberFormatException ignored) {
        }
    }

    private Scene loadSPLScene(Stage stage, Scene sceneMenu) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/ui/Spl.fxml"));
        loader.setController(this); // gunakan controller yang sama
        VBox root = loader.load();

        cbMethod.getItems().addAll(
                "Eliminasi Gauss",
                "Eliminasi Gauss-Jordan",
                "Cramer",
                "Matriks Balikan");
        cbMethod.setValue("Eliminasi Gauss");

        ChangeListener<String> regenerate = (obs, oldVal, newVal) -> regenerateGrid();
        tfRow.textProperty().addListener(regenerate);
        tfCol.textProperty().addListener(regenerate);

        btnBack.setOnAction(e -> stage.setScene(sceneMenu));

        btnStart.setOnAction(e -> jalankanSPL());

        return new Scene(root, 700, 700);
    }

    private void jalankanSPL() {
        try {
            int rows = Integer.parseInt(tfRow.getText());
            int cols = Integer.parseInt(tfCol.getText());

            Matrix m = new Matrix(rows, cols);

            for (Node node : matrixGrid.getChildren()) {
                if (node instanceof TextField tf) {
                    int row = GridPane.getRowIndex(node) != null ? GridPane.getRowIndex(node) : 0;
                    int col = GridPane.getColumnIndex(node) != null ? GridPane.getColumnIndex(node) : 0;
                    String text = tf.getText().trim();
                    double value = text.isEmpty() ? 0 : Double.parseDouble(text);
                    m.setElement(row, col, value);
                }
            }

            StringBuilder savedata = new StringBuilder();
            String result = "=== Jalankan SPL ===\n"
                    + "Metode: " + cbMethod.getValue() + "\n"
                    + "Matrix input:\n"
                    + Matrix.matrixToString(m);

            switch (cbMethod.getValue()) {
                case "Eliminasi Gauss" -> result += "\nHasil:\n" + SPLSolver.eliminasiGauss(m, savedata);
                case "Eliminasi Gauss-Jordan" -> result += "\nHasil:\n" + SPLSolver.eliminasiGaussJordan(m, savedata);
                case "Cramer" -> {
                    try {
                        result += "\nHasil:\n" + SPLSolver.kaidahCramer(m, true, savedata);
                    } catch (Exception ex) {
                        result += "\nError: " + ex.getMessage();
                    }
                }
                case "Matriks Balikan" -> {
                    try {
                        System.setOut(new java.io.PrintStream(new ConsoleRedirect(outputArea),
                                true));
                        System.setErr(new java.io.PrintStream(new ConsoleRedirect(outputArea),
                                true));
                        SPLSolver.metodeMatriksBalikan(m, true, savedata);
                        result += "\nHasil metode matriks balikan ditampilkan di output.";
                    } catch (IllegalArgumentException ex) {
                        result += "\nError: " + ex.getMessage();
                    }
                }
                default -> result += "\nMetode tidak dikenal.";
            }

            outputArea.setText(result);

        } catch (NumberFormatException ex) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Masukkan angka valid!");
            alert.showAndWait();
        }
    }

    private Scene loadDetScene(Stage stage, Scene sceneMenu) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/ui/Determinan.fxml"));
        loader.setController(this);
        VBox root = loader.load();

        cbMethod.getItems().addAll(
                "Reduksi Baris",
                "Ekspansi Kofaktor");
        cbMethod.setValue("Reduksi Baris");

        ChangeListener<String> regenerate = (obs, oldVal, newVal) -> regenerateGrid();
        tfRow.textProperty().addListener(regenerate);
        tfCol.textProperty().addListener(regenerate);

        btnBack.setOnAction(e -> stage.setScene(sceneMenu));

        btnStart.setOnAction(e -> jalankanDet());

        return new Scene(root, 700, 700);
    }

    private void jalankanDet() {
        try {
            System.setOut(new java.io.PrintStream(new ConsoleRedirect(outputArea),
                    true));
            System.setErr(new java.io.PrintStream(new ConsoleRedirect(outputArea),
                    true));
            int rows = Integer.parseInt(tfRow.getText());
            int cols = Integer.parseInt(tfCol.getText());

            Matrix m = new Matrix(rows, cols);

            for (Node node : matrixGrid.getChildren()) {
                if (node instanceof TextField) {
                    Integer colIndex = GridPane.getColumnIndex(node);
                    Integer rowIndex = GridPane.getRowIndex(node);
                    int col = (colIndex == null) ? 0 : colIndex;
                    int row = (rowIndex == null) ? 0 : rowIndex;

                    String text = ((TextField) node).getText().trim();
                    double value = text.isEmpty() ? 0 : Double.parseDouble(text);
                    m.setElement(row, col, value);
                }
            }
            StringBuilder savedata = new StringBuilder();
            String result = "=== Jalankan Determinan ===\n"
                    + "Metode: " + cbMethod.getValue() + "\n"
                    + "Matrix input:\n"
                    + Matrix.matrixToString(m);

            if (rows != cols) {
                Alert alert = new Alert(Alert.AlertType.ERROR,
                        "Determinan hanya bisa dihitung untuk matrix persegi!");
                alert.showAndWait();
                return;
            }

            switch (cbMethod.getValue()) {
                case "Reduksi Baris":
                    try {
                        DeterminanSolver.DeterminantResult r1 = DeterminanSolver.langkahReduksiBaris(m, savedata);
                        r1.displayLangkah();
                    } catch (Exception ex) {
                        result += "\nError: " + ex.getMessage();
                    }
                    break;

                case "Ekspansi Kofaktor":
                    try {
                        DeterminanSolver.DeterminantResult r2 = DeterminanSolver.langkahEkspansiKofaktor(m,
                                savedata);
                        r2.displayLangkah();
                    } catch (Exception ex) {
                        result += "\nError: " + ex.getMessage();
                    }
                    break;

                default:
                    result += "\nMetode tidak dikenal.";
                    break;
            }

            outputArea.setText(result);

        } catch (NumberFormatException ex) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Masukkan angka valid!");
            alert.showAndWait();
        }
    }

    private Scene loadInverseScene(Stage stage, Scene sceneMenu) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/ui/Inverse.fxml"));
        loader.setController(this); // gunakan controller yang sama
        VBox root = loader.load();

        cbMethod.getItems().addAll(
                "Metode Augmented",
                "Metode Adjoin");
        cbMethod.setValue("Metode Augmented");

        ChangeListener<String> regenerate = (obs, oldVal, newVal) -> regenerateGrid();
        tfRow.textProperty().addListener(regenerate);
        tfCol.textProperty().addListener(regenerate);

        btnBack.setOnAction(e -> stage.setScene(sceneMenu));

        btnStart.setOnAction(e -> jalankanInverse());

        return new Scene(root, 700, 700);
    }

    private void jalankanInverse() {
        try {
            System.setOut(new java.io.PrintStream(new ConsoleRedirect(outputArea),
                    true));
            System.setErr(new java.io.PrintStream(new ConsoleRedirect(outputArea),
                    true));
            int rows = Integer.parseInt(tfRow.getText());
            int cols = Integer.parseInt(tfCol.getText());

            Matrix m = new Matrix(rows, cols);

            for (Node node : matrixGrid.getChildren()) {
                if (node instanceof TextField) {
                    Integer colIndex = GridPane.getColumnIndex(node);
                    Integer rowIndex = GridPane.getRowIndex(node);
                    int col = (colIndex == null) ? 0 : colIndex;
                    int row = (rowIndex == null) ? 0 : rowIndex;

                    String text = ((TextField) node).getText().trim();
                    double value = text.isEmpty() ? 0 : Double.parseDouble(text);
                    m.setElement(row, col, value);
                }
            }
            StringBuilder savedata = new StringBuilder();
            String result = "=== Jalankan Determinan ===\n"
                    + "Metode: " + cbMethod.getValue() + "\n"
                    + "Matrix input:\n"
                    + Matrix.matrixToString(m);

            if (rows != cols) {
                Alert alert = new Alert(Alert.AlertType.ERROR,
                        "Inverse hanya bisa dihitung untuk matrix persegi!");
                alert.showAndWait();
                return;
            }

            switch (cbMethod.getValue()) {
                case "Metode Augmented":
                    try {
                        Matrix inv1 = InverseSolver.inverseMetodeAugment(m);
                        System.out
                                .println("=== Hasil Inverse Metode Augmented ===\n" +
                                        Matrix.matrixToString(inv1));
                    } catch (Exception ex) {
                        result += "\nError: " + ex.getMessage();
                    }
                    break;

                case "Metode Adjoin":
                    try {
                        Matrix inv2 = InverseSolver.inverseMetodeAdjoin(m);
                        System.out
                                .println("=== Hasil Inverse Metode Adjoin ===\n" +
                                        Matrix.matrixToString(inv2));
                    } catch (Exception ex) {
                        result += "\nError: " + ex.getMessage();
                    }
                    break;

                default:
                    result += "\nMetode tidak dikenal.";
                    break;
            }

            outputArea.setText(result);

        } catch (NumberFormatException ex) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Masukkan angka valid!");
            alert.showAndWait();
        }
    }

    private Scene loadInterpolasiScene(Stage stage, Scene sceneMenu) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/ui/Interpolasi.fxml"));
        loader.setController(this);
        VBox root = loader.load();

        // Setup default
        cbMethod.getItems().addAll("Interpolasi Polinom", "Interpolasi Bezier Kubik");
        cbMethod.setValue("Interpolasi Polinom");

        System.setOut(new java.io.PrintStream(new ConsoleRedirect(outputArea), true));
        System.setErr(new java.io.PrintStream(new ConsoleRedirect(outputArea), true));

        // Listener auto-generate field titik
        tfRow.textProperty().addListener((obs, oldVal, newVal) -> {
            matrixGrid.getChildren().clear();
            try {
                int n = Integer.parseInt(newVal);
                if (n <= 0)
                    return;

                matrixGrid.add(new Label("x"), 0, 0);
                matrixGrid.add(new Label("y"), 1, 0);

                for (int i = 0; i < n; i++) {
                    TextField xField = new TextField();
                    TextField yField = new TextField();
                    matrixGrid.add(xField, 0, i + 1);
                    matrixGrid.add(yField, 1, i + 1);
                }
            } catch (NumberFormatException e) {
                // ignore
            }
        });

        btnStart.setOnAction(e -> jalankanInterpolasi());

        btnBack.setOnAction(e -> stage.setScene(sceneMenu));

        return new Scene(root, 600, 550);
    }

    private void jalankanInterpolasi() {
        outputArea.clear();
        try {
            System.setOut(new java.io.PrintStream(new ConsoleRedirect(outputArea),
                    true));
            System.setErr(new java.io.PrintStream(new ConsoleRedirect(outputArea),
                    true));
            int n = Integer.parseInt(tfRow.getText());
            if (n <= 0) {
                outputArea.setText("Jumlah titik harus lebih dari 0!");
                return;
            }

            double[] x = new double[n];
            double[] y = new double[n];
            for (int i = 0; i < n; i++) {
                TextField xField = (TextField) getNodeFromGridPane(matrixGrid, 0, i + 1);
                TextField yField = (TextField) getNodeFromGridPane(matrixGrid, 1, i + 1);
                x[i] = Double.parseDouble(xField.getText());
                y[i] = Double.parseDouble(yField.getText());
            }

            StringBuilder saveData = new StringBuilder();
            String method = cbMethod.getValue();

            switch (method) {
                case "Interpolasi Polinom":
                    Matrix polinom = new Matrix(n, n + 1);
                    for (int i = 0; i < n; i++) {
                        for (int j = 0; j < n; j++)
                            polinom.setElement(i, j, Math.pow(x[i], j));
                        polinom.setElement(i, n, y[i]);
                    }
                    InterpolasiSolver solver1 = new InterpolasiSolver(polinom);
                    solver1.interpolasiPolinom(saveData);
                    break;

                case "Interpolasi Bezier Kubik":
                    double[][] points = new double[n][2];
                    for (int i = 0; i < n; i++) {
                        points[i][0] = x[i];
                        points[i][1] = y[i];
                    }
                    InterpolasiSolver solver2 = new InterpolasiSolver(null);
                    solver2.interpolasiSplinaBezierKubik(points, saveData);
                    break;

                default:
                    saveData.append("Metode belum dipilih!");
            }

            outputArea.setText("");

        } catch (Exception ex) {
            outputArea.setText("Terjadi kesalahan: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private Scene createInterpolasiScene(Stage stage, Scene sceneMenu) {
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));

        Label titleLabel = new Label("Interpolasi");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Label methodLabel = new Label("Pilih metode interpolasi:");
        ComboBox<String> methodBox = new ComboBox<>();
        methodBox.getItems().addAll("Interpolasi Polinom", "Interpolasi Bezier Kubik");
        methodBox.setValue("Interpolasi Polinom");

        Label nLabel = new Label("Masukkan jumlah titik (n):");
        TextField nField = new TextField();
        nField.setPromptText("contoh: 4");

        GridPane pointsGrid = new GridPane();
        pointsGrid.setHgap(5);
        pointsGrid.setVgap(5);
        pointsGrid.setPadding(new Insets(10, 0, 10, 0));

        TextArea outputArea = new TextArea();
        outputArea.setEditable(false);
        outputArea.setPrefHeight(250);

        Button startButton = new Button("Start");
        Button backButton = new Button("Back");
        HBox buttonBox = new HBox(10, startButton, backButton);

        layout.getChildren().addAll(
                titleLabel, methodLabel, methodBox,
                nLabel, nField, pointsGrid,
                buttonBox, outputArea);

        System.setOut(new java.io.PrintStream(new ConsoleRedirect(outputArea),
                true));
        System.setErr(new java.io.PrintStream(new ConsoleRedirect(outputArea),
                true));
        // === Listener auto-generate field titik ===
        nField.textProperty().addListener((obs, oldVal, newVal) -> {
            pointsGrid.getChildren().clear();
            try {
                int n = Integer.parseInt(newVal);
                if (n <= 0)
                    return;

                pointsGrid.add(new Label("x"), 0, 0);
                pointsGrid.add(new Label("y"), 1, 0);

                for (int i = 0; i < n; i++) {
                    TextField xField = new TextField();
                    TextField yField = new TextField();
                    pointsGrid.add(xField, 0, i + 1);
                    pointsGrid.add(yField, 1, i + 1);
                }
            } catch (NumberFormatException e) {
                // abaikan input invalid
            }
        });

        // === Tombol START ===
        startButton.setOnAction(e -> {
            outputArea.clear();
            try {
                int n = Integer.parseInt(nField.getText());
                if (n <= 0) {
                    outputArea.setText("Jumlah titik harus lebih dari 0!");
                    return;
                }

                double[] x = new double[n];
                double[] y = new double[n];
                for (int i = 0; i < n; i++) {
                    TextField xField = (TextField) getNodeFromGridPane(pointsGrid, 0, i + 1);
                    TextField yField = (TextField) getNodeFromGridPane(pointsGrid, 1, i + 1);
                    x[i] = Double.parseDouble(xField.getText());
                    y[i] = Double.parseDouble(yField.getText());
                }

                StringBuilder saveData = new StringBuilder();
                String method = methodBox.getValue();

                // === Switch case kayak di CLI ===
                switch (method) {
                    case "Interpolasi Polinom":
                        Matrix polinom = new Matrix(n, n + 1);
                        for (int i = 0; i < n; i++) {
                            for (int j = 0; j < n; j++) {
                                polinom.setElement(i, j, Math.pow(x[i], j));
                            }
                            polinom.setElement(i, n, y[i]);
                        }

                        InterpolasiSolver solver1 = new InterpolasiSolver(polinom);
                        solver1.interpolasiPolinom(saveData);
                        break;

                    case "Interpolasi Bezier Kubik":
                        // Gunakan implementasi Bezier kamu yang sudah ada
                        double[][] points = new double[n][2];
                        for (int i = 0; i < n; i++) {
                            points[i][0] = x[i];
                            points[i][1] = y[i];
                        }
                        InterpolasiSolver solver2 = new InterpolasiSolver(null);
                        solver2.interpolasiSplinaBezierKubik(points, saveData);
                        System.out.println(solver2);
                        break;

                    default:
                        saveData.append("Metode belum dipilih!");
                }

                outputArea.setText(saveData.toString());

            } catch (Exception ex) {
                outputArea.setText("Terjadi kesalahan: " + ex.getMessage());
                ex.printStackTrace();
            }
        });

        backButton.setOnAction(e -> stage.setScene(sceneMenu));

        return new Scene(layout, 600, 550);
    }

    // Helper ambil node dari GridPane
    private Node getNodeFromGridPane(GridPane grid, int col, int row) {
        for (Node node : grid.getChildren()) {
            if (GridPane.getColumnIndex(node) == col && GridPane.getRowIndex(node) == row) {
                return node;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        launch(args);
    }

    public class ConsoleRedirect extends OutputStream {
        private TextArea output;

        public ConsoleRedirect(TextArea ta) {
            this.output = ta;
        }

        @Override
        public void write(int b) {
            // Panggil di JavaFX Thread biar aman
            Platform.runLater(() -> output.appendText(String.valueOf((char) b)));
        }
    }
}
