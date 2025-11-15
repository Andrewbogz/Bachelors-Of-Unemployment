module com.unemployed.airlinebookingapp {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.unemployed.airlinebookingapp to javafx.fxml;
    opens com.unemployed.booking to javafx.fxml;
    opens com.unemployed.bookingdetails to javafx.fxml;
    opens com.unemployed.login to javafx.fxml;
    exports com.unemployed.airlinebookingapp;
    exports com.unemployed.booking;
    exports com.unemployed.bookingdetails;
    exports com.unemployed.login;
    exports com.unemployed.mutuc;
}