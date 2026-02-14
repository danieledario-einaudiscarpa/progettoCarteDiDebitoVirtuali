package progettoCarteDebitoVirtuali;

import org.eclipse.swt.SWT;
import org.eclipse.swt.layout.*;
import org.eclipse.swt.widgets.*;
import org.eclipse.jface.resource.*;
import org.eclipse.swt.graphics.*;

public class UiBanca {

	protected Shell shell;
	private Table tableDati;
	private LocalResourceManager localResourceManager;

	// Campi di testo Form Destra
	private Text textCodice;
	private Text textNome;
	private Text textCognome;
	private Text textScadenza;
	private Text textCvv;
	private Text textSaldo;

	public static void main(String[] args) {
		try {
			UiBanca window = new UiBanca();
			window.open();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void open() {
		Display display = Display.getDefault();
		createContents();
		shell.open();
		shell.layout();
		while (!shell.isDisposed()) {
			if (!display.readAndDispatch()) {
				display.sleep();
			}
		}
	}

	protected void createContents() {
		shell = new Shell();
		createResourceManager();
		shell.setSize(1100, 750);
		shell.setText("Gestione Carte");

		shell.setLayout(new GridLayout(2, false));

		// --- ZONA SINISTRA: TABELLA ---
		tableDati = new Table(shell, SWT.BORDER | SWT.FULL_SELECTION);
		tableDati.setHeaderVisible(true);
		tableDati.setLinesVisible(true);

		GridData gd_table = new GridData(SWT.LEFT, SWT.FILL, false, true, 1, 1);
		gd_table.widthHint = 550;
		tableDati.setLayoutData(gd_table);

		String[] titoli = { "Codice", "Tipologia", "Nome", "Cognome", "Scadenza", "CVV", "Saldo" };
		int[] larghezze = { 90, 80, 100, 100, 70, 50, 80 };

		for (int i = 0; i < titoli.length; i++) {
			TableColumn colonna = new TableColumn(tableDati, SWT.NONE);
			colonna.setText(titoli[i]);
			colonna.setWidth(larghezze[i]);
		}

		// --- ZONA DESTRA: FORM ---
		Composite zonaDestra = new Composite(shell, SWT.BORDER);
		zonaDestra.setLayoutData(new GridData(SWT.FILL, SWT.FILL, true, true, 1, 1));
		zonaDestra.setLayout(new GridLayout(3, false));

		Font fontNirmala = localResourceManager.create(FontDescriptor.createFrom("Nirmala UI", 12, SWT.NORMAL));
		Color colorBordo = shell.getDisplay().getSystemColor(SWT.COLOR_DARK_GRAY);

		// Spacer iniziale
		new Label(zonaDestra, SWT.NONE);
		new Label(zonaDestra, SWT.NONE);
		new Label(zonaDestra, SWT.NONE);

		// --- CAMPO: CODICE ---
		Label lblCodice = new Label(zonaDestra, SWT.NONE);
		lblCodice.setFont(fontNirmala);
		lblCodice.setText("Codice:");
		new Label(zonaDestra, SWT.NONE);

		Composite bcCodice = new Composite(zonaDestra, SWT.NONE);
		bcCodice.setBackground(colorBordo);
		bcCodice.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 1, 1));
		GridLayout gl_bcCodice = new GridLayout(1, false);
		gl_bcCodice.marginWidth = 2;
		gl_bcCodice.marginHeight = 2;
		gl_bcCodice.horizontalSpacing = 0;
		gl_bcCodice.verticalSpacing = 0;
		bcCodice.setLayout(gl_bcCodice);

		textCodice = new Text(bcCodice, SWT.NONE);
		textCodice.setFont(fontNirmala);
		textCodice.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, true));

		// Spaziatori verticali
		new Label(zonaDestra, SWT.NONE);
		new Label(zonaDestra, SWT.NONE);
		new Label(zonaDestra, SWT.NONE);

		// --- CAMPO: TIPOLOGIA ---
		Label lblTipologia = new Label(zonaDestra, SWT.NONE);
		lblTipologia.setFont(fontNirmala);
		lblTipologia.setText("Tipologia:");
		new Label(zonaDestra, SWT.NONE);

		Composite compRadio = new Composite(zonaDestra, SWT.NONE);
		compRadio.setLayout(new RowLayout(SWT.HORIZONTAL));
		compRadio.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 1, 1));

		Button rdBronze = new Button(compRadio, SWT.RADIO);
		rdBronze.setForeground(localResourceManager.create(ColorDescriptor.createFrom(new RGB(205, 127, 50))));
		rdBronze.setFont(fontNirmala);
		rdBronze.setText("Bronze");
		rdBronze.setSelection(true);

		Button rdSilver = new Button(compRadio, SWT.RADIO);
		rdSilver.setForeground(localResourceManager.create(ColorDescriptor.createFrom(new RGB(110, 110, 110))));
		rdSilver.setFont(fontNirmala);
		rdSilver.setText("Silver");

		Button rdGold = new Button(compRadio, SWT.RADIO);
		rdGold.setForeground(localResourceManager.create(ColorDescriptor.createFrom(new RGB(218, 165, 32))));
		rdGold.setFont(fontNirmala);
		rdGold.setText("Gold");

		// Spaziatori verticali
		new Label(zonaDestra, SWT.NONE);
		new Label(zonaDestra, SWT.NONE);
		new Label(zonaDestra, SWT.NONE);

		// --- CAMPO: NOME ---
		Label lblNome = new Label(zonaDestra, SWT.NONE);
		lblNome.setFont(fontNirmala);
		lblNome.setText("Nome:");
		new Label(zonaDestra, SWT.NONE);

		Composite bcNome = new Composite(zonaDestra, SWT.NONE);
		bcNome.setBackground(colorBordo);
		bcNome.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 1, 1));
		GridLayout gl_bcNome = new GridLayout(1, false);
		gl_bcNome.marginWidth = 2;
		gl_bcNome.marginHeight = 2;
		gl_bcNome.horizontalSpacing = 0;
		gl_bcNome.verticalSpacing = 0;
		bcNome.setLayout(gl_bcNome);

		textNome = new Text(bcNome, SWT.NONE);
		textNome.setFont(fontNirmala);
		textNome.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, true));

		// Spaziatori verticali
		new Label(zonaDestra, SWT.NONE);
		new Label(zonaDestra, SWT.NONE);
		new Label(zonaDestra, SWT.NONE);

		// --- CAMPO: COGNOME ---
		Label lblCognome = new Label(zonaDestra, SWT.NONE);
		lblCognome.setFont(fontNirmala);
		lblCognome.setText("Cognome:");
		new Label(zonaDestra, SWT.NONE);

		Composite bcCognome = new Composite(zonaDestra, SWT.NONE);
		bcCognome.setBackground(colorBordo);
		bcCognome.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 1, 1));
		GridLayout gl_bcCognome = new GridLayout(1, false);
		gl_bcCognome.marginWidth = 2;
		gl_bcCognome.marginHeight = 2;
		gl_bcCognome.horizontalSpacing = 0;
		gl_bcCognome.verticalSpacing = 0;
		bcCognome.setLayout(gl_bcCognome);

		textCognome = new Text(bcCognome, SWT.NONE);
		textCognome.setFont(fontNirmala);
		textCognome.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, true));

		// Spaziatori verticali
		new Label(zonaDestra, SWT.NONE);
		new Label(zonaDestra, SWT.NONE);
		new Label(zonaDestra, SWT.NONE);

		// --- CAMPO: SCADENZA ---
		Label lblScadenza = new Label(zonaDestra, SWT.NONE);
		lblScadenza.setFont(fontNirmala);
		lblScadenza.setText("Scadenza:");
		new Label(zonaDestra, SWT.NONE);

		Composite bcScadenza = new Composite(zonaDestra, SWT.NONE);
		bcScadenza.setBackground(colorBordo);
		bcScadenza.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 1, 1));
		GridLayout gl_bcScadenza = new GridLayout(1, false);
		gl_bcScadenza.marginWidth = 2;
		gl_bcScadenza.marginHeight = 2;
		gl_bcScadenza.horizontalSpacing = 0;
		gl_bcScadenza.verticalSpacing = 0;
		bcScadenza.setLayout(gl_bcScadenza);

		textScadenza = new Text(bcScadenza, SWT.NONE);
		textScadenza.setFont(fontNirmala);
		textScadenza.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, true));

		// Spaziatori verticali
		new Label(zonaDestra, SWT.NONE);
		new Label(zonaDestra, SWT.NONE);
		new Label(zonaDestra, SWT.NONE);

		// --- CAMPO: CVV ---
		Label lblCvv = new Label(zonaDestra, SWT.NONE);
		lblCvv.setFont(fontNirmala);
		lblCvv.setText("CVV:");
		new Label(zonaDestra, SWT.NONE);

		Composite bcCvv = new Composite(zonaDestra, SWT.NONE);
		bcCvv.setBackground(colorBordo);
		bcCvv.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 1, 1));
		GridLayout gl_bcCvv = new GridLayout(1, false);
		gl_bcCvv.marginWidth = 2;
		gl_bcCvv.marginHeight = 2;
		gl_bcCvv.horizontalSpacing = 0;
		gl_bcCvv.verticalSpacing = 0;
		bcCvv.setLayout(gl_bcCvv);

		textCvv = new Text(bcCvv, SWT.NONE);
		textCvv.setFont(fontNirmala);
		textCvv.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, true));

		// Spaziatori verticali
		new Label(zonaDestra, SWT.NONE);
		new Label(zonaDestra, SWT.NONE);
		new Label(zonaDestra, SWT.NONE);

		// --- CAMPO: IMPORTO ---
		Label lblSaldo = new Label(zonaDestra, SWT.NONE);
		lblSaldo.setFont(fontNirmala);
		lblSaldo.setText("Saldo");
		new Label(zonaDestra, SWT.NONE);

		Composite bcImporto = new Composite(zonaDestra, SWT.NONE);
		bcImporto.setBackground(colorBordo);
		bcImporto.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 1, 1));
		GridLayout gl_bcImporto = new GridLayout(1, false);
		gl_bcImporto.marginWidth = 2;
		gl_bcImporto.marginHeight = 2;
		gl_bcImporto.horizontalSpacing = 0;
		gl_bcImporto.verticalSpacing = 0;
		bcImporto.setLayout(gl_bcImporto);

		textSaldo = new Text(bcImporto, SWT.NONE);
		textSaldo.setFont(fontNirmala);
		textSaldo.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, true));

		// --- BOTTONI AZIONI ---
		new Label(zonaDestra, SWT.NONE);
		new Label(zonaDestra, SWT.NONE);
		new Label(zonaDestra, SWT.NONE);

		Button btnAggiungi = new Button(zonaDestra, SWT.NONE);
		btnAggiungi.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 3, 1));
		btnAggiungi.setFont(localResourceManager.create(FontDescriptor.createFrom("Nirmala UI", 12, SWT.BOLD)));
		btnAggiungi.setText("Aggiungi");

		Button btnRimuovi = new Button(zonaDestra, SWT.NONE);
		btnRimuovi.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 3, 1));
		btnRimuovi.setFont(localResourceManager.create(FontDescriptor.createFrom("Nirmala UI", 12, SWT.BOLD)));
		btnRimuovi.setText("Rimuovi");

		Button btnApplicaModifiche = new Button(zonaDestra, SWT.NONE);
		btnApplicaModifiche.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 3, 1));
		btnApplicaModifiche.setFont(localResourceManager.create(FontDescriptor.createFrom("Nirmala UI", 12, SWT.BOLD)));
		btnApplicaModifiche.setText("Applica modifiche");
		
		new Label(zonaDestra, SWT.NONE);
		new Label(zonaDestra, SWT.NONE);
		new Label(zonaDestra, SWT.NONE);
		
		// --- NUOVO CONTAINER PER I DUE BOTTONI FINALI 50%-50% ---
		Composite bottomContainer = new Composite(zonaDestra, SWT.NONE);
		// Il container occupa tutte e 3 le colonne della griglia padre
		bottomContainer.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 3, 1));
		
		// GridLayout con 'true' forza le colonne ad avere larghezza uguale
		GridLayout glBottom = new GridLayout(2, true); 
		glBottom.marginWidth = 0; // Toglie i margini esterni per allinearsi ai bottoni sopra
		glBottom.marginHeight = 0;
		bottomContainer.setLayout(glBottom);
		
		Button btnImportaFile = new Button(bottomContainer, SWT.NONE);
		btnImportaFile.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false));
		btnImportaFile.setFont(localResourceManager.create(FontDescriptor.createFrom("Nirmala UI", 12, SWT.BOLD)));
		btnImportaFile.setText("Importa file");
		
		Button btnSalvaFile = new Button(bottomContainer, SWT.NONE);
		btnSalvaFile.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false));
		btnSalvaFile.setFont(localResourceManager.create(FontDescriptor.createFrom("Nirmala UI", 12, SWT.BOLD)));
		btnSalvaFile.setText("Salva file");
	}

	private void createResourceManager() {
		localResourceManager = new LocalResourceManager(JFaceResources.getResources(), shell);
	}
}