
module duoc.com.clinicaveterinariahuellaviva {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens duoc.com.clinicaveterinariahuellaviva to javafx.fxml;
    opens duoc.com.clinicaveterinariahuellaviva.controller to javafx.fxml;

    exports duoc.com.clinicaveterinariahuellaviva;
    exports duoc.com.clinicaveterinariahuellaviva.controller;
    exports duoc.com.clinicaveterinariahuellaviva.model;
    exports duoc.com.clinicaveterinariahuellaviva.dao;
    exports duoc.com.clinicaveterinariahuellaviva.repository;
    exports duoc.com.clinicaveterinariahuellaviva.exception;
    exports duoc.com.clinicaveterinariahuellaviva.util;
}
