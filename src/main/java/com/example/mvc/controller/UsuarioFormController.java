package com.example.mvc.controller;

import com.example.mvc.domain.Usuario;
import com.example.mvc.service.UsuarioService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class UsuarioFormController {

    @FXML
    private TableView<Usuario> tabelaUsuarios;

    @FXML
    private TableColumn<Usuario, Integer> colId;

    @FXML
    private TableColumn<Usuario, String> colNome;

    @FXML
    private TableColumn<Usuario, String> colEmail;

    private UsuarioService service;

    @FXML
    public void initialize() {
        service = new UsuarioService();

        // Configura as colunas ligando com os getters de Usuario
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));

        // Carrega os dados
        tabelaUsuarios.setItems(FXCollections.observableArrayList(service.listarUsuarios()));
    }
}