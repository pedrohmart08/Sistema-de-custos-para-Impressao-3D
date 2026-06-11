package com.poo.projeto.custo_de_impressao_3d;


import com.poo.projeto.custo_de_impressao_3d.model.Impressora3D;
import com.poo.projeto.custo_de_impressao_3d.model.MaterialImpressao;
import com.poo.projeto.custo_de_impressao_3d.model.ProjetoImpressao;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {
	private Stage primaryStage;
	VBox root = new VBox(10);
	private boolean temaEscuro = false;
	
	//instancia da Classe calculadora
	
	private CalculadoraCusto calcular = new CalculadoraCusto();
//	Impressoras
	private Impressora3D ender3 = new Impressora3D("Ender 3", 1500.0, 350.0, "/img/ender3.png", "A Ender 3, da Creality, é uma das impressoras 3D do tipo FDM (Modelagem por Deposição Fundida) mais populares e vendidas no mundo. É mundialmente reconhecida pelo seu excelente custo-benefício, estrutura robusta em alumínio e comunidade aberta (open-source) de entusiastas.");
	private Impressora3D k1 = new Impressora3D("Creality K1", 3500.0, 500, "/img/k1.png", "A Creality K1 é uma impressora 3D do tipo FDM (Modelagem por Deposição Fundida) de alta velocidade, projetada para unir agilidade e qualidade. Reconhecida por seu sistema CoreXY, ela alcança velocidades de até 600 mm/s e acelerações de 20000 mm/s², imprimindo até 12 vezes mais rápido que modelos tradicionais.");
	private Impressora3D bambu_a1 = new Impressora3D("Bambu Lab A1", 4200.0, 400, "/img/bambu_a1.png", "A Bambu Lab A1 é uma impressora 3D FDM de alta velocidade e alto desempenho, projetada para oferecer uma experiência \"plug and play\". Famosa pela sua calibração totalmente automática e facilidade de uso, dispensa configurações manuais complexas. É a escolha ideal tanto para iniciantes quanto para profissionais que buscam excelência e agilidade.");
// 	Materiais
	private MaterialImpressao baixa = new MaterialImpressao("PLA baixa densidade", "Baixa", 0.08);
	private MaterialImpressao media = new MaterialImpressao("PLA média densidade", "Média", 0.12);
	private MaterialImpressao alta = new MaterialImpressao("PLA alta densidade", "Alta", 0.18);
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
	private Label lblMaterialValor = new Label();
	private Label lblEnergiaValor = new Label();
	private Label lblImpressora = new Label();
	private Label lblMaodeObra = new Label();
	private Label lblCustoTotal = new Label("R$ —");
	private Label lblValorVenda = new Label("R$ —");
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
		    projeto.setImpressoraUsada(comboboxModelo.getValue());
		    
		    lblImpressoraInfo.setText(projeto.getImpressoraUsada().getModelo());
		    fieldValorInfo.setText(String.valueOf(projeto.getImpressoraUsada().getPreco()));
		    fieldPotenciaInfo.setText(String.valueOf(projeto.getImpressoraUsada().getPotencia()));
		    descInfo.setText(projeto.getImpressoraUsada().getDescricao());
		    
		    try {
		        Image img = new Image(getClass().getResourceAsStream(projeto.getImpressoraUsada().getCaminhoImagem()));
		        viewImpressora.setImage(img);
		    } catch (Exception ex) {
		        viewImpressora.setImage(null);
		    }
		});
		
		hbModeloImpressora.getChildren().addAll(lblModelo,comboboxModelo);
		
		
		HBox hbMaterial = new HBox(50);
		Label lblMaterial = new Label("Material");
		lblMaterial.getStyleClass().add("label-form");
		ComboBox<MaterialImpressao> comboboxMaterial = new ComboBox<>();
		comboboxMaterial.getItems().addAll(baixa, media, alta);
		comboboxMaterial.setOnAction(e->{
			projeto.setMaterialUsado(comboboxMaterial.getValue());
		});
		hbMaterial.getChildren().addAll(lblMaterial, comboboxMaterial);
		
		HBox hbCaminhoProjeto = new HBox(50);
		Label lblCaminhoProjeto = new Label("Arquivo STL");
		lblCaminhoProjeto.getStyleClass().add("label-form");
		Button btnCaminhoProjeto= new Button("Selecionar");
		btnCaminhoProjeto.getStyleClass().add("field");
		TextField txtCaminho = new TextField();
		txtCaminho.getStyleClass().add("field");
		hbCaminhoProjeto.getChildren().addAll(lblCaminhoProjeto, txtCaminho);
		
		HBox hbDescProjeto = new HBox(50);
		Label lblDescricao = new Label("Descrição");
		lblDescricao.getStyleClass().add("label-form");
		TextArea txtADescricao = new TextArea();
		txtADescricao.getStyleClass().add("field");
		hbDescProjeto.getChildren().addAll(lblDescricao, txtADescricao);
		
		HBox hbQtdMaterial = new HBox(50);
		Label lblQtdMaterial = new Label("Quantidade de Material(g)");
		lblQtdMaterial.getStyleClass().add("label-form");
		TextField txtQtdMaterial = new TextField();
		txtQtdMaterial.getStyleClass().add("field");
		hbQtdMaterial.getChildren().addAll(lblQtdMaterial, txtQtdMaterial);
		
		HBox hbTempoImpressao = new HBox(50);
		Label lblTempoImpressao = new Label("Tempo de Impressão(h)");
		lblTempoImpressao.getStyleClass().add("label-form");
		TextField txtTempoImpressao = new TextField();
		txtTempoImpressao.getStyleClass().add("field");
		hbTempoImpressao.getChildren().addAll(lblTempoImpressao, txtTempoImpressao);
		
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
		btnCalcular.setOnAction(e->{
			if (comboboxModelo.getValue() == null || comboboxMaterial.getValue() == null) {

			    Alert erroForm = new Alert(AlertType.ERROR);
			    erroForm.setContentText("Selecione a impressora e o material.");
			    erroForm.show();
			    return;
			}
			try {
				projeto.setDescricao(txtADescricao.getText());
				projeto.setCaminhoModelo(txtCaminho.getText());
			    projeto.setQuantidadeMaterial(Double.parseDouble(txtQtdMaterial.getText()));
			    projeto.setHorasImpressao(Double.parseDouble(txtTempoImpressao.getText()));
			    projeto.setValorMaoDeObra(Double.parseDouble(txtValorMaoObra.getText()));
			    projeto.setMargemDeLucro(Double.parseDouble(txtMargemLucro.getText()));

			    double custoMaterial = calcular.calcularCustoMaterial(
			    	    projeto.getQuantidadeMaterial(), projeto.getMaterialUsado()
			    );
			    double custoMaquina    = calcular.calcularCustoMaquina(projeto.getImpressoraUsada(), projeto.getHorasImpressao());
			    double custoEnergia    = calcular.calcularCustoEnergia(projeto.getImpressoraUsada(), projeto.getHorasImpressao());
			    double custoMaoObra    = calcular.calcularCustoMaoObra(projeto.getHorasImpressao(), projeto.getValorMaoDeObra());
			    double custoManutencao = calcular.calcularCustoManutencao(custoMaquina);
			    double custoTotal      = calcular.calcularCustoTotal(custoMaterial, custoEnergia, custoMaquina, custoMaoObra, custoManutencao);
			    double valorVenda      = calcular.calcularValorVenda(custoTotal, projeto.getMargemDeLucro());

			    lblMaterialValor.setText(String.format("R$ %.2f", custoMaterial));
			    lblEnergiaValor.setText(String.format("R$ %.2f",  custoEnergia));
			    lblImpressora.setText(String.format("R$ %.2f",    custoMaquina));
			    lblMaodeObra.setText(String.format("R$ %.2f",     custoMaoObra));
			    lblCustoTotal.setText(String.format("R$ %.2f",    custoTotal));
			    lblValorVenda.setText(String.format("R$ %.2f",    valorVenda));

			} catch (NumberFormatException ex) {
			    Alert alerta = new Alert(AlertType.ERROR);
			    alerta.setContentText("Preencha todos os campos.");
			    alerta.show();
			}
		});
		
		container.getChildren().addAll(titulo,hbModeloImpressora, hbMaterial, hbCaminhoProjeto, hbDescProjeto, hbQtdMaterial, hbTempoImpressao, hbValorMaoObra, hbMargemLucro, btnCalcular);
		return container;	
	}
	private VBox vbPrinterInformation() {
		VBox container = new VBox();
		container.getStyleClass().add("section");
	    Label titulo = new Label("Impressora Selecionada");
	    titulo.getStyleClass().add("h2");
	    lblImpressoraInfo.getStyleClass().add("h2");

	    HBox hbImpressora = new HBox();
	    viewImpressora.setFitHeight(400);
	    viewImpressora.setFitWidth(425);

	    VBox vbImpressora = new VBox();
	    vbImpressora.getStyleClass().addAll("card", "card-Impressora");
	    hbImpressora.getChildren().addAll(viewImpressora, vbImpressora);

	    HBox hbValor = new HBox();
	    Label lblValor = new Label("Preço: ");
	    hbValor.getChildren().addAll(lblValor, fieldValorInfo);
	    HBox hbPotencia = new HBox();
	    Label lblPotencia = new Label("Potência: ");
	    hbPotencia.getChildren().addAll(lblPotencia, fieldPotenciaInfo);

	    HBox hbDesc = new HBox();
	    hbDesc.getChildren().add(descInfo);
	    HBox hbCustoEnergia = new HBox();
	    Label custoEnergia = new Label("Valor Kwh: 1.05");
	    hbCustoEnergia.getChildren().addAll(custoEnergia);
	    
	    vbImpressora.getChildren().addAll(lblImpressoraInfo, hbValor, hbPotencia, hbCustoEnergia, hbDesc);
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
		cardCustoMaterial.getStyleClass().add("card");
		Label lblCustoMaterial = new Label("Custo do Material");
		Label lblMaterialFormula = new Label("Gramas usadas * Custo por Grama do Material");
		cardCustoMaterial.getChildren().addAll(lblCustoMaterial,lblMaterialValor, lblMaterialFormula);
		
		VBox cardCustoImpressora = new VBox();
		cardCustoImpressora.getStyleClass().add("card");
		Label lblCustoImpressora = new Label("Custo da Máquina");
		Label lblImpressoraFormula = new Label("Custo por Hora / Horas de Impressão");
		cardCustoImpressora.getChildren().addAll(lblCustoImpressora, lblImpressora, lblImpressoraFormula);
		
		VBox cardCustoEnergia = new VBox();
		cardCustoEnergia.getStyleClass().add("card");
		Label lblCustoEnergia = new Label("Custo de Energia");
		Label lblEnergiaFormula = new Label("Energia Kwh x Valor Kwh");
		cardCustoEnergia.getChildren().addAll(lblCustoEnergia, lblEnergiaValor, lblEnergiaFormula);
		
		VBox cardCustoMaodeObra = new VBox();
		cardCustoMaodeObra.getStyleClass().add("card");
		Label lblCustoMaodeObra = new Label("Custo de Mão de Obra");
		Label lblFormulaMaodeObra = new Label("Horas de Impressão × Valor por Hora");
		cardCustoMaodeObra.getChildren().addAll(lblCustoMaodeObra, lblMaodeObra, lblFormulaMaodeObra);
		
		
		
		cards.getChildren().addAll(cardCustoMaterial, cardCustoImpressora, cardCustoEnergia, cardCustoMaodeObra);
		
		HBox hbResultados = new HBox(20);
		VBox vbCustoTotal = new VBox();
		VBox vbValorSugerido = new VBox();
		vbValorSugerido.getChildren().addAll(new Label("Valor Sugerido"), lblValorVenda);
		vbCustoTotal.getChildren().addAll(new Label("Custo Total"), lblCustoTotal);
		
		
		
		hbResultados.getChildren().addAll(vbCustoTotal, vbValorSugerido);
		hbResultados.getStyleClass().addAll("container-resultado");
		Button btnTema = new Button("🌙 Tema Escuro");
		btnTema.getStyleClass().add("btnTema");
		btnTema.setOnAction(e -> {
		    temaEscuro = !temaEscuro;
		    if (temaEscuro) {
		        root.getStylesheets().remove("/style2.css");
		        root.getStylesheets().add("/style.css");
		        btnTema.setText("☀️ Tema Claro");
		    } else {
		        root.getStylesheets().remove("/style.css");
		        root.getStylesheets().add("/style2.css");
		        btnTema.setText("🌙 Tema Escuro");
		    }
		});
		container.getChildren().addAll(titulo, cards, hbResultados, btnTema);
		
		return container;
	}
	@Override
    public void start(Stage stage) {
		this.primaryStage = stage;
		root = new VBox(10);
		
		HBox hbForm = new HBox(20);
		hbForm.getChildren().addAll(vbProjectInformation(), vbPrinterInformation());
		root.getChildren().addAll(hbForm, vbResults());
    	root.getStyleClass().add("root");
    	root.getStylesheets().add("/style2.css");
		
		
        stage.setScene(new Scene(root, 800, 600));
        stage.setMaximized(true);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

}