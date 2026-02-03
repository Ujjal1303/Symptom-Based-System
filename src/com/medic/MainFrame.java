package com.medic;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.swing.JList;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.ListSelectionModel;
import javax.swing.JTable;
import java.awt.Color;
import org.eclipse.wb.swing.FocusTraversalOnArray;

//Class to store patient information
class Patient {
 String gender;
 int age;
 List<String> symptoms;

 public Patient(String gender, int age, List<String> symptoms) {
     this.gender = gender;
     this.age = age;
     this.symptoms = symptoms;
 }
}

//Class to handle diagnosis logic
class DiagnosisEngine {
 private HashMap<String, List<String>> symptomToIllnessMap;
 private HashMap<String, List<String>> illnessToTestMap;
 private HashMap<String, List<String>> illnessToMedicationsMap;

 public DiagnosisEngine() {
     symptomToIllnessMap = new HashMap<>();
     illnessToTestMap = new HashMap<>();
     illnessToMedicationsMap = new HashMap<>();

     // Map symptoms to potential illnesses
     symptomToIllnessMap.put("headache", List.of("Dengue", "COVID-19", "Tuberculosis", "Migraine"));
     symptomToIllnessMap.put("muscle aches", List.of("Dengue", "COVID-19", "Rheumatoid Arthritis"));
     symptomToIllnessMap.put("nausea", List.of("Dengue", "COVID-19", "Migraine"));
     symptomToIllnessMap.put("vomiting", List.of("Dengue", "Tuberculosis", "Migraine"));
     symptomToIllnessMap.put("rash", List.of("Dengue", "Tuberculosis"));
     symptomToIllnessMap.put("fever", List.of("Dengue", "COVID-19", "Tuberculosis", "Rheumatoid Arthritis"));
     symptomToIllnessMap.put("sore throat", List.of("COVID-19", "Tuberculosis"));
     symptomToIllnessMap.put("cough", List.of("COVID-19", "Tuberculosis", "Asthma"));
     symptomToIllnessMap.put("shortness of breath", List.of("COVID-19", "Tuberculosis", "Asthma"));
     symptomToIllnessMap.put("chest pain", List.of("COVID-19", "Tuberculosis", "Asthma"));
     symptomToIllnessMap.put("chills", List.of("Tuberculosis"));
     symptomToIllnessMap.put("appetite loss", List.of("COVID-19", "Tuberculosis"));
     symptomToIllnessMap.put("fatigue", List.of("COVID-19", "Rheumatoid Arthritis", "Asthma"));
     symptomToIllnessMap.put("abdominal pain", List.of("COVID-19"));
     symptomToIllnessMap.put("joint pain", List.of("Rheumatoid Arthritis"));
     symptomToIllnessMap.put("joint swelling", List.of("Rheumatoid Arthritis"));
     symptomToIllnessMap.put("joint stiffness", List.of("Rheumatoid Arthritis"));
     symptomToIllnessMap.put("reduced mobility", List.of("Rheumatoid Arthritis"));
     symptomToIllnessMap.put("wheezing", List.of("Asthma"));
     symptomToIllnessMap.put("poor sleep", List.of("Asthma"));
     symptomToIllnessMap.put("numbness or tingling", List.of("Rheumatoid Arthritis"));
     symptomToIllnessMap.put("vision problems", List.of("Migraine"));

     // Map illnesses to recommended tests
     illnessToTestMap.put("Dengue", List.of("Dengue NS1 Antigen Test", "CBC"));
     illnessToTestMap.put("COVID-19", List.of("COVID-19 Test", "Chest X-ray"));
     illnessToTestMap.put("Tuberculosis", List.of("Tuberculin Skin Test", "Chest X-ray"));
     illnessToTestMap.put("Rheumatoid Arthritis", List.of("Rheumatoid Factor (RF) Test", "Anti-CCP Test"));
     illnessToTestMap.put("Asthma", List.of("Spirometry", "Peak Flow Test"));
     illnessToTestMap.put("Migraine", List.of("Neurological Exam", "MRI or CT Scan"));

     // Map illnesses to medications
     illnessToMedicationsMap.put("Dengue", List.of("Dengvaxia", "Paracetamol", "Hetastarch"));
     illnessToMedicationsMap.put("COVID-19", List.of("Antiviral drugs", "Steroids"));
     illnessToMedicationsMap.put("Tuberculosis", List.of("Isoniazid", "Rifampin"));
     illnessToMedicationsMap.put("Rheumatoid Arthritis", List.of("Methotrexate", "Biologics"));
     illnessToMedicationsMap.put("Asthma", List.of("Albuterol", "Steroids"));
     illnessToMedicationsMap.put("Migraine", List.of("Sumatriptan", "Pain relievers"));
 }

 public Set<String> diagnose(Patient patient) {
     Set<String> possibleIllnesses = new HashSet<>();

     for (String symptom : patient.symptoms) {
         if (symptomToIllnessMap.containsKey(symptom)) {
             possibleIllnesses.addAll(symptomToIllnessMap.get(symptom));
         }
     }

     return possibleIllnesses;
 }

