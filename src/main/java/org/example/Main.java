package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

public class Main extends Application {
    private Text outputText;
    private Object text;

    @Override
    public void start(Stage primaryStage) throws Exception{

        // головний контейнер
        VBox root = new VBox();
        root.setStyle("-fx-background-color: #EDF0F2");

        // меню
        root.getChildren().add(configureMenu());

        // екран
        HBox displayBox = configureResultView();
        root.getChildren().add(displayBox);
        VBox.setMargin(displayBox, new Insets(20, 10, 5, 10));

        // панель перемикачів
        HBox radioPanel = configureRadioPanel();
        root.getChildren().add(radioPanel);
        VBox.setMargin(radioPanel, new Insets(5, 10, 5, 10));

        // кнопки
        GridPane buttonsGrid = configureButtons();
        // щоб сітка розтягувалась
        VBox.setVgrow(buttonsGrid, Priority.ALWAYS);
        root.getChildren().add(buttonsGrid);

        // сСцена
        Scene scene = new Scene(root, 520, 400);
        primaryStage.setTitle("Калькулятор (Інженерний)");
        primaryStage.setResizable(true); // можливість змінювати розмір
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // клас для кнопки
    private static class MyButton extends Button {
        MyButton(String text) {
            super(text);
            this.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
            this.setStyle("-fx-font-size: 14px;");
        }
    }

    // настройки меню
    private MenuBar configureMenu() {
        MenuBar bar = new MenuBar();

        Menu view = new Menu("_Вид");
        // перемикачі
        ToggleGroup viewGroup = new ToggleGroup();
        RadioMenuItem standard = new RadioMenuItem("Звичайний");
        standard.setToggleGroup(viewGroup);
        RadioMenuItem engineering = new RadioMenuItem("Інженерний");
        engineering.setToggleGroup(viewGroup);
        engineering.setSelected(true);
        view.getItems().addAll(standard, engineering);

        Menu edit = new Menu("_Правка");
        edit.getItems().addAll(new MenuItem("Копіювати"), new MenuItem("Вставити"));

        Menu help = new Menu("_Довідка");
        help.getItems().add(new MenuItem("Про програму"));

        bar.getMenus().addAll(view, edit, help);
        return bar;
    }

    // настройки екрану
    private HBox configureResultView() {
        HBox box = new HBox();

        box.setStyle("-fx-border-style: solid inside;" +
                "-fx-border-width: 1;" +
                "-fx-border-radius: 3;" +
                "-fx-border-color: gray;" +
                "-fx-padding: 10 5 5 10;" +
                "-fx-background-color: linear-gradient(to bottom, #d3eefb 0%, #f4f8f9 59%);");

        // --- ВАЖЛИВО: Спочатку створюємо об'єкт! ---
        outputText = new Text("0");

        // --- А вже ПОТІМ його налаштовуємо ---
        outputText.setTextAlignment(TextAlignment.RIGHT);
        outputText.setFont(new Font(30));

        box.getChildren().add(outputText);
        box.setAlignment(Pos.BOTTOM_RIGHT);

        return box;
    }

    private HBox configureRadioPanel() {
        HBox box = new HBox(15);
        box.setAlignment(Pos.CENTER_LEFT);
        box.setPadding(new Insets(5, 5, 5, 5));

        ToggleGroup group = new ToggleGroup();
        RadioButton deg = new RadioButton("Градуси");
        deg.setToggleGroup(group);
        deg.setSelected(true);
        RadioButton rad = new RadioButton("Радіани");
        rad.setToggleGroup(group);
        RadioButton grad = new RadioButton("Гради");
        grad.setToggleGroup(group);

        box.getChildren().addAll(deg, rad, grad);
        box.setStyle("-fx-border-color: #D3D3D3; -fx-border-width: 1; -fx-border-radius: 3; -fx-border-style: solid inside;");
        return box;
    }

    // настройки кнопок
    private GridPane configureButtons() {
        GridPane pane = new GridPane();
        pane.setHgap(5);
        pane.setVgap(5);
        pane.setPadding(new Insets(10)); // відступи

        // настройки колонок
        {
            ColumnConstraints cc = new ColumnConstraints();
            cc.setFillWidth(true);
            cc.setHgrow(Priority.ALWAYS);
            pane.getColumnConstraints().add(cc);
        }
        {
            ColumnConstraints cc = new ColumnConstraints();
            cc.setFillWidth(true);
            cc.setHgrow(Priority.ALWAYS);
            pane.getColumnConstraints().add(cc);
        }
        {
            ColumnConstraints cc = new ColumnConstraints();
            cc.setFillWidth(true);
            cc.setHgrow(Priority.ALWAYS);
            pane.getColumnConstraints().add(cc);
        }
        {
            ColumnConstraints cc = new ColumnConstraints();
            cc.setFillWidth(true);
            cc.setHgrow(Priority.ALWAYS);
            pane.getColumnConstraints().add(cc);
        }
        {
            ColumnConstraints cc = new ColumnConstraints();
            cc.setFillWidth(true);
            cc.setHgrow(Priority.ALWAYS);
            pane.getColumnConstraints().add(cc);
        }
        {
            ColumnConstraints cc = new ColumnConstraints();
            cc.setFillWidth(true);
            cc.setHgrow(Priority.ALWAYS);
            pane.getColumnConstraints().add(cc);
        }
        {
            ColumnConstraints cc = new ColumnConstraints();
            cc.setFillWidth(true);
            cc.setHgrow(Priority.ALWAYS);
            pane.getColumnConstraints().add(cc);
        }
        {
            ColumnConstraints cc = new ColumnConstraints();
            cc.setFillWidth(true);
            cc.setHgrow(Priority.ALWAYS);
            pane.getColumnConstraints().add(cc);
        }
        {
            ColumnConstraints cc = new ColumnConstraints();
            cc.setFillWidth(true);
            cc.setHgrow(Priority.ALWAYS);
            pane.getColumnConstraints().add(cc);
        }
        {
            ColumnConstraints cc = new ColumnConstraints();
            cc.setFillWidth(true);
            cc.setHgrow(Priority.ALWAYS);
            pane.getColumnConstraints().add(cc);
        }

        // настройки рядків
        for (int i = 0; i < 5; i++) {
            RowConstraints rc = new RowConstraints();
            rc.setFillHeight(true);
            rc.setVgrow(Priority.ALWAYS);
            pane.getRowConstraints().add(rc);
        }

        // --- ліва част. ---
        // 0 ряд
        pane.add(new MyButton("Inv"), 0, 0);
        pane.add(new MyButton("ln"), 1, 0);
        pane.add(new MyButton("("), 2, 0);
        pane.add(new MyButton(")"), 3, 0);
        // 1 ряд
        pane.add(new MyButton("Int"), 0, 1);
        pane.add(new MyButton("sinh"), 1, 1);
        pane.add(new MyButton("sin"), 2, 1);
        pane.add(new MyButton("x²"), 3, 1);
        pane.add(new MyButton("n!"), 4, 1);
        // 2 ряд
        pane.add(new MyButton("dms"), 0, 2);
        pane.add(new MyButton("cosh"), 1, 2);
        pane.add(new MyButton("cos"), 2, 2);
        pane.add(new MyButton("xʸ"), 3, 2);
        pane.add(new MyButton("ʸ√x"), 4, 2);
        // 3 ряд
        pane.add(new MyButton("π"), 0, 3);
        pane.add(new MyButton("tanh"), 1, 3);
        pane.add(new MyButton("tan"), 2, 3);
        pane.add(new MyButton("x³"), 3, 3);
        pane.add(new MyButton("³√x"), 4, 3);
        // 4 ряд
        pane.add(new MyButton("F-E"), 0, 4);
        pane.add(new MyButton("Exp"), 1, 4);
        pane.add(new MyButton("Mod"), 2, 4);
        pane.add(new MyButton("log"), 3, 4);
        pane.add(new MyButton("10ˣ"), 4, 4);

        // --- права част. (цифри) ---
        // 0 ряд для редагування
        pane.add(new MyButton("←"), 5, 0);
        pane.add(new MyButton("CE"), 6, 0);
        pane.add(new MyButton("C"), 7, 0);
        pane.add(new MyButton("±"), 8, 0);
        pane.add(new MyButton("√"), 9, 0);

        // 1 ряд (7-9)
        pane.add(new MyButton("7"), 5, 1);
        pane.add(new MyButton("8"), 6, 1);
        pane.add(new MyButton("9"), 7, 1);
        pane.add(new MyButton("/"), 8, 1);
        pane.add(new MyButton("%"), 9, 1);

        // 2 ряд (4-6)
        pane.add(new MyButton("4"), 5, 2);
        pane.add(new MyButton("5"), 6, 2);
        pane.add(new MyButton("6"), 7, 2);
        pane.add(new MyButton("*"), 8, 2);
        pane.add(new MyButton("1/x"), 9, 2);

        // 3 ряд (1-3)
        pane.add(new MyButton("1"), 5, 3);
        pane.add(new MyButton("2"), 6, 3);
        pane.add(new MyButton("3"), 7, 3);
        pane.add(new MyButton("-"), 8, 3);

        // велика кнопка "="
        pane.add(new MyButton("="), 9, 3, 1, 2); // col=9, row=3, colspan=1, rowspan=2

        // 4 ряд (0, кома, +)
        pane.add(new MyButton("0"), 5, 4, 2, 1); // col=5, row=4, colspan=2 широкая кнопка 0
        pane.add(new MyButton(","), 7, 4);
        pane.add(new MyButton("+"), 8, 4);

        return pane;
    }

    public static void main(String[] args) {
        launch(args);
    }
}