import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.LocalDate;

public class App extends Application {

    @Override //This method will run when application starts
    public void start(Stage primaryStage) {
        //creating inventory object to store all equipment
        Inventory inventory = new Inventory();

        //example users for testing
        Admin admin = new Admin("hn8101", "Kalai", "hn8101@wayne.edu");
        StudentAssistant worker = new StudentAssistant("hw1010", "Oscar", "hw1010@wayne.edu");
        Student student = new Student("hk8080", "Huzaifa", "hk8080@wayne.edu");

        //window title
        primaryStage.setTitle("Equipment Rental System");
        primaryStage.setScene(createLoginScene(primaryStage, inventory, admin, worker, student));
        primaryStage.show();
    }

    private Scene createLoginScene(Stage stage, Inventory inventory, Admin admin, StudentAssistant worker, Student student) {
        Label titleLabel = new Label("Welcome! =)");
        Label subtitleLabel = new Label("Select a user type:");

        //buttons for nav
        Button adminButton = new Button("Admin Page");
        Button workerButton = new Button("Student Worker Page");
        Button studentButton = new Button("Student Page");

        //when admin button is clicked, we go to the admin scene
        adminButton.setOnAction(e -> stage.setScene(createAdminScene(stage, inventory, admin, worker, student)));

        //when worker button is clicked, we go to worker scene
        workerButton.setOnAction(e -> stage.setScene(createWorkerScene(stage, inventory, admin, worker, student)));

        //when student button is clicked ,we go to student scene
        studentButton.setOnAction(e -> stage.setScene(createStudentScene(stage, inventory, admin, worker, student)));

        //vertical box layout
        VBox layout = new VBox(15);
        layout.setPadding(new Insets(20));
        //adding all the elements to the layout
        layout.getChildren().addAll(titleLabel, subtitleLabel, adminButton, workerButton, studentButton);

        return new Scene(layout, 400, 250);
    }

    private Scene createAdminScene(Stage stage, Inventory inventory, Admin admin, StudentAssistant worker, Student student) {
        Label pageLabel = new Label("You are in Admin Page *^-^*");

        //text fields to enter input
        TextField assetIdField = new TextField();
        assetIdField.setPromptText("Asset ID");

        TextField itemNameField = new TextField();
        itemNameField.setPromptText("Item Name");

        TextField statusField = new TextField();
        statusField.setPromptText("Status");

        //field for removing an item
        TextField removeAssetIdField = new TextField();
        removeAssetIdField.setPromptText("Asset ID to Remove");

        TextArea outputArea = new TextArea();
        outputArea.setEditable(false);
        outputArea.setPrefHeight(250);

        Button addItemButton = new Button("Add Item");
        Button removeItemButton = new Button("Remove Item");
        Button viewInventoryButton = new Button("View Inventory");
        Button backButton = new Button("Back");

        //when add button is pressed, we get data from text fields
        addItemButton.setOnAction(e -> {
            String assetId = assetIdField.getText();
            String itemName = itemNameField.getText();
            String status = statusField.getText();

            //check for empty text fields
            if (assetId.isEmpty() || itemName.isEmpty() || status.isEmpty()) {
                outputArea.setText("Please fill in all item fields.");
                return;
            }

            //create item with known values and call addEquipment function
            Equipment item = new Equipment(assetId, itemName, status);
            admin.addEquipment(inventory, item);

            outputArea.setText("Admin added item:\n" + item.displayInfo());

            assetIdField.clear();
            itemNameField.clear();
            statusField.clear();

        });

        //when remove is pressed, we store information from text field
        removeItemButton.setOnAction(e -> {
            String assetId = removeAssetIdField.getText();

            if (assetId.isEmpty()) {
                outputArea.setText("Enter an Asset ID to remove.");
                return;
            }

            //store item at ID as an equipment object
            Equipment foundItem = inventory.findItemByID(assetId);

            if (foundItem == null)
                outputArea.setText("Item not found.");

            //if id exists, we remove it from inventory
            else {
                admin.removeEquipment(inventory, assetId);
                outputArea.setText("Removed item:\n" + foundItem.displayInfo());
            }

            removeAssetIdField.clear();
        });

        //call getInventoryText function to display current items
        viewInventoryButton.setOnAction(e -> {
            outputArea.setText(getInventoryText(inventory));
        });

        //go back to login scene
        backButton.setOnAction(e ->
                stage.setScene(createLoginScene(stage, inventory, admin, worker, student))
        );

        //display everything in a vertical layout
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.getChildren().addAll(
                pageLabel,
                new Label("Add Equipment"),
                assetIdField,
                itemNameField,
                statusField,
                addItemButton,
                new Label("Remove Equipment"),
                removeAssetIdField,
                removeItemButton,
                viewInventoryButton,
                backButton,
                outputArea
        );

        return new Scene(layout, 500, 700);
    }

