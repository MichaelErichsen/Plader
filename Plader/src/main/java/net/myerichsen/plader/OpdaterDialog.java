package net.myerichsen.plader;

import static net.myerichsen.plader.Konstanter.LOCAL_POSTGRESQL_URL;
import static net.myerichsen.plader.Konstanter.PASSWORD;
import static net.myerichsen.plader.Konstanter.USERID;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

import org.eclipse.jface.resource.FontDescriptor;
import org.eclipse.jface.resource.JFaceResources;
import org.eclipse.jface.resource.LocalResourceManager;
import org.eclipse.swt.SWT;
import org.eclipse.swt.events.SelectionAdapter;
import org.eclipse.swt.events.SelectionEvent;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.layout.RowLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Combo;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Dialog;
import org.eclipse.swt.widgets.Label;
import org.eclipse.swt.widgets.MessageBox;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.swt.widgets.Spinner;
import org.eclipse.swt.widgets.TableItem;
import org.eclipse.swt.widgets.Text;

/**
 * Opdatér en plade i pladesamlingen
 *
 * @author Michael Erichsen, 2025-2026
 */
public class OpdaterDialog extends Dialog {
	protected Plade result;
	protected Shell shlOpdater;
	private Text textForlag;
	private Text textNummer;
	private Spinner spinnerAar;
	private Text textOprettet;
	private Spinner spinnerAntal;
	private Combo comboMedium;
	private Spinner spinnerVolume;
	private Text textTitel;
	private Text textKunstner;
	private Label lblKunstner;
	private Label lblTitel;
	private Label lblVolume;
	private Label lblMedium;
	private Label lblAntal;
	private Label lblAar;
	private Label lblOprettet;
	private LocalResourceManager localResourceManager;
	private Composite composite;
	private Label lblKlassisk;
	private Combo comboKlassisk;

	/**
	 * Create the dialog.
	 *
	 * @param parent
	 * @param style
	 */
	public OpdaterDialog(Shell parent, int style) {
		super(parent, style);
		createResourceManager();
		setText("SWT Dialog");
	}

