module com.blackout {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media; // <--- ADD THIS LINE

    opens com.blackout to javafx.fxml;
    exports com.blackout;
}