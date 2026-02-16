module com.example {
    requires org.json;
    requires java.xml;
    requires javafx.controls;
    requires javafx.fxml;
    requires org.slf4j;
    //requires ch.qos.logback;
    requires transitive javafx.graphics;
    opens com.example to javafx.graphics;
    exports com.example;
}
