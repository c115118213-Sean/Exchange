package mis.javafx;

import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

//extends就是「繼承」JavaFX的Application類別(可以使用期提供的功能)
public class APP extends Application {

    private Exchange exchange = new Exchange();
    private TextField amountField;
    private TextField rateField;
    private Text resultText;

    @Override //覆寫 告訴Java這個方法覆寫父類別原本有的方法
    public void start(Stage stage) {
        // --- 1. 設定 GridPane 容器 ---
        GridPane grid = new GridPane();
        // 設定網格的對齊方式為中心
        grid.setAlignment(Pos.CENTER);
        // 設定網格線之間的間距 (欄與欄 水平10px, 列與列 垂直10px)
        grid.setHgap(10);
        grid.setVgap(10);
        // 設定內邊距  順序(上25, 右25, 下25, 左25)
        grid.setPadding(new Insets(25, 25, 25, 25));
        // 設定一個 ID，以便在 CSS 中指定樣式
        grid.setId("mainGrid");

        // 標題
        Text title = new Text("匯率計算器");
        title.setId("titleText");

        //把元件放進容器
        // (元件, 欄0, 列0, 佔用2欄, 佔用1列)
        grid.add(title, 0, 0, 2, 1);

        // 金額標籤 (Label) 和 輸入框 (TextField)
        Label amountLabel = new Label("金額:");
        amountLabel.getStyleClass().add("label-default");
        grid.add(amountLabel, 0, 1);

        amountField = new TextField(); //建立一個輸入框文字
        amountField.setText("");
        amountField.getStyleClass().add("text-field-default");
        grid.add(amountField, 1, 1);

        // 匯率標籤 (Label) 和 輸入框 (TextField)
        Label rateLabel = new Label("匯率:");
        rateLabel.getStyleClass().add("label-default");
        grid.add(rateLabel, 0, 2);

        rateField = new TextField();
        rateField.setText("");
        rateField.getStyleClass().add("text-field-default");
        grid.add(rateField, 1, 2);

        // 計算按鈕 (Button)
        Button calcButton = new Button("換算");
        calcButton.setId("calcButton");
        // 設定按鈕點擊事件
        //e代表事件參數, ->是Lambda表達是的語法
        calcButton.setOnAction(e -> calculateExchange());
        // (欄1, 列3)
        grid.add(calcButton, 1, 3);

        // 結果文字 (Text)
        resultText = new Text("您的新台幣\n");
        resultText.setId("resultText");
        // (欄0, 列4, 佔用2欄, 佔用1列)
        grid.add(resultText, 0, 4, 2, 1);

        // 載入圖片
        // 圖片檔路徑：從 resources 底下的 images 資料夾找 bmi.jpg
        Image image = new Image(getClass().getResource("/images/images1.png").toExternalForm());
        ImageView imageView = new ImageView(image);
        // 設定圖片的寬度 (以像素為單位)
        imageView.setFitWidth(300);
        // 設定圖片的高度 (以像素為單位)
        imageView.setFitHeight(150);
        // (欄0, 列5, 佔用2欄, 佔用1列)
        grid.add(imageView, 0, 5, 2, 1);

        //建立場景 並把 grid 放進去(容器名稱, 場景寬度, 場景高度)
        Scene scene = new Scene(grid, 350, 440);
        // 載入 CSS 檔案
        scene.getStylesheets().add(getClass().getResource("/css/style.css").toExternalForm());

        stage.setTitle("JavaFX 匯率 計算器");
        stage.setScene(scene);
        stage.show();

    }

    public static void main(String[] args) {
        launch(args);
    }

    private void calculateExchange() {
        // 先移除上一次的結果樣式
        resultText.getStyleClass().removeAll("result-normal", "result-error");
        try {
            // 1. 讀取輸入 (Exchange 類別的金額、匯率是小數)
            //Integer.parseInt就是把字串換成小數的意思
            //原因是輸入框讀出來是字串 但運算要用小數
            double amount = Double.parseDouble(amountField.getText()); // 金額
            double rate = Double.parseDouble(rateField.getText()); // 匯率

            // 檢查輸入是否合法 (金額和匯率必須大於 0)
            if (amount <= 0 || rate <= 0) {
                resultText.setText("請輸入大於 0 的數字！");
                resultText.getStyleClass().add("result-error");
                return;
            }

            // 2. 把金額、匯率交給 BMI 物件
            //呼叫BMI物件的setAmount()...方法
            exchange.setAmount(amount);
            exchange.setRate(rate);

            // 3. 向 Exchange 物件拿結果：toTWD() 算新台幣
            String result = String.format("您的新台幣: %.1f元", exchange.toTWD());
            resultText.setText(result);
            resultText.getStyleClass().add("result-normal");

        } catch (NumberFormatException e) {
            // 輸入的不是整數 (例如空白、文字或 170.5)
            resultText.setText("請輸入整數！");
            resultText.getStyleClass().add("result-error");
        }
    }

}
