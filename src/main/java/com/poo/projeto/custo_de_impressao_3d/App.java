package com.poo.projeto.custo_de_impressao_3d;


import java.io.File;

import com.poo.projeto.custo_de_impressao_3d.model.Impressora3D;
import com.poo.projeto.custo_de_impressao_3d.model.MaterialImpressao;
import com.poo.projeto.custo_de_impressao_3d.model.ProjetoImpressao;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class App extends Application {
	private Stage primaryStage;
	
	//Classe calculadora
	
	private CalculadoraCusto calcular = new CalculadoraCusto();
//	Impressoras
	private Impressora3D ender3 = new Impressora3D("Ender 3", 1500.0, 350.0, "/img/ender3.png", "ender 3 é inicial");
	private Impressora3D k1 = new Impressora3D("Creality K1", 3500.0, 500, "/img/k1.png", "k1 é bom");
	private Impressora3D bambu_a1 = new Impressora3D("Bambu Lab A1", 4200.0, 400, "/img/bambu_a1.png", "Bambu 1 é boa");
//	Impressora selecionada
	private Impressora3D impressoraSelecionada = new Impressora3D();
// 	Materiais
	private MaterialImpressao baixa = new MaterialImpressao("PLA baixa densidade", "Baixa", 0.08);
	private MaterialImpressao media = new MaterialImpressao("PLA média densidade", "Média", 0.12);
	private MaterialImpressao alta = new MaterialImpressao("PLA alta densidade", "Alta", 0.18);
//	Material selecionado
	private MaterialImpressao materialSelecionado = new MaterialImpressao();
//	Projeto que o usuario está fazendo
	ProjetoImpressao projeto = new ProjetoImpressao();
	
// atributos de informacao para atualizar dinamicamente
//Informações da impressora
	private Label lblImpressoraInfo = new Label();
	private Label fieldValorInfo = new Label();
	private Label fieldPotenciaInfo = new Label();
	private Label descInfo = new Label();
	private ImageView viewImpressora = new ImageView();
//Informções do resultado
	Label lblMaterialValor = new Label();
	Label lblMaterialFormula = new Label();
	Label lblEnergiaValor = new Label();
	Label lblEnergiaFormula = new Label();
	Label lblImpressora = new Label();
	Label lblImpressoraFormula = new Label();
	Label lblManutencao = new Label();
	Label lblManutencaoFormula = new Label();
//	@SuppressWarnings("exports")
	
	private VBox vbProjectInformation() {
		VBox container  = new VBox(20);
		container.getStyleClass().add("section");
		Label titulo = new Label("Informações do Projeto");
		titulo.getStyleClass().add("h2");
		
		HBox hbModeloImpressora = new HBox(50);
		Label lblModelo = new Label("Impressora");
		lblModelo.getStyleClass().add("label-form");
		ComboBox<Impressora3D> comboboxModelo = new ComboBox<>();
		comboboxModelo.getItems().addAll(ender3, k1, bambu_a1);
		comboboxModelo.getStyleClass().add("field");
		comboboxModelo.setOnAction(e -> {
		    impressoraSelecionada = comboboxModelo.getValue();
		    
		    lblImpressoraInfo.setText(impressoraSelecionada.getModelo());
		    fieldValorInfo.setText(String.valueOf(impressoraSelecionada.getPreco()));
		    fieldPotenciaInfo.setText(String.valueOf(impressoraSelecionada.getPotencia()));
		    descInfo.setText(impressoraSelecionada.getDescricao());
		    
		    Image img = new Image(getClass().getResourceAsStream(impressoraSelecionada.getCaminhoImagem()));
		    viewImpressora.setImage(img);
		});
		
		hbModeloImpressora.getChildren().addAll(lblModelo,comboboxModelo);
		
		
		HBox hbMaterial = new HBox(50);
		Label lblMaterial = new Label("Material");
		lblMaterial.getStyleClass().add("label-form");
		ComboBox<MaterialImpressao> comboboxMaterial = new ComboBox<>();
		comboboxMaterial.getItems().addAll(baixa, media, alta);
		comboboxMaterial.getStyleClass().add("field");
		comboboxMaterial.setOnAction(e->{
			materialSelecionado = comboboxMaterial.getValue();
		});
		hbMaterial.getChildren().addAll(lblMaterial, comboboxMaterial);
		
		HBox hbCaminhoProjeto = new HBox(50);
		Label lblCaminhoProjeto = new Label("Arquivo STL");
		lblCaminhoProjeto.getStyleClass().add("label-form");
		Button btnCaminhoProjeto= new Button("Selecionar");
		btnCaminhoProjeto.getStyleClass().add("field");
		FileChooser fcCaminhoProjeto = new FileChooser();
		fcCaminhoProjeto.setTitle("Selecionar Projeto");
		fcCaminhoProjeto.getExtensionFilters().add(new FileChooser.ExtensionFilter("Arquivos de Projeto", "*.stl"));
		btnCaminhoProjeto.setOnAction(e -> {
		    File arquivo = fcCaminhoProjeto.showOpenDialog(primaryStage);
		    if (arquivo != null) {
		        btnCaminhoProjeto.setText(arquivo.getPath());
		    }
		});
		hbCaminhoProjeto.getChildren().addAll(lblCaminhoProjeto, btnCaminhoProjeto);
		
		HBox hbDescProjeto = new HBox(50);
		Label lblDescricao = new Label("Descrição");
		lblDescricao.getStyleClass().add("label-form");
		TextArea txtADescricao = new TextArea();
		hbDescProjeto.getChildren().addAll(lblDescricao, txtADescricao);
		
		HBox hbQtdMaterial = new HBox(50);
		Label lblQtdMaterial = new Label("Quantidade de Material(g)");
		lblQtdMaterial.getStyleClass().add("label-form");
		TextField txtQtdMaterial = new TextField();
		txtQtdMaterial.getStyleClass().add("field");
		hbQtdMaterial.getChildren().addAll(lblQtdMaterial, txtQtdMaterial);
		
		HBox hbTempoImpressao = new HBox(50);
		Label lblTempoImpressao = new Label("Tempo de Impressão");
		lblTempoImpressao.getStyleClass().add("label-form");
		TextField txtTempoImpressao = new TextField();
		txtTempoImpressao.getStyleClass().add("field");
		hbTempoImpressao.getChildren().addAll(lblTempoImpressao, txtTempoImpressao);
		
		HBox hbCustoEnergia = new HBox(50);
		Label lblCustoEnergia = new Label("Custo de Eletricidade($/kWh)");
		lblCustoEnergia.getStyleClass().add("label-form");
		TextField txtCustoEnergia = new TextField();
		txtCustoEnergia.getStyleClass().add("field");
		hbCustoEnergia.getChildren().addAll(lblCustoEnergia, txtCustoEnergia);
		
		HBox hbValorMaoObra = new HBox(50);
		Label lblValorMaoObra = new Label("Valor da Mão de Obra");
		lblValorMaoObra.getStyleClass().add("label-form");
		TextField txtValorMaoObra = new TextField();
		txtValorMaoObra.getStyleClass().add("field");
		hbValorMaoObra.getChildren().addAll(lblValorMaoObra, txtValorMaoObra);
		
		HBox hbMargemLucro = new HBox(50);
		Label lblMargemLucro = new Label("Margem de Lucro");
		lblMargemLucro.getStyleClass().add("label-form");
		TextField txtMargemLucro = new TextField();
		txtMargemLucro.getStyleClass().add("mini-field");
		hbMargemLucro.getChildren().addAll(lblMargemLucro, txtMargemLucro);
		
		Button btnCalcular = new Button("Calcular");
		btnCalcular.getStyleClass().add("btnCalcular");
		
		container.getChildren().addAll(titulo,hbModeloImpressora, hbMaterial, hbCaminhoProjeto, hbDescProjeto, hbQtdMaterial, hbTempoImpressao, hbCustoEnergia, hbValorMaoObra, hbMargemLucro, btnCalcular);
		return container;	
	}
	VBox vbPrinterInformation() {
		VBox container = new VBox();
		container.getStyleClass().add("section");
		ProjetoImpressao projeto = new ProjetoImpressao();
	    Label titulo = new Label("Impressora Selecionada");
	    titulo.getStyleClass().add("h2");

	    HBox hbImpressora = new HBox();
	    viewImpressora.setFitHeight(500);
	    viewImpressora.setFitWidth(500);

	    VBox vbImpressora = new VBox();
	    hbImpressora.getChildren().addAll(viewImpressora, vbImpressora);

	    HBox hbValor = new HBox();
	    Label lblValor = new Label("Preço: ");
	    HBox hbPotencia = new HBox();
	    Label lblPotencia = new Label("Potência: ");
	    hbPotencia.getChildren().addAll(lblPotencia, fieldPotenciaInfo);

	    HBox hbDesc = new HBox();
	    hbDesc.getChildren().add(descInfo);

	    hbValor.getChildren().addAll(lblValor, fieldValorInfo);
	    vbImpressora.getChildren().addAll(lblImpressoraInfo, hbValor, hbPotencia, hbDesc);
	    container.getChildren().addAll(titulo, hbImpressora);
	    return container;
	}
	private VBox vbResults() {
		VBox container = new VBox();
		container.getStyleClass().add("section");
		Label titulo = new Label("Custos Resumidos");
		titulo.getStyleClass().add("h2");
		
		HBox cards = new HBox(20);
		VBox cardCustoMaterial = new VBox();
		Label lblCustoMaterial = new Label("Custo do Material");
		cardCustoMaterial.getChildren().addAll(lblCustoMaterial,lblMaterialValor, lblMaterialFormula);
		
		VBox cardCustoEnergia = new VBox();
		Label lblCustoEnergia = new Label("Custo de Energia");
		cardCustoEnergia.getChildren().addAll(lblCustoEnergia, lblEnergiaValor, lblEnergiaFormula);
		
		VBox cardCustoImpressora = new VBox();
		Label lblCustoImpressora = new Label("Custo da Impressora");
		cardCustoImpressora.getChildren().addAll(lblCustoImpressora, lblImpressora, lblImpressoraFormula);
		
		VBox cardCustoManutencao = new VBox();
		Label lblCustoManutencao = new Label("Custo de Manutenção");

		cardCustoManutencao.getChildren().addAll(lblCustoManutencao, lblManutencao, lblManutencaoFormula);
		cards.getChildren().addAll(cardCustoMaterial, cardCustoEnergia, cardCustoImpressora, cardCustoManutencao);
		HBox hbResultados = new HBox();
		VBox vbCustoTotal = new VBox();
		VBox vbValorSugerido = new VBox();
		
		hbResultados.getChildren().addAll(vbCustoTotal, vbValorSugerido);
		container.getChildren().addAll(titulo, cards,hbResultados);
		return container;
	}
	@Override
    public void start(Stage stage) {
		this.primaryStage = stage;
		VBox root = new VBox(10);
		HBox hbForm = new HBox(20);
		hbForm.getChildren().addAll(vbProjectInformation(), vbPrinterInformation());
		root.getChildren().addAll(hbForm, vbResults());
    	root.getStyleClass().add("root");
		root.getStylesheets().add("/style.css");
		
		
        stage.setScene(new Scene(root, 800, 600));
        stage.setMaximized(true);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

}