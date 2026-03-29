module hr.algebra.clientapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires static lombok;
    requires java.net.http;
    requires com.fasterxml.jackson.databind;
    requires javafx.graphics;
    requires javafx.base;
    requires com.fasterxml.jackson.core;
    requires com.fasterxml.jackson.annotation;
    requires java.desktop;

    opens hr.algebra.clientapp to javafx.fxml;
    exports hr.algebra.clientapp;
    exports hr.algebra.clientapp.controller;
    exports hr.algebra.clientapp.model;
    exports hr.algebra.clientapp.dto;
    opens hr.algebra.clientapp.model to com.fasterxml.jackson.databind, javafx.base;
    opens hr.algebra.clientapp.dto to com.fasterxml.jackson.databind, javafx.base;
    opens hr.algebra.clientapp.controller to javafx.fxml;
    exports hr.algebra.clientapp.controller.student;
    exports hr.algebra.clientapp.controller.course;
    opens hr.algebra.clientapp.controller.course to javafx.fxml;
    opens hr.algebra.clientapp.controller.student to javafx.fxml;
}