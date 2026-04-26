package note2;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.TreeMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.concurrent.Service;
import javafx.concurrent.Task;
import javafx.concurrent.WorkerStateEvent;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import static javafx.geometry.Pos.CENTER;
import static javafx.geometry.Pos.TOP_CENTER;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

public class controller implements Initializable {

    @FXML private DatePicker picker;
    @FXML private TextArea notes;
    @FXML private CheckBox c1;
    @FXML public VBox jaga;
    private Service<Void> backgroundThread;
    private Map<LocalDate, ArrayList<String>> data = new TreeMap<>();
    private ArrayList<String> dummy = new ArrayList<>(), allNotesOfToday;

    int position = 0;
    private volatile boolean newPost = false;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        dummy = new ArrayList<>();
        load();
//        picker.valueProperty().addListener((o, oldDate, date) -> {
//            //notes.setText(data.getOrDefault(date, ""));
//
//            date = picker.getValue();
//            System.out.println(date);
//            allNotesOfToday = data.getOrDefault(date, dummy);
//
//            System.out.println(allNotesOfToday.size());
//
//            if (allNotesOfToday == dummy || allNotesOfToday.size() == 0) {
//                System.out.println("dummy found");
//                notes.setText("");
//
//                data.put(date, new ArrayList<String>());
//                allNotesOfToday = data.get(date);
//                newPost = true;
//
//            } else {
//                //toder khela
//                //System.out.println("size : " + allNotesOfToday.size());
//                Stage notestage = new Stage();
//                Text t = new Text("Notes at This Date");
//                VBox notebox = new VBox();
//                notebox.getChildren().addAll(t);
//                notebox.setSpacing(20);
//                HBox buttons = new HBox();
//                Button addnote = new Button("Add Note");
//                Button opennote = new Button("Open Note");
//                buttons.getChildren().addAll(addnote, opennote);
//                buttons.setSpacing(15);
//                buttons.setAlignment(CENTER);
//                notebox.getChildren().add(buttons);
//                ComboBox<String> combo = new ComboBox();
//                combo.setItems(FXCollections.observableArrayList(allNotesOfToday));
////                for (int i = 0; i < allNotesOfToday.size(); i++) {
////                    combo.getItems().add(allNotesOfToday.get(i));
////                }
//                combo.setVisibleRowCount(4);
//                combo.setMaxWidth(170);
//                notebox.getChildren().addAll(combo);
//                notebox.setAlignment(CENTER);
//                Scene scene = new Scene(notebox, 400, 350);
//                notestage.setScene(scene);
//                opennote.setOnAction(e -> {
//                    position = combo.getSelectionModel().getSelectedIndex();
//                    newPost = false;
//                    notes.setText(allNotesOfToday.get(position));
//                    notestage.close();
//                });
//                addnote.setOnAction(e -> {
//                    newPost = true;
//                    notestage.close();
//                });
//                notestage.showAndWait();
//
//            }
//        });
        picker.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                LocalDate date = picker.getValue();
                System.out.println(date);
                allNotesOfToday = data.getOrDefault(date, dummy);

                System.out.println(allNotesOfToday.size());