 public List<String> getTestsForIllness(String illness) {
     return illnessToTestMap.getOrDefault(illness, List.of("No specific test available"));
 }

 public List<String> getMedicationsForIllness(String illness) {
     return illnessToMedicationsMap.getOrDefault(illness, List.of("No specific medication available"));
 }
}

public class MainFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private String sgender, sheadache, sfever, sjoint, sfatigue, scough, sbreath, schest, snausea, svomit;
	private int iage;

	/**
	 * Launch the application.
	 */
	
	/**
	 * Create the frame.
	 */
	public MainFrame() {
		setTitle("Medical Assistant");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1370, 754);
		contentPane = new JPanel();
		contentPane.setForeground(new Color(192, 192, 192));
		contentPane.setBackground(new Color(128, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		DiagnosisEngine diagnosisEngine = new DiagnosisEngine();
		
		JLabel lblDoYouHave = new JLabel("Do you have headache");
		lblDoYouHave.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblDoYouHave.setBounds(58, 146, 218, 22);
		contentPane.add(lblDoYouHave);
		
		JLabel lblDoYouHave_2 = new JLabel("Do you have fever");
		lblDoYouHave_2.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblDoYouHave_2.setBounds(58, 179, 218, 22);
		contentPane.add(lblDoYouHave_2);
		
		JLabel lblDoYouHave_3 = new JLabel("Do you have joint pain");
		lblDoYouHave_3.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblDoYouHave_3.setBounds(58, 212, 218, 22);
		contentPane.add(lblDoYouHave_3);
		
		JLabel lblDoYouHave_3_1 = new JLabel("Do you have fatigue");
		lblDoYouHave_3_1.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblDoYouHave_3_1.setBounds(58, 245, 218, 22);
		contentPane.add(lblDoYouHave_3_1);
		
		JLabel lblDoYouHave_3_2 = new JLabel("Do you have cough");
		lblDoYouHave_3_2.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblDoYouHave_3_2.setBounds(58, 278, 218, 22);
		contentPane.add(lblDoYouHave_3_2);
		
		JLabel lblDoYouHave_3_3 = new JLabel("Do you have difficulty breathing");
		lblDoYouHave_3_3.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblDoYouHave_3_3.setBounds(58, 311, 218, 22);
		contentPane.add(lblDoYouHave_3_3);
		
		JLabel lblDoYouHave_3_3_1 = new JLabel("Do you have chest pain");
		lblDoYouHave_3_3_1.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblDoYouHave_3_3_1.setBounds(58, 344, 218, 22);
		contentPane.add(lblDoYouHave_3_3_1);
		
		JLabel lblDoYouHave_3_3_2 = new JLabel("Do you have nausea");
		lblDoYouHave_3_3_2.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblDoYouHave_3_3_2.setBounds(58, 377, 218, 22);
		contentPane.add(lblDoYouHave_3_3_2);
		
		JLabel lblDoYouHave_3_3_3 = new JLabel("Do you have vomitting");
		lblDoYouHave_3_3_3.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblDoYouHave_3_3_3.setBounds(58, 410, 218, 22);
		contentPane.add(lblDoYouHave_3_3_3);
		
		String[] lgen = {"Male", "Female"};
		
		String[] check = {"Yes", "No"};
		
		JComboBox headache = new JComboBox(check);
		headache.setBackground(new Color(0, 255, 64));
		headache.setBounds(286, 148, 56, 22);
		contentPane.add(headache);
		
		JComboBox fever = new JComboBox(check);
		fever.setBounds(286, 181, 56, 22);
		contentPane.add(fever);
		
		JComboBox joint = new JComboBox(check);
		joint.setBackground(new Color(128, 255, 0));
		joint.setBounds(286, 214, 56, 22);
		contentPane.add(joint);
		
		JComboBox fatigue = new JComboBox(check);
		fatigue.setBounds(286, 247, 56, 22);
		contentPane.add(fatigue);
		
		JComboBox cough = new JComboBox(check);
		cough.setBounds(286, 280, 56, 22);
		contentPane.add(cough);
		
		JComboBox breath = new JComboBox(check);
		breath.setBounds(286, 313, 56, 22);
		contentPane.add(breath);
		
		JComboBox chest = new JComboBox(check);
		chest.setBounds(286, 346, 56, 22);
		contentPane.add(chest);
		
		JComboBox nausea = new JComboBox(check);
		nausea.setBounds(286, 379, 56, 22);
		contentPane.add(nausea);
		
		JComboBox vomit = new JComboBox(check);
		vomit.setBounds(286, 412, 56, 22);
		contentPane.add(vomit);
		
		List<String> symptoms = new ArrayList<>();

        DefaultListModel dm = new DefaultListModel();
        DefaultListModel dm1 = new DefaultListModel();
        DefaultListModel dm2 = new DefaultListModel();


        JList output = new JList();
		output.setSelectionMode(ListSelectionModel.SINGLE_INTERVAL_SELECTION);
		output.setBounds(624, 107, 354, 248);
		contentPane.add(output);
		
		JList output_1 = new JList();
		output_1.setSelectionMode(ListSelectionModel.SINGLE_INTERVAL_SELECTION);
		output_1.setBounds(975, 107, 354, 248);
		contentPane.add(output_1);

		JList output_2 = new JList();
		output_2.setSelectionMode(ListSelectionModel.SINGLE_INTERVAL_SELECTION);
		output_2.setBounds(800, 415, 354, 248);
		contentPane.add(output_2);
		
		JButton submit = new JButton("Submit");
		submit.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				
				sheadache = (String) headache.getItemAt(headache.getSelectedIndex());
				if(sheadache.equals("Yes"))
					symptoms.add("headache");
				sfever = (String) fever.getItemAt(fever.getSelectedIndex());
				if(sfever.equals("Yes"))
					symptoms.add("fever");
				sjoint = (String) joint.getItemAt(joint.getSelectedIndex());
				if(sjoint.equals("Yes"))
					symptoms.add("joint pain");
				sfatigue = (String) fatigue.getItemAt(fatigue.getSelectedIndex());
				if(sfatigue.equals("Yes"))
					symptoms.add("fatigue");
				scough = (String) cough.getItemAt(cough.getSelectedIndex());
				if(scough.equals("Yes"))
					symptoms.add("cough");
				sbreath = (String) breath.getItemAt(breath.getSelectedIndex());
				if(sbreath.equals("Yes"))
					symptoms.add("shortness of breath");
				schest = (String) chest.getItemAt(chest.getSelectedIndex());
				if(schest.equals("Yes"))
					symptoms.add("chest pain");
				snausea = (String) nausea.getItemAt(nausea.getSelectedIndex());
				if(sheadache.equals("Yes"))
					symptoms.add("nausea");
				svomit = (String) vomit.getItemAt(vomit.getSelectedIndex());
				if(sheadache.equals("Yes"))
					symptoms.add("vomitting");
				
				Patient patient = new Patient(sgender, iage, symptoms);
				
		        Set<String> possibleIllnesses = diagnosisEngine.diagnose(patient);
		        
		        String ill;
		        int i=0;
		        
		        
		        if (possibleIllnesses.isEmpty()) {
		            System.out.println("No specific diagnoses found based on the symptoms provided.");
		        } else {
		            //System.out.println("\nBased on your symptoms, please conduct the following tests and report back:");
		            for (String illness : possibleIllnesses) {
		                //System.out.println("- " + illness + ": Recommended Tests - " + String.join(", ", diagnosisEngine.getTestsForIllness(illness)));
		            	dm.addElement(illness);
		            	dm1.addElement(diagnosisEngine.getTestsForIllness(illness));
		            }
		        }
		        output.setModel(dm);
		        output_1.setModel(dm1);
			}
			
		});
		
		output.addListSelectionListener(new ListSelectionListener() {

			@Override
			public void valueChanged(ListSelectionEvent e) {
				// TODO Auto-generated method stub
				dm2.clear();
				String test = (String) output.getSelectedValue();
				for (String medication : diagnosisEngine.getMedicationsForIllness(test)) {
                    dm2.addElement(medication);
                }
				output_2.setModel(dm2);
			}
			
		});
		
		submit.setBounds(165, 480, 111, 40);
		contentPane.add(submit);
		
		JLabel lblNewLabel_2 = new JLabel("Possible Illness");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_2.setBounds(628, 57, 162, 40);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_2_1 = new JLabel("Recomended Tests");
		lblNewLabel_2_1.setForeground(new Color(0, 0, 0));
		lblNewLabel_2_1.setFont(lblNewLabel_2_1.getFont().deriveFont(lblNewLabel_2_1.getFont().getSize() + 9f));
		lblNewLabel_2_1.setBounds(985, 68, 190, 28);
		contentPane.add(lblNewLabel_2_1);
		
		JLabel lblNewLabel_2_1_1 = new JLabel("Recomended Medications");
		lblNewLabel_2_1_1.setBackground(new Color(192, 192, 192));
		lblNewLabel_2_1_1.setFont(new Font("Tahoma", Font.PLAIN, 19));
		lblNewLabel_2_1_1.setBounds(806, 377, 240, 27);
		contentPane.add(lblNewLabel_2_1_1);
		contentPane.setFocusTraversalPolicy(new FocusTraversalOnArray(new Component[]{lblDoYouHave, lblDoYouHave_2, lblNewLabel_2_1_1, lblDoYouHave_3, lblDoYouHave_3_1, lblDoYouHave_3_2, lblDoYouHave_3_3, lblDoYouHave_3_3_1, lblDoYouHave_3_3_2, lblDoYouHave_3_3_3, headache, fever, joint, fatigue, cough, breath, chest, nausea, vomit, output, output_1, output_2, submit, lblNewLabel_2, lblNewLabel_2_1}));
	
	}
}
