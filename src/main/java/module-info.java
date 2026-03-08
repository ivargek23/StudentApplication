module hr.algebra.clientapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires static lombok;
    requires java.net.http;
    requires com.fasterxml.jackson.databind;
    requires javafx.graphics;
    requires javafx.base;
    requires com.fasterxml.jackson.core;


    opens hr.algebra.clientapp to javafx.fxml;
    exports hr.algebra.clientapp;
    exports hr.algebra.clientapp.controller;
    exports hr.algebra.clientapp.model;
    opens hr.algebra.clientapp.model to com.fasterxml.jackson.databind;
    opens hr.algebra.clientapp.controller to javafx.fxml;
}