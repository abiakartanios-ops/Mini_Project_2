module com.example.cardealershipclone1 {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.cardealershipclone2 to javafx.fxml;
    opens com.example.cardealershipclone2.controllers to javafx.fxml;
    opens com.example.cardealershipclone2.models to javafx.fxml;

    exports com.example.cardealershipclone2;
    exports com.example.cardealershipclone2.controllers;
    exports com.example.cardealershipclone2.models;
}