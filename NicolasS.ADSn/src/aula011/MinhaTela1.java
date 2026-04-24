package aula011;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.ImageIcon;
import javax.swing.JRadioButton;
import java.awt.Font;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JCheckBox;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class MinhaTela1 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MinhaTela1 frame = new MinhaTela1();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public MinhaTela1() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lbl = new JLabel("Faça o seu pedido:");
		lbl.setFont(new Font("Vladimir Script", Font.BOLD | Font.ITALIC, 28));
		lbl.setBounds(128, 0, 199, 54);
		contentPane.add(lbl);
		
		JLabel lblNewLabel_1 = new JLabel("");
		lblNewLabel_1.setIcon(new ImageIcon("C:\\Users\\visit0051\\eclipse-workspace\\NicolasS.ADSn\\src\\aula011\\pizzaicon.png"));
		lblNewLabel_1.setBounds(54, 0, 64, 64);
		contentPane.add(lblNewLabel_1);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"", "Coca cola", "Fanta", "Guaraná"}));
		comboBox.setBounds(191, 109, 92, 22);
		contentPane.add(comboBox);
		
		JLabel lblNewLabel = new JLabel("Escolha o sabor:");
		lblNewLabel.setFont(new Font("Vivaldi", Font.BOLD, 17));
		lblNewLabel.setBounds(54, 75, 119, 26);
		contentPane.add(lblNewLabel);
		
		JRadioButton rdbtnNewRadioButton = new JRadioButton("Grande");
		rdbtnNewRadioButton.setFont(new Font("Vivaldi", Font.BOLD | Font.ITALIC, 15));
		rdbtnNewRadioButton.setBounds(6, 182, 83, 23);
		contentPane.add(rdbtnNewRadioButton);
		
		JRadioButton rdbtnNewRadioButton_1 = new JRadioButton("Médio");
		rdbtnNewRadioButton_1.setFont(new Font("Vivaldi", Font.BOLD, 15));
		rdbtnNewRadioButton_1.setBounds(91, 182, 83, 23);
		contentPane.add(rdbtnNewRadioButton_1);
		
		JRadioButton rdbtnNewRadioButton_2 = new JRadioButton("Pequeno");
		rdbtnNewRadioButton_2.setFont(new Font("Viner Hand ITC", Font.BOLD | Font.ITALIC, 12));
		rdbtnNewRadioButton_2.setBounds(175, 182, 97, 22);
		contentPane.add(rdbtnNewRadioButton_2);
		
		JLabel lblNewLabel_2 = new JLabel("Escolha a bebida:");
		lblNewLabel_2.setFont(new Font("Vivaldi", Font.BOLD, 17));
		lblNewLabel_2.setBounds(54, 112, 119, 14);
		contentPane.add(lblNewLabel_2);
		
		JComboBox comboBox_1 = new JComboBox();
		comboBox_1.setModel(new DefaultComboBoxModel(new String[] {"", "Marguerita", "Calabreza", "Peperoni"}));
		comboBox_1.setBounds(191, 78, 92, 22);
		contentPane.add(comboBox_1);
		
		JCheckBox chckbxNewCheckBox = new JCheckBox("Catupiry");
		chckbxNewCheckBox.setFont(new Font("Viner Hand ITC", Font.BOLD | Font.ITALIC, 11));
		chckbxNewCheckBox.setBounds(305, 95, 97, 23);
		contentPane.add(chckbxNewCheckBox);
		
		JCheckBox chckbxNewCheckBox_1 = new JCheckBox("Cheddar");
		chckbxNewCheckBox_1.setFont(new Font("Viner Hand ITC", Font.BOLD | Font.ITALIC, 11));
		chckbxNewCheckBox_1.setBounds(305, 125, 97, 23);
		contentPane.add(chckbxNewCheckBox_1);
		
		JCheckBox chckbxNewCheckBox_2 = new JCheckBox("Queijo");
		chckbxNewCheckBox_2.setFont(new Font("Viner Hand ITC", Font.BOLD | Font.ITALIC, 11));
		chckbxNewCheckBox_2.setBounds(305, 151, 97, 23);
		contentPane.add(chckbxNewCheckBox_2);
		
		JLabel lblAdicionar = new JLabel("Borda recheada:");
		lblAdicionar.setFont(new Font("Vivaldi", Font.BOLD, 17));
		lblAdicionar.setBounds(305, 75, 119, 26);
		contentPane.add(lblAdicionar);
		
		JButton btnNewButton = new JButton("Finalizar");
		btnNewButton.setIcon(new ImageIcon("C:\\Users\\visit0051\\eclipse-workspace\\NicolasS.ADSn\\src\\aula011\\newcheck.png"));
		btnNewButton.setFont(new Font("Viner Hand ITC", Font.BOLD | Font.ITALIC, 13));
		btnNewButton.setBounds(271, 208, 132, 23);
		contentPane.add(btnNewButton);

	}
}