    private Scene createWorkerScene(Stage stage, Inventory inventory, Admin admin, StudentAssistant worker, Student student) {
        Label pageLabel = new Label("You are in Student Worker Page *^-^*");

        //collect information needed to checkout or return objects
        TextField checkoutAssetIdField = new TextField();
        checkoutAssetIdField.setPromptText("Asset ID to Check Out");

        TextField returnAssetIdField = new TextField();
        returnAssetIdField.setPromptText("Asset ID to Return");

        //big text area to PURELY display information
        TextArea outputArea = new TextArea();
        outputArea.setEditable(false);
        outputArea.setPrefHeight(250);

        Button checkoutButton = new Button("Check Out Item");
        Button returnButton = new Button("Return Item");
        Button viewInventoryButton = new Button("View Inventory");
        Button backButton = new Button("Back");

        //if pressed, we find item with the ID and call checkout function
        checkoutButton.setOnAction(e -> {
            String assetId = checkoutAssetIdField.getText();

            if (assetId.isEmpty()) {
                outputArea.setText("Enter an Asset ID to check out.");
                return;
            }

            Equipment item = inventory.findItemByID(assetId);

            if (item == null) {
                outputArea.setText("Item not found.");
                return;
            }

            worker.checkoutEquipment(item, student);

            //call transaction and display details
            Transaction transaction = worker.createTransaction(
                    item, student, "Check Out");

            outputArea.setText("Checkout completed:\n" + transaction.displayInfo());
            checkoutAssetIdField.clear();
        });

        //when pressed, we find item by ID and call returnEquipment function
        returnButton.setOnAction(e -> {
            String assetId = returnAssetIdField.getText();

            if (assetId.isEmpty()) {
                outputArea.setText("Enter an Asset ID to return.");
                return;
            }

            Equipment item = inventory.findItemByID(assetId);

            if (item == null) {
                outputArea.setText("Item not found.");
                return;
            }

            worker.returnEquipment(item);

            Transaction transaction = worker.createTransaction(
                    item, student, "Return");

            outputArea.setText("Return completed:\n" + transaction.displayInfo());
            returnAssetIdField.clear();
        });

        //same thing again
        viewInventoryButton.setOnAction(e -> {
            outputArea.setText(getInventoryText(inventory));
        });

        backButton.setOnAction(e ->
                stage.setScene(createLoginScene(stage, inventory, admin, worker, student))
        );

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.getChildren().addAll(
                pageLabel,
                new Label("Check Out Equipment"),
                checkoutAssetIdField,
                checkoutButton,
                new Label("Return Equipment"),
                returnAssetIdField,
                returnButton,
                viewInventoryButton,
                backButton,
                outputArea
        );

        return new Scene(layout, 500, 600);
    }

    private Scene createStudentScene(Stage stage, Inventory inventory, Admin admin, StudentAssistant worker, Student student) {
        Label pageLabel = new Label("You are in Student Page *^-^*");

        TextArea outputArea = new TextArea();
        outputArea.setEditable(false);
        outputArea.setPrefHeight(300);

        //this scene is only displaying things
        Button viewInventoryButton = new Button("View Inventory");
        Button viewMyInfoButton = new Button("View My Info");
        Button backButton = new Button("Back");

        viewInventoryButton.setOnAction(e -> {
            outputArea.setText(getInventoryText(inventory));});

        //call on displayInfo function for student object
        viewMyInfoButton.setOnAction(e -> {
            outputArea.setText(student.displayInfo());});

        backButton.setOnAction(e ->
                stage.setScene(createLoginScene(stage, inventory, admin, worker, student)));

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.getChildren().addAll(
                pageLabel,
                viewInventoryButton,
                viewMyInfoButton,
                backButton,
                outputArea
        );

        return new Scene(layout, 450, 450);
    }

    //I made this a private class because it's only meant to be used within this app class
    private String getInventoryText(Inventory inventory) {
        //using StringBuilder to make a big string
        StringBuilder builder = new StringBuilder();
        //display total number of items in inventory
        builder.append(inventory.displayInfo()).append("\n\n");

        if (inventory.getItems().isEmpty())
            builder.append("Inventory is empty.");

        else { //use enhanced for loop to append details of each item
            for (Equipment item : inventory.getItems()) {
                builder.append(item.displayInfo()).append("\n");
            }
        }
        //finally converting StringBuilder to a string and returning it
        return builder.toString();
    }

    public static void main(String[] args) {
        launch(args); //calls start() method automatically
    }
}