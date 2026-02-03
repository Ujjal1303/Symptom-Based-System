package com.medic;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.FlowLayout;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import java.awt.Color;

public class HomeFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtName_1;
	private JTextField txtAge_1;
	private JTextField txtWeight_2;
	private JTextField txtHeight_1;
	private JTextField txtAddress;
	static String name, age, weight, height, address;
	static int gender, blood;

	/**
	 * Launch the application.
	 */
	static void readData() {
		Connection c = Queris.con();
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "SELECT * FROM users";
		try {
			ps = c.prepareStatement(sql);
			rs = ps.executeQuery();
			while(rs.next())
			{
				name = rs.getString("name");
				gender = rs.getInt("gender");
				age = rs.getString("age");
				blood = rs.getInt("blood");
				weight = rs.getString("weight");
				height = rs.getString("height");
				address = rs.getString("address");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			try {
				rs.close();
				ps.close();
				c.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
	}
	
	static void updateData() {
		Connection c = Queris.con();
		PreparedStatement ps = null;
		ResultSet rs = null;
		String sql = "UPDATE users set name = ?, gender = ?, age = ?, blood = ?, weight = ?, height = ?, address = ? WHERE id = 1 ";
		try {
			ps = c.prepareStatement(sql);
			ps.setString(1, name);
			ps.setInt(2, gender);
			ps.setString(3, age);
			ps.setInt(4, blood);
			ps.setString(5, weight);
			ps.setString(6, height);
			ps.setString(7, address);
			ps.execute();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					readData();
					HomeFrame frame = new HomeFrame();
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
	public HomeFrame() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1006, 805);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(80, 168, 175));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton diagnosis = new JButton("Diagnosis");
		diagnosis.setForeground(new Color(255, 0, 0));
		diagnosis.setFont(new Font("Tahoma", Font.PLAIN, 15));
		diagnosis.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dFrame();
				MainFrame mf = new MainFrame();
				mf.setVisible(true);
			}
		});
		diagnosis.setBounds(536, 482, 121, 48);
		contentPane.add(diagnosis);
		
		txtName_1 = new JTextField();
		txtName_1.setText(name);
		txtName_1.setBounds(525, 104, 237, 33);
		contentPane.add(txtName_1);
		txtName_1.setColumns(10);
		
		txtAge_1 = new JTextField();
		txtAge_1.setText(age);
		txtAge_1.setColumns(10);
		txtAge_1.setBounds(525, 188, 237, 33);
		contentPane.add(txtAge_1);
		
		txtWeight_2 = new JTextField();
		txtWeight_2.setText(weight);
		txtWeight_2.setColumns(10);
		txtWeight_2.setBounds(525, 276, 237, 33);
		contentPane.add(txtWeight_2);
		
		txtHeight_1 = new JTextField();
		txtHeight_1.setText(height);
		txtHeight_1.setColumns(10);
		txtHeight_1.setBounds(525, 320, 237, 33);
		contentPane.add(txtHeight_1);
		
		txtAddress = new JTextField();
		txtAddress.setText(address);
		txtAddress.setColumns(10);
		txtAddress.setBounds(525, 364, 237, 33);
		contentPane.add(txtAddress);
		
		String[] lgen = {"Male", "Female"};
		
		JComboBox comboBox = new JComboBox(lgen);
		comboBox.setSelectedIndex(gender);
		comboBox.setBounds(525, 145, 237, 33);
		contentPane.add(comboBox);
		
		String[] lblood = {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};
		
		JComboBox comboBox_1 = new JComboBox(lblood);
		comboBox_1.setSelectedIndex(blood);
		comboBox_1.setBounds(525, 232, 237, 33);
		contentPane.add(comboBox_1);
		
		JLabel lblNewLabel = new JLabel("Name");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblNewLabel.setBounds(290, 104, 225, 33);
		contentPane.add(lblNewLabel);
		
		JLabel lblGender = new JLabel("Gender");
		lblGender.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblGender.setBounds(290, 145, 225, 33);
		contentPane.add(lblGender);
		
		JLabel lblAge = new JLabel("Age");
		lblAge.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblAge.setBounds(290, 188, 225, 33);
		contentPane.add(lblAge);
		
		JLabel lblBloodType = new JLabel("Blood Type");
		lblBloodType.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblBloodType.setBounds(290, 232, 225, 33);
		contentPane.add(lblBloodType);
		
		JLabel lblWeight = new JLabel("Weight");
		lblWeight.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblWeight.setBounds(290, 276, 225, 33);
		contentPane.add(lblWeight);
		
		JLabel lblHeight = new JLabel("Height");
		lblHeight.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblHeight.setBounds(290, 320, 225, 33);
		contentPane.add(lblHeight);
		
		JLabel lblAddress = new JLabel("Address");
		lblAddress.setBackground(new Color(255, 0, 255));
		lblAddress.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblAddress.setBounds(290, 364, 225, 33);
		contentPane.add(lblAddress);
		
		JButton btnUpdate = new JButton("Update");
		btnUpdate.setForeground(new Color(255, 0, 0));
		btnUpdate.setBackground(new Color(169, 217, 168));
		btnUpdate.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnUpdate.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				name = txtName_1.getText();
				age = txtAge_1.getText();
				weight = txtWeight_2.getText();
				height = txtHeight_1.getText();
				address = txtAddress.getText();
				gender = comboBox.getSelectedIndex();
				blood = comboBox_1.getSelectedIndex();
				updateData();
				readData();
			}
		});
		btnUpdate.setBounds(402, 482, 101, 48);
		contentPane.add(btnUpdate);
	}
	
	void dFrame() {
		this.dispose();
	}
}
