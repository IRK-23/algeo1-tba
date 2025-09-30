package algeo;

// import algeo.modules.ModuleContoh;
import algeo.modules.matrix.*;

public class App {
    public static void main(String[] args) {
        System.out.println("=== Menghitung Invers Matriks ===");
        
        // Buat matriks input (pastikan punya invers)
        double[][] data = { {1, 2, 4}, {2, 5, 7}, {4, 3, 2} };
        Matrix matriksA = new Matrix(data);

        System.out.println("Matriks Input:");
        System.out.println(Matrix.matrixToString(matriksA));

        // Panggil method dari InverseSolver
        Matrix hasilInvers = InverseSolver.inverseMetodeAdjoin(matriksA);

        // PENTING: Cek apakah hasilnya null (artinya gagal)
        if (hasilInvers != null) {
            System.out.println("\nMatriks Hasil Invers:");
            System.out.println(Matrix.matrixToString(hasilInvers));
        }
    }
}
// ====== MAIN GUI EXAMPLE ======
// Be sure to uncoment the section below and follow the steps written in README

// import javafx.application.Application;
// import javafx.scene.Scene;
// import javafx.scene.control.Label;
// import javafx.stage.Stage;
// public class App extends Application {

//     @Override
//     public void start(Stage stage) {
//         ModuleContoh m = new ModuleContoh();

//         Label label = new Label("Hello JavaFX from Algeo 1!");
//         Scene scene = new Scene(label, 300, 200);

//         stage.setTitle("Matrix Calculator");
//         stage.setScene(scene);
//         stage.show();
//     }

//     public static void main(String[] args) {
//         launch(args);
//     }
// }