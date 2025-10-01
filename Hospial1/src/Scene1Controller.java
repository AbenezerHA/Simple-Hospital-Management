import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;


public class Scene1Controller implements Initializable {

    @FXML
    private BorderPane bp;
    @FXML
    private AnchorPane ap;
    @FXML
    private Button exit;
   
  
 private Stage stage;
    private Scene scene;
    private Parent root;
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        
    }
           @FXML
    private Button login;

    @FXML
    private PasswordField password;

    @FXML
    private TextField username;
    @FXML
       void login(ActionEvent event) throws IOException {
      if(event.getSource()==login){
       String username1= username.getText();
       String password1= password.getText();
       if(username1.equalsIgnoreCase("Drx") && password1.equalsIgnoreCase("admin"))
       {
         Parent root= FXMLLoader.load(getClass().getResource("Scene1.fxml")); 
          stage = (Stage)((Node)event.getSource()).getScene().getWindow();
         scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
       }
       else{
           Alert alert= new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Warning");
        alert.setHeaderText("Incorrect username and password");
        alert.setContentText("Enter the Correct Username and Password!");
        alert.showAndWait();
       }

    }

    }

    @FXML
     private Button save1;
    @FXML
     void save1(ActionEvent event)  {
        Alert alert= new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText("Operation Successful");
        alert.setContentText("You have successfully saved Patient Information!");
        alert.showAndWait();}
    private Button save2;
     @FXML
     void save2(ActionEvent event)  {
        Alert alert= new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText("Operation Successful");
        alert.setContentText("You have successfully saved Patient Diagnosis!");
        alert.showAndWait();}
    private Button save3;
     @FXML
     void save3(ActionEvent event)  {
        Alert alert= new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText("Operation Successful");
        alert.setContentText("You have successfully saved Ward Information!");
        alert.showAndWait();
 }
    private Button save4;
     @FXML
     void save4(ActionEvent event)  {
        Alert alert= new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText("Operation Successful");
        alert.setContentText("You have successfully Created ansd saved Staff Information!");
        alert.showAndWait();
    }
 
         @FXML

    private void home(MouseEvent event) {
        bp.setCenter(ap);
    }
    @FXML

    private void page1(MouseEvent event) {
        loadpage("page1");
    }
  @FXML
  
    private void page2(MouseEvent event) {
        loadpage("page2");
    }
  @FXML
  
    private void page3(MouseEvent event) {
        loadpage("page3");
    }
  @FXML
  
    private void page4(MouseEvent event) {
        loadpage("page4");
    }
    @FXML
    void exit(MouseEvent event) throws IOException {
    Parent root= FXMLLoader.load(getClass().getResource("login.fxml")); 
          Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
    Scene Scene = new Scene(root);
        stage.setScene(Scene);
        stage.show();
    
    }
        
     
 
    private void loadpage(String page){
      Parent root=null;
        try {
            root=FXMLLoader.load(getClass().getResource(page + ".fxml"));
        } catch (IOException ex) {
            Logger.getLogger(Scene1Controller.class.getName()).log(Level.SEVERE, null, ex);
        }
        bp.setCenter(root);
    }
}