	/**
	 * Create contents of the dialog.
	 *
	 * @param tableItem
	 * @param connection
	 */
	private void createContents(TableItem tableItem) {
		shlOpdater = new Shell(getParent(), SWT.SHELL_TRIM | SWT.TITLE);
		shlOpdater.setSize(500, 500);
		shlOpdater.setText("Opdatér en plade");
		shlOpdater.setLayout(new GridLayout(2, false));

		final var lblForlag = new Label(shlOpdater, SWT.NONE);
		lblForlag.setFont(localResourceManager.create(FontDescriptor.createFrom("Segoe UI", 12, SWT.NORMAL)));
		lblForlag.setText("Forlag");

		textForlag = new Text(shlOpdater, SWT.BORDER);
		textForlag.setFont(localResourceManager.create(FontDescriptor.createFrom("Segoe UI", 12, SWT.NORMAL)));
		textForlag.setEditable(false);
		textForlag.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 1, 1));

		final var lblNummer = new Label(shlOpdater, SWT.NONE);
		lblNummer.setFont(localResourceManager.create(FontDescriptor.createFrom("Segoe UI", 12, SWT.NORMAL)));
		lblNummer.setText("Nummer");

		textNummer = new Text(shlOpdater, SWT.BORDER);
		textNummer.setFont(localResourceManager.create(FontDescriptor.createFrom("Segoe UI", 12, SWT.NORMAL)));
		textNummer.setEditable(false);
		textNummer.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 1, 1));

		lblKunstner = new Label(shlOpdater, SWT.NONE);
		lblKunstner.setFont(localResourceManager.create(FontDescriptor.createFrom("Segoe UI", 12, SWT.NORMAL)));
		lblKunstner.setText("Kunstner");

		textKunstner = new Text(shlOpdater, SWT.BORDER);
		textKunstner.setFont(localResourceManager.create(FontDescriptor.createFrom("Segoe UI", 12, SWT.NORMAL)));
		textKunstner.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 1, 1));

		lblTitel = new Label(shlOpdater, SWT.NONE);
		lblTitel.setFont(localResourceManager.create(FontDescriptor.createFrom("Segoe UI", 12, SWT.NORMAL)));
		lblTitel.setText("Titel");

		textTitel = new Text(shlOpdater, SWT.BORDER);
		textTitel.setFont(localResourceManager.create(FontDescriptor.createFrom("Segoe UI", 12, SWT.NORMAL)));
		textTitel.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 1, 1));

		lblVolume = new Label(shlOpdater, SWT.NONE);
		lblVolume.setFont(localResourceManager.create(FontDescriptor.createFrom("Segoe UI", 12, SWT.NORMAL)));
		lblVolume.setText("Volume");

		spinnerVolume = new Spinner(shlOpdater, SWT.BORDER);
		spinnerVolume.setFont(localResourceManager.create(FontDescriptor.createFrom("Segoe UI", 12, SWT.NORMAL)));
		spinnerVolume.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 1, 1));

		lblMedium = new Label(shlOpdater, SWT.NONE);
		lblMedium.setFont(localResourceManager.create(FontDescriptor.createFrom("Segoe UI", 12, SWT.NORMAL)));
		lblMedium.setText("Medium");

		comboMedium = new Combo(shlOpdater, SWT.BORDER | SWT.READ_ONLY);
		comboMedium.setFont(localResourceManager.create(FontDescriptor.createFrom("Segoe UI", 12, SWT.NORMAL)));
		comboMedium.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 1, 1));
		comboMedium.add("CD");
		comboMedium.add("LP");
		comboMedium.add("MC");

		lblAntal = new Label(shlOpdater, SWT.NONE);
		lblAntal.setFont(localResourceManager.create(FontDescriptor.createFrom("Segoe UI", 12, SWT.NORMAL)));
		lblAntal.setText("Antal");

		spinnerAntal = new Spinner(shlOpdater, SWT.BORDER);
		spinnerAntal.setFont(localResourceManager.create(FontDescriptor.createFrom("Segoe UI", 12, SWT.NORMAL)));
		spinnerAntal.setMinimum(1);
		spinnerAntal.setSelection(1);
		spinnerAntal.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 1, 1));

		lblAar = new Label(shlOpdater, SWT.NONE);
		lblAar.setFont(localResourceManager.create(FontDescriptor.createFrom("Segoe UI", 12, SWT.NORMAL)));
		lblAar.setText("År");

		spinnerAar = new Spinner(shlOpdater, SWT.BORDER);
		spinnerAar.setFont(localResourceManager.create(FontDescriptor.createFrom("Segoe UI", 12, SWT.NORMAL)));
		spinnerAar.setMinimum(1948);
		spinnerAar.setMaximum(2040);
		spinnerAar.setSelection(1968);
		spinnerAar.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 1, 1));

		lblOprettet = new Label(shlOpdater, SWT.NONE);
		lblOprettet.setFont(localResourceManager.create(FontDescriptor.createFrom("Segoe UI", 12, SWT.NORMAL)));
		lblOprettet.setText("Oprettet");

		textOprettet = new Text(shlOpdater, SWT.BORDER);
		textOprettet.setFont(localResourceManager.create(FontDescriptor.createFrom("Segoe UI", 12, SWT.NORMAL)));
		textOprettet.setEditable(false);
		textOprettet.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 1, 1));

		lblKlassisk = new Label(shlOpdater, SWT.NONE);
		lblKlassisk.setFont(localResourceManager.create(FontDescriptor.createFrom("Segoe UI", 12, SWT.NORMAL)));
		lblKlassisk.setText("Klassisk");

		comboKlassisk = new Combo(shlOpdater, SWT.NONE);
		comboKlassisk.setFont(localResourceManager.create(FontDescriptor.createFrom("Segoe UI", 12, SWT.NORMAL)));
		comboKlassisk.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 1, 1));
		comboKlassisk.add("NEJ");
		comboKlassisk.add("JA");

		populateDialog(tableItem);

		composite = new Composite(shlOpdater, SWT.NONE);
		composite.setLayoutData(new GridData(SWT.RIGHT, SWT.CENTER, false, false, 2, 1));
		final var rl_composite = new RowLayout(SWT.HORIZONTAL);
		rl_composite.pack = false;
		composite.setLayout(rl_composite);

		final var btnOpdater = new Button(composite, SWT.NONE);
		btnOpdater.setFont(localResourceManager.create(FontDescriptor.createFrom("Segoe UI", 12, SWT.NORMAL)));
		btnOpdater.addSelectionListener(new SelectionAdapter() {
			@Override
			public void widgetSelected(SelectionEvent e) {
				opdaterPlade();
				shlOpdater.close();
			}

		});
		btnOpdater.setText("Opdatér");

		final var btnFortryd = new Button(composite, SWT.NONE);
		btnFortryd.setFont(localResourceManager.create(FontDescriptor.createFrom("Segoe UI", 12, SWT.NORMAL)));
		btnFortryd.addSelectionListener(new SelectionAdapter() {
			@Override
			public void widgetSelected(SelectionEvent e) {
				shlOpdater.close();
			}
		});
		btnFortryd.setText("Fortryd");

	}

	private void createResourceManager() {
		localResourceManager = new LocalResourceManager(JFaceResources.getResources());
	}

	/**
	 * Opdatér valgte plade
	 *
	 * @param connection
	 */
	private void opdaterPlade() {
		try {
			final var props = new Properties();
			props.setProperty("user", USERID);
			props.setProperty("password", PASSWORD);
			props.setProperty("useSSL", "true");

			Connection connection = DriverManager.getConnection(LOCAL_POSTGRESQL_URL, "postgres", "admin");

			final var statement = connection.prepareStatement(
					"UPDATE \"PLADE\" SET KUNSTNER = ?, TITEL = ?, VOLUME = ?, MEDIUM = ?, ANTAL = ?, AAR = ?, KLASSISK = ? "
							+ "WHERE FORLAG = ? AND NUMMER = ?");

			statement.setString(1, textKunstner.getText());
			statement.setString(2, textTitel.getText());
			statement.setInt(3, Integer.parseInt(spinnerVolume.getText()));
			statement.setString(4, comboMedium.getText());
			statement.setInt(5, Integer.parseInt(spinnerAntal.getText()));
			statement.setInt(6, Integer.parseInt(spinnerAar.getText()));
			statement.setString(7, comboKlassisk.getText());
			statement.setString(8, textForlag.getText());
			statement.setString(9, textNummer.getText());


			final var rc = statement.executeUpdate();

			connection.close();

			final var messageBox = new MessageBox(shlOpdater, SWT.ICON_INFORMATION);

			if (rc > 0) {
				messageBox.setMessage("Pladen er opdateret");
				result = new Plade(textForlag.getText(), textNummer.getText(), textKunstner.getText(),
						textTitel.getText(), Integer.parseInt(spinnerVolume.getText()), comboMedium.getText(),
						Integer.parseInt(spinnerAntal.getText()), Integer.parseInt(spinnerAar.getText()),
						textOprettet.getText(), comboKlassisk.getText());
			} else {
				messageBox.setMessage("Ingen plade er opdateret");
			}
			messageBox.open();

			return;
		} catch (

		final SQLException e) {
			final var messageBox = new MessageBox(shlOpdater, SWT.ICON_ERROR);
			messageBox.setMessage(e.getMessage());
			messageBox.open();
			e.printStackTrace();
			return;
		}
	}

	/**
	 * Open the dialog.
	 *
	 * @param tableItem
	 *
	 * @return the result
	 */
	public Plade open(TableItem tableItem) {
		createContents(tableItem);
		shlOpdater.open();
		shlOpdater.layout();
		final var display = getParent().getDisplay();
		while (!shlOpdater.isDisposed()) {
			if (!display.readAndDispatch()) {
				display.sleep();
			}
		}
		return result;
	}

	/**
	 * Udfyld dialogen
	 *
	 * @param connection
	 * @param tableItem
	 */
	private void populateDialog(TableItem tableItem) {
		textForlag.setText(tableItem.getText(0));
		textNummer.setText(tableItem.getText(1));
		textKunstner.setText(tableItem.getText(2));
		textTitel.setText(tableItem.getText(3));
		comboMedium.setText(tableItem.getText(5));
		spinnerAntal.setMinimum(1);
		spinnerAntal.setSelection(1);

		try {
			spinnerAar.setSelection(Integer.parseInt(tableItem.getText(7)));
		} catch (final NumberFormatException e) {
		}

		textOprettet.setText(tableItem.getText(8));
		comboKlassisk.setText(tableItem.getText(9));
	}
}