                if (allNotesOfToday == dummy || allNotesOfToday.size() == 0) {
                    System.out.println("dummy found");
                    notes.setText("");

                    data.put(date, new ArrayList<String>());
                    allNotesOfToday = data.get(date);
                    newPost = true;

                } else {
                    //toder khela
                    //System.out.println("size : " + allNotesOfToday.size());
                    Stage notestage = new Stage();
                    Text t = new Text("Notes at This Date");
                    t.setFill( Color.web("#C0FF3E"));
                    VBox notebox = new VBox();
                    notebox.getChildren().addAll(t);
                    notebox.setSpacing(20);
                    HBox buttons = new HBox();
                    Button addnote = new Button("Add Note");
                    Button opennote = new Button("Open Note");
                    buttons.getChildren().addAll(addnote, opennote);
                    buttons.setSpacing(15);
                    buttons.setAlignment(CENTER);
                    notebox.getChildren().add(buttons);
                    ComboBox<String> combo = new ComboBox();
                    combo.setItems(FXCollections.observableArrayList(allNotesOfToday));
//                for (int i = 0; i < allNotesOfToday.size(); i++) {
//                    combo.getItems().add(allNotesOfToday.get(i));
//                }
                    combo.setVisibleRowCount(4);
                    combo.setMaxWidth(170);
                    notebox.getChildren().addAll(combo);
                    notebox.setAlignment(CENTER);
                    notebox.setStyle("-fx-background-color: #336699;");
                    Scene scene = new Scene(notebox, 300,250);
                    notestage.setScene(scene);
                    opennote.setOnAction(e -> {
                        position = combo.getSelectionModel().getSelectedIndex();
                        newPost = false;
                        notes.setText(allNotesOfToday.get(position));
                        notestage.close();
                    });
                    addnote.setOnAction(e -> {
                        newPost = true;
                        notes.setText("");
                        notestage.close();
                    });
                    notestage.showAndWait();
                }
            }
        });
        //picker.setValue(LocalDate.now());
    }

    public void updateNotes() {
        if (newPost == true) {
            data.get(picker.getValue()).add(notes.getText());
            newPost = false;
            position = data.get(picker.getValue()).size() - 1;
        } else {
            data.get(picker.getValue()).set(position, notes.getText());
        }
    }

    public void exit() {
        save();
        Platform.exit();
    }

    private void save() {
        try (ObjectOutputStream stream = new ObjectOutputStream(Files.newOutputStream(Paths.get("notes.data")))) {
            stream.writeObject(data);
            System.out.println("save");
        } catch (Exception e) {
            System.out.println("Failed to save: " + e);
        }
    }

    private void load() {
        Path file = Paths.get("notes.data");

        if (Files.exists(file)) {
            try (ObjectInputStream stream = new ObjectInputStream(Files.newInputStream(file))) {
                data = (Map<LocalDate, ArrayList<String>>) stream.readObject();
                System.out.println("Loaded");
            } catch (Exception e) {
                System.out.println("Failed to load: " + e);
            }
        }
    }

    public void alarm() throws InterruptedException {
        try {
            Process p = Runtime.getRuntime().exec("explorer.exe shell:Appsfolder\\Microsoft.WindowsAlarms_8wekyb3d8bbwe!App");
        } catch (IOException ex) {
        }
    }

    public void delete_task() throws RuntimeException {
        for (Node node : jaga.getChildren()) {
            CheckBox c = (CheckBox) node;
            if (c.isSelected()) {
                jaga.getChildren().remove(node);
                break;
            }
        }
    }

    public void add_task(String x) {
        CheckBox c = new CheckBox();
        c.setText(x);
        jaga.setSpacing(10);
        jaga.getChildren().add(c);
        //taskstage.close();
    }

    public void tasking() throws IOException {
        Stage taskstage = new Stage();
        Text t = new Text("Name Of Task");
        t.setFill(Color.web( "#C0FF3E"));
        VBox vbox = new VBox();
        Button b = new Button("ok");
        TextField name = new TextField();
        name.setMaxWidth(100);
        vbox.getChildren().addAll(t,name, b);
        vbox.setAlignment(Pos.CENTER);
        vbox.setSpacing(15);
        vbox.setStyle("-fx-background-color: #336699;");
        Scene scene = new Scene(vbox, 200, 150);
        taskstage.setScene(scene);
        taskstage.show();
        b.setOnAction(e -> {
            add_task(name.getText());
            taskstage.close();
        });
        taskstage.addEventHandler(KeyEvent.KEY_PRESSED, ev -> {
            if (ev.getCode() == KeyCode.ENTER) {
                add_task(name.getText());
                taskstage.close();
            }
        });
    }

    public void choose() throws IOException {
//        long time,hour,minute;
        Stage powerstage = new Stage();
        Text t = new Text("Set Time for Action");
        t.setFill(Color.web( "#C0FF3E"));
        VBox vbox = new VBox();
        HBox hbox1 = new HBox();
        Label lh = new Label("Hour:");
        Label lm = new Label("minute:");
        Label ls = new Label("      ");
        lh.setTextFill(Color.web("#C0FF3E"));
        lm.setTextFill(Color.web("#C0FF3E"));
        
        TextField th = new TextField();
        TextField tm = new TextField();
        th.setMaxWidth(50);
        tm.setMaxWidth(50);
        hbox1.getChildren().addAll(lh, th, ls, lm, tm);
        hbox1.setSpacing(8);
        hbox1.setAlignment(Pos.CENTER);
        HBox hbox2 = new HBox();
        Button sleepbutton = new Button("sleep");
        Button shutbutton = new Button("shut down");
        hbox2.getChildren().addAll(sleepbutton, new Text("   "), shutbutton);
        hbox2.setSpacing(20);
        hbox2.setAlignment(Pos.CENTER);
        vbox.getChildren().addAll(t,hbox1, hbox2);
        vbox.setAlignment(Pos.CENTER);
        vbox.setSpacing(30);
        vbox.setStyle("-fx-background-color: #336699;");
        powerstage.setScene(new Scene(vbox, 300, 250));
        powerstage.show();
        sleepbutton.setOnAction(e -> {
            double hour, minute, time;
            if (th.getText() == null || th.getText().trim().isEmpty()) {
                hour = 0;
            } else {
                hour = Double.parseDouble(th.getText());
            }
            if (tm.getText() == null || tm.getText().trim().isEmpty()) {
                minute = 0;
            } else {
                minute = Double.parseDouble(tm.getText());
            }
            time = ((hour * 3600) + (minute * 60)) * 1000;
            sleep(time);
            powerstage.close();
        });
        shutbutton.setOnAction(e -> {
            double hour, minute, time;
            if (th.getText() == null || th.getText().trim().isEmpty()) {
                hour = 0;
            } else {
                hour = Double.parseDouble(th.getText());
            }
            if (tm.getText() == null || tm.getText().trim().isEmpty()) {
                minute = 0;
            } else {
                minute = Double.parseDouble(tm.getText());
            }
            time = ((hour * 3600) + (minute * 60)) * 1000;
            shut(time);
            powerstage.close();
        });
    }

    @FXML
    public void sleep(double x) {
        backgroundThread = new Service<Void>() {
            @Override
            protected Task<Void> createTask() {
                return new Task<Void>() {
                    @Override
                    protected Void call() throws Exception {
                        System.out.println("processing for sleep");
                        Thread.sleep((long) x);
                        return null;
                    }
                };
            }
        };
        backgroundThread.setOnSucceeded((WorkerStateEvent event) -> {
            System.out.println("sleep done");
//            try {
//                Process p = Runtime.getRuntime().exec("rundll32.exe powrprof.dll,SetSuspendState 0,1,0");
//            } catch (IOException ex) {
//            }
        });
        backgroundThread.restart();
    }

    @FXML
    public void shut(double x) {
        backgroundThread = new Service<Void>() {
            @Override
            protected Task<Void> createTask() {
                return new Task<Void>() {
                    @Override
                    protected Void call() throws Exception {
                        Thread.sleep((long) x);
                        return null;
                    }
                };
            }
        };
        backgroundThread.setOnSucceeded(new EventHandler<WorkerStateEvent>() {
            @Override
            public void handle(WorkerStateEvent event) {
                System.out.println("kikikikiki");
//                try {
//                    Process p = Runtime.getRuntime().exec("shutdown -s -t 0");
//                } catch (Exception ex) {
//                    ex.printStackTrace();
//                }
            }

        });
        backgroundThread.restart();
    }

}
