import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.io.IOException;
import java.sql.*;

import javax.swing.table.*;

import javax.imageio.ImageIO;
import java.io.File;
import javax.swing.border.*;


public class HostelManagementSystem extends JFrame implements ActionListener {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private ImageIcon loginBackgroundImage;
    private ImageIcon loginBackgroundImage2;

    private JFrame mainAppFrame;
    private JPanel rightPanel;
    private CardLayout cardLayout;
    private JPanel addRoomPanel;
    private JPanel deleteRoomPanel;
    private JPanel deleteStudentPanel;
    private JPanel newStudentPanel;
    private JPanel studentFeesPanel;
    private JPanel allStudentsPanel;
    private JPanel allRoomsPanel;
    private JPanel newEmployeePanel;
    private JPanel deleteEmployeePanel;
    private JTextArea studentInfoTextArea;
    private JPanel blankPanel ;
    private JButton exitButton;

    private JPanel leavedStudentsPanel;
	private JTextArea leavedStudentInfoTextArea;

	private JPanel leavedEmployeesPanel;
	private JTextArea leavedEmployeeInfoTextArea;

    private JCheckBox showPasswordCheckBox;
    private char ch;



     //For Database Connectivity
    Connection con;
	Statement st;
	ResultSet rs;
	PreparedStatement pst;
	String sql;


    HostelManagementSystem() {


        setTitle("Hostel Management System");
        setSize(1200, 800);
        setResizable(false);
        setLocation(500,150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        ImageIcon icon2 = new ImageIcon("images/hostel5.png");
        setIconImage(icon2.getImage());
        setVisible(false);

        try {
            loginBackgroundImage = new ImageIcon(ImageIO.read(new File("images/backgroundn.jpg")));
        	    } catch (IOException e) {
            	e.printStackTrace();
        	}

        setContentPane(new JLabel(loginBackgroundImage));

        setLayout(null);
        JLabel headlabel=new JLabel("Hostel Management");
        headlabel.setBounds(430, 100, 1020, 40);
        add(headlabel);
        headlabel.setFont(new Font("Cambria Math",Font.ITALIC,50));
        headlabel.setForeground(Color.WHITE);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setForeground(Color.WHITE);
        usernameLabel.setBounds(430, 240, 120, 25);
        usernameLabel.setFont(new Font("Times New Roman",Font.BOLD,24));
        add(usernameLabel);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setForeground(Color.WHITE);
        passwordLabel.setBounds(430,290, 120, 25);
        passwordLabel.setFont(new Font("Times New Roman",Font.BOLD,24));
        add(passwordLabel);

        usernameField = new JTextField();
        usernameField.setBounds(580, 240, 200, 25);
        add(usernameField);

        passwordField = new JPasswordField();
        passwordField.setBounds(580, 290, 200, 25);
        add(passwordField);
        showPasswordCheckBox = new JCheckBox("Show Password");
		        showPasswordCheckBox.setForeground(Color.WHITE);
		        showPasswordCheckBox.setBounds(590, 330, 150, 25);
		        showPasswordCheckBox.setBackground(Color.BLACK);
		        showPasswordCheckBox.setFont(new Font("Times New Roman",Font.BOLD,18));

		        ch= passwordField.getEchoChar();

		       showPasswordCheckBox.addItemListener(new ItemListener() {

		            public void itemStateChanged(ItemEvent e) {
		                int state = e.getStateChange();
		                if (state == ItemEvent.SELECTED) {
		                    passwordField.setEchoChar((char) 0);
		                } else {
		                    passwordField.setEchoChar(ch);
		                }
		            }
		        });
		      add(showPasswordCheckBox);

		exitButton=new JButton(new ImageIcon("images/Exit.png"));
		exitButton.setBounds(1100, 20, 60, 30);
		exitButton.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        dispose();
		    }
		});

        loginButton = new JButton("Login");
        Dimension buttonSize2 = new Dimension(200,loginButton.getPreferredSize().height);
        loginButton.setPreferredSize(buttonSize2);
        loginButton = new JButton(new ImageIcon("images/loginb.png"));
        loginButton.setBounds(530, 380, 180, 50);
        loginButton.setFont(new Font("Times New Roman",Font.BOLD,18));

        add(loginButton);
        add(exitButton);
        loginButton.addActionListener(this);

        //  panel for displaying all living students
        allStudentsPanel = new JPanel(new BorderLayout());
        studentInfoTextArea = new JTextArea();
        studentInfoTextArea.setBackground(new Color(213, 226, 248));
        studentInfoTextArea.setEditable(false); // Make it read-only
        JScrollPane scrollPane = new JScrollPane(studentInfoTextArea);
        allStudentsPanel.add(scrollPane, BorderLayout.CENTER);

       // panel for displaying all leaved students
	   leavedStudentsPanel = new JPanel(new BorderLayout());
	   leavedStudentInfoTextArea = new JTextArea();
	   leavedStudentInfoTextArea.setBackground(new Color(213, 226, 248));
	   leavedStudentInfoTextArea.setEditable(false); // Make it read-only
	   JScrollPane leavedScrollPane = new JScrollPane(leavedStudentInfoTextArea);
	   leavedStudentsPanel.add(leavedScrollPane, BorderLayout.CENTER);

		//  panel for displaying all leaved employees
		leavedEmployeesPanel = new JPanel(new BorderLayout());
		leavedEmployeeInfoTextArea = new JTextArea();
		leavedEmployeeInfoTextArea.setEditable(false); // Make it read-only
		JScrollPane leavedEmployeeScrollPane = new JScrollPane(leavedEmployeeInfoTextArea);
		leavedEmployeesPanel.add(leavedEmployeeScrollPane, BorderLayout.CENTER);

 		// panel for displaying all living students
        allRoomsPanel = new JPanel(new BorderLayout());


        	try{
					Class.forName("com.mysql.cj.jdbc.Driver");
					System.out.println("Driver is Loaded");
					con=DriverManager.getConnection("jdbc:mysql://localhost:3306/java","root","1234");
					System.out.println("Connection is created");
				}
					catch(Exception e2)
						{
								System.out.println("Error="+e2);
							}

    				}

   				 public void actionPerformed(ActionEvent e) {
        				String username = usernameField.getText();
        				char[] password = passwordField.getPassword();

        			if (username.equals("admin") && new String(password).equals("admin")) {

            			JOptionPane.showMessageDialog(this, "Login Successful!");
            			blankPanel = new JPanel();

            			mainAppFrame = new JFrame("Hostel Management System");
            			mainAppFrame.setSize(1200, 800);
            			mainAppFrame.setLocation(400,150);
            mainAppFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            mainAppFrame.setResizable(false);
            ImageIcon icon2 = new ImageIcon("images/hostel5.png");


           mainAppFrame.setIconImage(icon2.getImage());


            JPanel mainPanel = new JPanel(new BorderLayout());

            JPanel leftPanel = new JPanel();
            leftPanel.setLayout(new GridBagLayout());



            GridBagConstraints gbc = new GridBagConstraints();
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.insets = new Insets(5, 5, 5, 5);

            String[] buttonNames = {
                "Add a Room",
                "Delete a Room",
                "All Rooms",
                "New Student",
                "Delete Student",
                "Student Fees",
                "All Student Living",
                "Leaved Students",
                "New Employee",
                "Delete Employee",
                "All Employee Working",
                "Leaved Employees",
                "Exit"
            };


            for (String buttonName : buttonNames) {
                JButton button = new JButton(buttonName);
                ImageIcon icon = new ImageIcon("images/"+buttonName+".png");
                button.setIcon(icon);
                Dimension buttonSize = new Dimension(206, button.getPreferredSize().height);
                button.setPreferredSize(buttonSize);

                button.setToolTipText("Button for " + buttonName);
                leftPanel.add(button, gbc);
                gbc.gridy++;


                //  right Panel
                 rightPanel = new JPanel();
				 cardLayout = new CardLayout();
                 rightPanel.setLayout(cardLayout);
                cardLayout.show(rightPanel, "blankPanel");
                rightPanel.add(blankPanel, "blankPanel");
                try {
				            loginBackgroundImage2 = new ImageIcon(ImageIO.read(new File("images/background.jpg")));
				        } catch (IOException e2) {
				            e2.printStackTrace();
				        }
				        JLabel backgroundLabel2 = new JLabel();
						backgroundLabel2.setIcon(new ImageIcon("images/background2.jpg"));

						blankPanel.setLayout(new FlowLayout());
						blankPanel.add(backgroundLabel2, BorderLayout.CENTER);

						blankPanel = new JPanel();
						blankPanel.setLayout(new BorderLayout());









        //setContentPane(new JLabel(loginBackgroundImage2));


                button.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {

                        if (buttonName.equals("Add a Room")) {
                            cardLayout.show(rightPanel, "addRoomPanel");


                        } else if (buttonName.equals("Delete a Room")) {


                            cardLayout.show(rightPanel, "deleteRoomPanel");

                        } else if (buttonName.equals("New Student")) {
                            cardLayout.show(rightPanel, "newStudentPanel");
                        } else if (buttonName.equals("Delete Student")) {
                            cardLayout.show(rightPanel, "deleteStudentPanel");
                        } else if (buttonName.equals("Student Fees")) {
                            cardLayout.show(rightPanel, "studentFeesPanel");
                        } else if (buttonName.equals("All Student Living")) {
                            showAllLivingStudents();
						}
						else if (buttonName.equals("Leaved Students")) {
						    showLeavedStudents();

                        } else if (buttonName.equals("All Employee Working")) {
                            showAllEmployees();
                        }else if (buttonName.equals("New Employee")) {
                            cardLayout.show(rightPanel, "newEmployeePanel");
                        } else if (buttonName.equals("Delete Employee")) {
                            cardLayout.show(rightPanel, "deleteEmployeePanel");

                            } else if (buttonName.equals("All Rooms")) {
                            showAvailableRooms();
                        }
                        else if (buttonName.equals("Leaved Employees")) {
						    showLeavedEmployees();
						     }
							                        else if (buttonName.equals("Exit")) {

														mainAppFrame.dispose();
														dispose();


									}else{

										 cardLayout.show(rightPanel, "blankPanel");

										}
                    }

                });
            }

            leftPanel.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.RAISED));
            leftPanel.setBackground(new Color(133, 71, 249));

            mainPanel.add(leftPanel, BorderLayout.WEST);



            addRoomPanel = createRoomPanel("Add New Room", "Room Number:", "Available:");
            deleteRoomPanel = deleteRoomPanel("Delete Room", "Room Number:", "Delete:");
            deleteStudentPanel = createDeleteStudentPanel("Delete Student", "Student Name:","Mobile Number:", "Date of Leaving (yyyy-mm-dd):");
            newStudentPanel = createStudentPanel("New Student", "Mobile Number:", "Name:", "Father Name:", "Mother Name:", "Email:", "Permanent Address:", "College Name:", "Aadhar Number:", "Room Number:");
            studentFeesPanel = createStudentFeesPanel("Student Fees", "Name:", "Mobile Number:", "Email:", "Room Number:", "Date:", "Amount:");
            newEmployeePanel = createEmployeePanel("New Employee", "Employee Name:", "Email:", "Mobile Number:", "Age:", "Aadhar Card Number:", "Designation:", "Date of Joining:");
            deleteEmployeePanel = createDeleteEmployeePanel("Delete Employee", "Employee Name:",  "Email:","Mobile Number:", "Age:","Aadhar Card Number:", "Designation:", "Date of Leaving:");


            rightPanel.add(addRoomPanel, "addRoomPanel");
            rightPanel.add(deleteRoomPanel, "deleteRoomPanel");
            rightPanel.add(newStudentPanel, "newStudentPanel");
            rightPanel.add(deleteStudentPanel, "deleteStudentPanel");
            rightPanel.add(studentFeesPanel, "studentFeesPanel");
            rightPanel.add(allStudentsPanel, "allStudentsPanel");
            rightPanel.add(allRoomsPanel, "allRoomsPanel");
            rightPanel.add(newEmployeePanel, "newEmployeePanel");
            rightPanel.add(deleteEmployeePanel, "deleteEmployeePanel");
            rightPanel.add(leavedStudentsPanel, "leavedStudentsPanel");
            rightPanel.add(leavedEmployeesPanel, "leavedEmployeesPanel");


            mainPanel.add(rightPanel, BorderLayout.CENTER);

            mainAppFrame.add(mainPanel);

            setVisible(false);

            mainAppFrame.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Login Failed. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
        }

        passwordField.setText("");


    }

    private JPanel createEmployeePanel(String title, String... labelNames) {
        JPanel panel = new JPanel(new BorderLayout());


        JPanel innerPanel = new JPanel(new GridLayout(0, 2, 30, 30));
        innerPanel.setBackground(new Color(213, 226, 248));

        innerPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK), title));

        JTextField[] textFields = new JTextField[labelNames.length];

        for (int i = 0; i < labelNames.length; i++) {
            JLabel label = new JLabel(labelNames[i]);
            label.setFont(new Font("Times New Roman",Font.BOLD,20));
            textFields[i] = new JTextField();
            textFields[i].setFont(new Font("Times New Roman",Font.BOLD,18));
            innerPanel.add(label);
            innerPanel.add(textFields[i]);
        }

        JButton saveButton = new JButton("Save");
         saveButton.setFont(new Font("Times New Roman",Font.BOLD,24));
		 saveButton.setBackground(new Color(92, 255, 61));
	     saveButton.setForeground(Color.WHITE);
        saveButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
			try{
												String mob,name,age,email,des,date,aadhar;

													name= textFields[0].getText();
												    email= textFields[1].getText();
													 mob= textFields[2].getText();
													 age= textFields[3].getText();
													 aadhar= textFields[4].getText();
													 des= textFields[5].getText();
													date= textFields[6].getText();

							 String sql ="insert into emp values(?,?,?,?,?,?,?)";
							 										 pst=con.prepareStatement(sql);
							 										 pst.setString(1,name);
													                 pst.setString(2,email);
													                 pst.setString(3,mob);
													                 pst.setString(4,age);
													                 pst.setString(5,aadhar);
													                 pst.setString(6,des);
													                 pst.setString(7,date);


													                 	int i=pst.executeUpdate();
															if(i==1)
																	{

																	 	JOptionPane.showMessageDialog(null,"Record is save","save",JOptionPane.INFORMATION_MESSAGE);
																	 	textFields[0].setText("");
																	 	textFields[1].setText("");
																	 	textFields[2].setText("");
																	 	textFields[3].setText("");
																	 	textFields[4].setText("");
																	 	textFields[5].setText("");
																        textFields[6].setText("");
																	 	textFields[7].setText("");
																	 	textFields[8].setText("");
																																														 											   textFields[5].setText("");


																	}
																	 	else{
																	 		JOptionPane.showMessageDialog(null,"Record is not save","save",JOptionPane.ERROR_MESSAGE);
									}


								}
							catch(Exception e7){
								System.out.println("Error7="+e7);
								}



                     }
                });

                innerPanel.add(new JLabel());
                innerPanel.add(saveButton);

                panel.add(innerPanel, BorderLayout.CENTER);

                return panel;
            }

    private JPanel createDeleteEmployeePanel(String title, String... labelNames) {
        JPanel panel = new JPanel(new BorderLayout());
        JPanel innerPanel = new JPanel(new GridLayout(0, 1, 10, 10));
        innerPanel.setBackground(new Color(213, 226, 248));

        innerPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK), title));

        JTextField[] textFields = new JTextField[labelNames.length];

        for (int i = 0; i < labelNames.length; i++) {
            JLabel label = new JLabel(labelNames[i]);
            label.setFont(new Font("Times New Roman",Font.BOLD,20));
            textFields[i] = new JTextField();
            textFields[i].setFont(new Font("Times New Roman",Font.BOLD,18));
            innerPanel.add(label);
            innerPanel.add(textFields[i]);
        }

        JButton deleteButton = new JButton("Delete");
         deleteButton.setBackground(new Color(231, 62, 51));
		 deleteButton.setForeground(Color.WHITE);
         deleteButton.setFont(new Font("Times New Roman",Font.BOLD,24));
        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
				String mob,name,age,email,des,date,aadhar;
					name= textFields[0].getText();
					email= textFields[1].getText();
					mob= textFields[2].getText();
					age= textFields[3].getText();
					aadhar= textFields[4].getText();
					des= textFields[5].getText();
	                date= textFields[6].getText();
                try
                {

		             sql = "DELETE FROM emp WHERE mob = '" + mob+ "' AND name = '" + name + "';";

		             st=con.createStatement();
		             int i=st.executeUpdate(sql);
		             if(i==1)
		             {
	             System.out.println("Data is deleted successfully");
	             JOptionPane.showMessageDialog(null,"Record is deleted","delete",JOptionPane.INFORMATION_MESSAGE);
					textFields[0].setText("");
					textFields[1].setText("");
					textFields[2].setText("");
					textFields[3].setText("");
					textFields[4].setText("");
					textFields[5].setText("");


										 String sql ="insert into lemployee values(?,?,?,?,?,?,?)";
										 	pst=con.prepareStatement(sql);

										 	pst.setString(1,name);
										 	pst.setString(2,name);
										 	pst.setString(3,mob);
											pst.setString(4,age);
											pst.setString(5,aadhar);
											pst.setString(6,des);
											pst.setString(7,date);



											 i=pst.executeUpdate();

																			if(i==1)
																			{


																				textFields[0].setText("");
																					textFields[1].setText("");
																					textFields[2].setText("");
																					textFields[3].setText("");
																					textFields[4].setText("");
																					textFields[5].setText("");
																					textFields[6].setText("");
																					textFields[7].setText("");

																				}
																				else{
								}
					}
					else{
					JOptionPane.showMessageDialog(null,"Record is not deleted","delete",JOptionPane.ERROR_MESSAGE);
						}
                }

                catch(Exception e8 ){
					System.out.println("Error="+e8);
					}


                }
         });

                innerPanel.add(new JLabel());
                innerPanel.add(deleteButton);

                panel.add(innerPanel, BorderLayout.CENTER);

                return panel;
            }




            private void showAllLivingStudents() {

                 DefaultTableModel model = new DefaultTableModel();


                        model.addColumn("Mobile Number");
                        model.addColumn("Name");
                        model.addColumn("Father's Name");
                        model.addColumn("Mother's Name");
                        model.addColumn("Email");
                        model.addColumn("Address");
                        model.addColumn("College");
                        model.addColumn("Aadhar");
                        model.addColumn("Room Number");


                        try {
                            Statement st = con.createStatement();
                            String sql = "SELECT * FROM student";
                            ResultSet rs = st.executeQuery(sql);

                            while (rs.next()) {

                             model.addRow(new Object[]{
                                    rs.getString("mob"),
                                    rs.getString("name"),
                                    rs.getString("fname"),
                                    rs.getString("mname"),
                                    rs.getString("email"),
                                    rs.getString("address"),
                                    rs.getString("colg"),
                                    rs.getString("aadhar"),
                                    rs.getString("rnum")
                                });
                            }


                                JTable studentTable = new JTable(model);
                                studentTable.setRowHeight(50);

                                studentTable.setBackground(new Color(213, 226, 248));
                                studentTable.setFont(new Font("Times New Roman",Font.PLAIN,18));

                                JTableHeader header = studentTable.getTableHeader();
		 						header.setBackground(new Color(131, 198, 255));
		 						header.setForeground(Color.WHITE);
                                header.setFont(new Font("Times New Roman",Font.BOLD,22));
                                JScrollPane tableScrollPane = new JScrollPane(studentTable);

                                allStudentsPanel.removeAll();
                                allStudentsPanel.add(tableScrollPane);
                                allStudentsPanel.revalidate();
                                rs.close();
                                st.close();
                                } catch (SQLException e) {
                                    e.printStackTrace();
                                    }
                                        cardLayout.show(rightPanel, "allStudentsPanel");
                         }

           private void showAvailableRooms() {
		       DefaultTableModel model = new DefaultTableModel();
		       model.addColumn("Room Number");
		       model.addColumn("Availability");

		       try {
		           Statement st = con.createStatement();
		           String sql = "SELECT * FROM room";
		           ResultSet rs = st.executeQuery(sql);

		           while (rs.next()) {
					   String roomno=rs.getString("roomnum");
		               String availability = rs.getString("available");
		               Object[] rowData = {
		                   rs.getInt("roomnum"),
		                   availability
		               };

		               // Check if the availability is "Unavailable" and set the text color to red
		               if ("UnAvailable".equals(availability)) {
		                   rowData[0] = "<html><font color='red'>" + roomno + "</font></html>";
		                   rowData[1] = "<html><font color='red'>" + availability + "</font></html>";
		               }

		               model.addRow(rowData);
		           }

		           JTable roomTable = new JTable(model);
		           roomTable.setRowHeight(50);
		           roomTable.setBackground(new Color(213, 226, 248));
		           roomTable.setFont(new Font("Times New Roman", Font.BOLD, 20));
		           JTableHeader header = roomTable.getTableHeader();
		           header.setBackground(new Color(131, 198, 255));
		           header.setForeground(Color.WHITE);
		           header.setFont(new Font("Times New Roman", Font.BOLD, 22));

		           JScrollPane tableScrollPane = new JScrollPane(roomTable);

		           allRoomsPanel.removeAll();
		           allRoomsPanel.add(tableScrollPane);
		           allRoomsPanel.revalidate();

		           rs.close();
		           st.close();
		       } catch (SQLException e) {
		           e.printStackTrace();
		       }

		       cardLayout.show(rightPanel, "allRoomsPanel");
		   }


            private void showAllEmployees() {
                        DefaultTableModel model = new DefaultTableModel();
                        model.addColumn("Name");
                        model.addColumn("Email");
                        model.addColumn("Mobile Number");
                        model.addColumn("Age");
                        model.addColumn("Aadhar");
                        model.addColumn("Designation");
                        model.addColumn("Date Of Joining");

                        try {
                            Statement st = con.createStatement();
                            String sql = "SELECT * FROM emp";
                            ResultSet rs = st.executeQuery(sql);

                             while (rs.next()) {

                                model.addRow(new Object[]{
                                    rs.getString("name"),
                                    rs.getString("email"),
                                    rs.getString("mob"),
                                    rs.getString("age"),
                                    rs.getString("aadhar"),
                                    rs.getString("des"),
                                    rs.getString("date")
                                });
                              }

                            JTable employeeTable = new JTable(model);
                            employeeTable.setRowHeight(50);
                            employeeTable.setBackground(new Color(213, 226, 248));
                            employeeTable.setFont(new Font("Times New Roman",Font.BOLD,18));

                            JTableHeader header = employeeTable.getTableHeader();
		                    header.setBackground(new Color(131, 198, 255));
		                    header.setForeground(Color.WHITE);
                            header.setFont(new Font("Times New Roman",Font.BOLD,22));

                            JScrollPane tableScrollPane = new JScrollPane(employeeTable);

                allStudentsPanel.removeAll();
                allStudentsPanel.add(tableScrollPane);
                allStudentsPanel.revalidate();

                rs.close();
                st.close();

                } catch (SQLException e) {
                    e.printStackTrace();
            }

            cardLayout.show(rightPanel, "allStudentsPanel");
        }





        private void showLeavedStudents() {

	            DefaultTableModel model = new DefaultTableModel();
	            model.addColumn("Name");
	            model.addColumn("Mobile Number");
                model.addColumn("Date of Leaving");


	            try {
	                    Statement st = con.createStatement();
	                    String sql = "SELECT name, mobnum, date FROM lstudent ";
	                    ResultSet rs = st.executeQuery(sql);

	                while (rs.next()) {

	                        model.addRow(new Object[]{
	                        rs.getString("name"),
	                        rs.getString("mobnum"),
	                        rs.getString("date")
	                    });
                }

                JTable leavedStudentTable = new JTable(model);
                leavedStudentTable.setRowHeight(50);
                leavedStudentTable.setBackground(new Color(213, 226, 248));
                leavedStudentTable.setFont(new Font("Times New Roman",Font.BOLD,18));

                JTableHeader header = leavedStudentTable.getTableHeader();
				header.setBackground(new Color(131, 198, 255));
				header.setForeground(Color.WHITE);
                header.setFont(new Font("Times New Roman",Font.BOLD,22));


                JScrollPane tableScrollPane = new JScrollPane(leavedStudentTable);
                rightPanel.add(tableScrollPane, "leavedStudentsPanel");

                rs.close();
                st.close();
            } catch (SQLException e) {
                e.printStackTrace();
                }

                cardLayout.show(rightPanel, "leavedStudentsPanel");
                }

            private JPanel createRoomPanel(String title, String label1Text, String label2Text) {
	                JPanel panel = new JPanel(new BorderLayout());
                    JLabel backgroundLabel = new JLabel();

	                JPanel innerPanel = new JPanel();
	                innerPanel.setLayout(null);
	                innerPanel.setBackground(new Color(213, 226, 248));
	                innerPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK), title));

	                JLabel roomNumberLabel = new JLabel(label1Text);
	                JTextField roomNumberField = new JTextField();
	                roomNumberLabel.setFont(new Font("Times New Roman",Font.BOLD,24));
	                roomNumberField.setFont(new Font("Times New Roman",Font.BOLD,18));

	                JLabel availableLabel = new JLabel(label2Text);
	                availableLabel.setFont(new Font("Times New Roman",Font.BOLD,24));
	                JCheckBox availableCheckbox = new JCheckBox();
	                availableCheckbox.setBackground(new Color(213, 226, 248));

	                roomNumberLabel.setBounds(260, 180, 500, 120);
	                roomNumberField.setBounds(260, 280, 300, 60);
	                availableLabel .setBounds(260, 360, 180, 40);
	                availableCheckbox.setBounds(440, 360, 180, 40);



	                JButton saveButton = new JButton("Save");
	                saveButton.setBounds(330, 430, 180, 40);
	                saveButton.setFont(new Font("Times New Roman",Font.BOLD,24));
	                saveButton.setBackground(new Color(92, 255, 61));
	                saveButton.setForeground(Color.WHITE);

	                saveButton.addActionListener(new ActionListener() {

	                    public void actionPerformed(ActionEvent e) {

	                        try {
	                            String roomNo = roomNumberField.getText();
	                            System.out.println("Room Number: " + roomNo);


	                            String checkSql = "SELECT * FROM room WHERE roomnum=?";
	                            PreparedStatement checkPst = con.prepareStatement(checkSql);
	                            checkPst.setInt(1, Integer.parseInt(roomNo));
	                            ResultSet checkResult = checkPst.executeQuery();

	                             if (checkResult.next()) {

	                                innerPanel.setBackground(Color.RED);
	                                availableCheckbox.setBackground(Color.RED);
	                                JOptionPane.showMessageDialog(null, "Room Already Exists", "", JOptionPane.ERROR_MESSAGE);

	                            } else {

	                                innerPanel.setBackground(new Color(213, 226, 248));
	                                availableCheckbox.setBackground(new Color(213, 226, 248));
	                                String availability = availableCheckbox.isSelected() ? "Available" : "UnAvailable";
	                                System.out.println("Availability: " + availability);

	                                String insertSql = "INSERT INTO room (roomnum, available) VALUES (?, ?)";
	                                PreparedStatement insertPst = con.prepareStatement(insertSql);
	                                insertPst.setInt(1, Integer.parseInt(roomNo));
	                                insertPst.setString(2, availability);

	                                int i = insertPst.executeUpdate();

	                                if (i == 1) {
	                                    JOptionPane.showMessageDialog(null, "Room Saved!");
	                                    roomNumberField.setText("");
	                                } else {
	                                    JOptionPane.showMessageDialog(null, "Record is not saved", "Save", JOptionPane.ERROR_MESSAGE);
	                                }
	                            }
                                         checkResult.close();
	                                     checkPst.close();

                                        } catch (Exception e1) {
	                                        e1.printStackTrace();
	                            }
	                        }
	                });

	                    innerPanel.add(roomNumberLabel);
	                    innerPanel.add(roomNumberField);
	                    innerPanel.add(availableLabel);
	                    innerPanel.add(availableCheckbox);
	                    innerPanel.add(new JLabel());
	                    innerPanel.add(saveButton);

	                    panel.add(innerPanel, BorderLayout.CENTER);
                        return panel;
	            }


            private void showLeavedEmployees() {

                    DefaultTableModel model = new DefaultTableModel();
                    model.addColumn("Name");
                    model.addColumn("Email");
                    model.addColumn("Mobile Number");
                    model.addColumn("Age");
                    model.addColumn("Aadhar");
                    model.addColumn("Designation");
                    model.addColumn("Date Of Leaving");


                    try {
                        Statement st = con.createStatement();
                        String sql = "SELECT * FROM lemployee";
                        ResultSet rs = st.executeQuery(sql);

                        while (rs.next()) {

                            model.addRow(new Object[]{
                                rs.getString(1),
                                rs.getString(2),
                                rs.getString(3),
                                rs.getString(4),
                                rs.getString(5),
                                rs.getString(6),
                                rs.getString(7)
                            });
                        }


                        JTable leavedEmployeeTable = new JTable(model);
                        leavedEmployeeTable.setRowHeight(50);
                        leavedEmployeeTable.setBackground(new Color(213, 226, 248));
                        leavedEmployeeTable.setFont(new Font("Times New Roman",Font.BOLD,18));

                        JTableHeader header = leavedEmployeeTable.getTableHeader();
						header.setBackground(new Color(131, 198, 255));
						header.setForeground(Color.WHITE);
                        header.setFont(new Font("Times New Roman",Font.BOLD,22));


                        JScrollPane tableScrollPane = new JScrollPane(leavedEmployeeTable);


                        leavedEmployeesPanel.removeAll();
                        leavedEmployeesPanel.add(tableScrollPane);
                        leavedEmployeesPanel.revalidate();

                        rs.close();
                        st.close();

                    } catch (SQLException e) {
                                 e.printStackTrace();
                        }

                        cardLayout.show(rightPanel, "leavedEmployeesPanel");
                }

                private JPanel deleteRoomPanel(String title, String label1Text, String label2Text) {
                            JPanel panel = new JPanel(null);
                        panel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK), title));

                        panel.setBackground(new Color(213, 226, 248));


                        JLabel roomNumberLabel = new JLabel(label1Text);
                        roomNumberLabel.setFont(new Font("Times New Roman", Font.BOLD, 24));
                        roomNumberLabel.setBounds(265, 200, 500, 60);


                        JTextField roomNumberField = new JTextField();
                        roomNumberField.setBounds(265, 280, 300, 60);
                        roomNumberField.setFont(new Font("Times New Roman", Font.BOLD, 24));


                        JButton deleteButton = new JButton("Delete");
                        deleteButton.setBounds(360, 370, 120, 40);
                        deleteButton.setBackground(new Color(231, 62, 51));
                        deleteButton.setForeground(Color.WHITE);
                        deleteButton.setFont(new Font("Times New Roman",Font.BOLD,24));


                        deleteButton.addActionListener(new ActionListener() {
                            public void actionPerformed(ActionEvent e) {
                                try {
                                    String roomnum = roomNumberField.getText();
                                    String sql = "DELETE FROM room WHERE roomnum=" + roomnum;
                                    st = con.createStatement();
                                    int i = st.executeUpdate(sql);
                                    if (i == 1) {
                                        System.out.println("Data is deleted successfully");
                                        JOptionPane.showMessageDialog(null, "Room is deleted", "Delete", JOptionPane.INFORMATION_MESSAGE);
                                        roomNumberField.setText("");
                                    } else {
                                        JOptionPane.showMessageDialog(null, "Room Does Not Exist", "Delete", JOptionPane.ERROR_MESSAGE);
                                    }
                                } catch (Exception e9) {
                                    System.out.println("Error=" + e9);
                                }
                            }
                        });

                        panel.add(roomNumberLabel);
                        panel.add(roomNumberField);
                        panel.add(deleteButton);

                        return panel;
                    }


                    private JPanel createStudentPanel(String title, String... labelNames) {
                                JPanel panel = new JPanel(new BorderLayout());
                                JPanel innerPanel = new JPanel(new GridLayout(0, 2, 30, 30));
                                innerPanel.setBackground(new Color(213, 226, 248));

                                innerPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK), title));

                                JTextField[] textFields = new JTextField[labelNames.length];

                                for (int i = 0; i < labelNames.length; i++) {
                                    JLabel label = new JLabel(labelNames[i]);
                                    label.setFont(new Font("Times New Roman",Font.BOLD,20));
                                    textFields[i] = new JTextField();
                                   textFields[i].setFont(new Font("Times New Roman",Font.BOLD,18));
                                    innerPanel.add(label);
                                    innerPanel.add(textFields[i]);
                                }

                                JButton saveButton = new JButton("Save");
                                 saveButton.setFont(new Font("Times New Roman",Font.BOLD,24));
								 saveButton.setBackground(new Color(92, 255, 61));
	                             saveButton.setForeground(Color.WHITE);
                            saveButton.addActionListener(new ActionListener() {
	                            public void actionPerformed(ActionEvent e) {
	                                try {
	                                    String mob, name, fname, mname, email, address, colg, adhar, roomno;

	                                    mob = textFields[0].getText();
	                                    name = textFields[1].getText();
	                                    fname = textFields[2].getText();
	                                    mname = textFields[3].getText();
	                                    email = textFields[4].getText();
	                                    address = textFields[5].getText();
	                                    colg = textFields[6].getText();
	                                    adhar = textFields[7].getText();
	                                    roomno = textFields[8].getText();


	                                    String roomCheckSql = "SELECT COUNT(*) FROM room WHERE roomnum = ?";
	                                    PreparedStatement roomCheckStmt = con.prepareStatement(roomCheckSql);
	                                    roomCheckStmt.setString(1, roomno);
	                                    ResultSet roomCheckResult = roomCheckStmt.executeQuery();

	                                    if (roomCheckResult.next() && roomCheckResult.getInt(1) == 0) {
	                                        JOptionPane.showMessageDialog(null, "Room not available", "Error", JOptionPane.ERROR_MESSAGE);
	                                    } else {

	                                        String insertSql = "INSERT INTO student VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
	                                        PreparedStatement pst = con.prepareStatement(insertSql);
	                                        pst.setString(1, mob);
	                                        pst.setString(2, name);
	                                        pst.setString(3, fname);
	                                        pst.setString(4, mname);
	                                        pst.setString(5, email);
	                                        pst.setString(6, address);
	                                        pst.setString(7, colg);
	                                        pst.setString(8, adhar);
	                                        pst.setString(9, roomno);

	                                        int i = pst.executeUpdate();
	                                        if (i == 1) {
	                                            JOptionPane.showMessageDialog(null, "Record is saved", "Save", JOptionPane.INFORMATION_MESSAGE);
	                                            									textFields[0].setText("");
													                                textFields[1].setText("");
													                                textFields[2].setText("");
													                                textFields[3].setText("");
													                                textFields[4].setText("");
													                                textFields[5].setText("");
													                                textFields[6].setText("");
													                                textFields[7].setText("");
													                                textFields[8].setText("");



	                                        } else {
	                                            JOptionPane.showMessageDialog(null, "Record is not saved", "Error", JOptionPane.ERROR_MESSAGE);
	                                        }
	                                    }
	                                } catch (Exception e3) {
	                                    System.out.println("Error3 = " + e3);
	                                }
	                            }
	                        });


                                innerPanel.add(new JLabel());
                                innerPanel.add(saveButton);

                                panel.add(innerPanel, BorderLayout.CENTER);

                                return panel;
                            }

                 private JPanel createDeleteStudentPanel(String title, String... labelNames) {
                                JPanel panel = new JPanel(new BorderLayout());
                                JPanel innerPanel = new JPanel(new GridLayout(0, 2, 10, 10));
                                innerPanel.setBackground(new Color(213, 226, 248));

                                innerPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK), title));

                                JTextField[] textFields = new JTextField[labelNames.length];

                                for (int i = 0; i < labelNames.length; i++) {
                                    JLabel label = new JLabel(labelNames[i]);
                                    label.setFont(new Font("Times New Roman",Font.BOLD,20));
                                    textFields[i] = new JTextField();
                                    textFields[i].setFont(new Font("Times New Roman",Font.BOLD,18));
                                    innerPanel.add(label);
                                    innerPanel.add(textFields[i]);
                                }

                               JButton deleteButton = new JButton("Delete");
                                deleteButton.setBackground(new Color(231, 62, 51));
							    deleteButton.setForeground(Color.WHITE);
                        		deleteButton.setFont(new Font("Times New Roman",Font.BOLD,24));
							   deleteButton.addActionListener(new ActionListener() {
							       public void actionPerformed(ActionEvent e) {
							           String studentName = textFields[0].getText();
							           String mobileNumber = textFields[1].getText();
							           String dateOfLeaving = textFields[2].getText();
							           try {
							               sql = "DELETE FROM student WHERE mob = '" + mobileNumber + "' AND name = '" + studentName + "';";

							               st = con.createStatement();
							               int i = st.executeUpdate(sql);
							               if (i == 1) {
							                   System.out.println("Data is deleted successfully");
							                   JOptionPane.showMessageDialog(null, "Record is deleted", "Delete", JOptionPane.INFORMATION_MESSAGE);
							                   textFields[0].setText("");
							                   textFields[1].setText("");
							                   textFields[2].setText("");

							                   // Insert the deleted student data into lstudent table
							                   String insertSql = "INSERT INTO lstudent(name, mobnum, date) VALUES (?, ?, ?)";
							                   pst = con.prepareStatement(insertSql);
							                   pst.setString(1, studentName);
							                   pst.setString(2, mobileNumber);
							                   pst.setString(3, dateOfLeaving);

							                   int insertResult = pst.executeUpdate();
							                   if (insertResult == 1) {
							                       System.out.println("Data is inserted into lstudent successfully");
							                   } else {
							                       System.out.println("Failed to insert data into lstudent");
							                   }
							               } else {
							                   JOptionPane.showMessageDialog(null, "Record is not deleted", "Delete", JOptionPane.ERROR_MESSAGE);
							               }
							           } catch (Exception e4) {
							               System.out.println("Error=" + e4);
							           }
							       }
							   });


                    innerPanel.add(new JLabel());
                    innerPanel.add(deleteButton);
                    panel.add(innerPanel, BorderLayout.CENTER);
                    return panel;
                }

                private JPanel createStudentFeesPanel(String title, String... labelNames) {
                                JPanel panel = new JPanel(new BorderLayout());
                                JPanel innerPanel = new JPanel(new GridLayout(0, 1, 10, 10));
                                innerPanel.setBackground(new Color(213, 226, 248));

                        innerPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK), title));

                        JTextField[] textFields = new JTextField[labelNames.length];

                        for (int i = 0; i < labelNames.length; i++) {
                            JLabel label = new JLabel(labelNames[i]);
                            label.setFont(new Font("Times New Roman",Font.BOLD,20));
                            textFields[i] = new JTextField();
                            textFields[i].setFont(new Font("Times New Roman",Font.BOLD,18));
                            innerPanel.add(label);
                            innerPanel.add(textFields[i]);
                        }

                        JButton saveButton = new JButton("Save");
                        saveButton.setFont(new Font("Times New Roman",Font.BOLD,24));
						saveButton.setBackground(new Color(92, 255, 61));
	                    saveButton.setForeground(Color.WHITE);
                        saveButton.addActionListener(new ActionListener() {
                            public void actionPerformed(ActionEvent e) {
                                try{
					                String name = textFields[0].getText();
					                String mobileNumber = textFields[1].getText();
					                String email = textFields[2].getText();
					                String roomNumber = textFields[3].getText();
					                String date = textFields[4].getText();
					                String amount = textFields[5].getText();
					                String sql ="insert into fee values(?,?,?,?,?,?)";

									pst=con.prepareStatement(sql);
									pst.setString(1,name);
									pst.setString(2,mobileNumber);
									pst.setString(3,email);
									pst.setString(4,roomNumber);
									pst.setString(5,date);
									pst.setString(6,amount);

	                                int i=pst.executeUpdate();
										if(i==1)
										{
                                            String message = String.format("Saving Student's Fees Information :\nName: %s\nMobile Number: %s\nEmail: %s\nRoom Number: %s\nDate: %s\nAmount: %s", name, mobileNumber, email, roomNumber, date, amount);
											JOptionPane.showMessageDialog(null,"Record is save","save",JOptionPane.INFORMATION_MESSAGE);
											JOptionPane.showMessageDialog(null,message,"save",JOptionPane.INFORMATION_MESSAGE);
											textFields[0].setText("");
											textFields[1].setText("");
											textFields[2].setText("");
											textFields[3].setText("");
			                                textFields[4].setText("");
			                                textFields[5].setText("");

											}

											else{
												JOptionPane.showMessageDialog(null,"Record is not save","save",JOptionPane.ERROR_MESSAGE);
						                }
                                    }
                                    catch(Exception e5)
                                    {
                                        System.out.println("Error5="+e5);
                                    }
                                }

                            });

                    innerPanel.add(new JLabel());
                    innerPanel.add(saveButton);
                    panel.add(innerPanel, BorderLayout.CENTER);

                    return panel;

                }

                public static class Splash extends JWindow  implements Runnable {
				  Toolkit toolkit = Toolkit.getDefaultToolkit ();
				  Image imgSplash;
				  SplashPanel splashPanel = new SplashPanel();
				  Thread thread;
				  boolean running=true;

				  public Splash ( )
				  {
							MediaTracker tracker = new MediaTracker(this);
							imgSplash = Toolkit.getDefaultToolkit().getImage("images/hostel.png");
							tracker.addImage(imgSplash,0);
							try
							{
								tracker.waitForID(0);
							}catch(Exception e){}
					  Dimension scrSize;
					    int imgWidth, imgHeight;
					    imgWidth = imgSplash.getWidth(this);
					    imgHeight = imgSplash.getHeight(this);
					    scrSize = toolkit.getScreenSize();
					   setLocation ( ( scrSize.width / 2 ) - ( imgWidth / 2 ),
					                 ( scrSize.height / 2 ) - ( imgHeight / 2 ) );
					    setSize (imgWidth, imgHeight );
					    setLayout(new BorderLayout(0,0));
					    add(splashPanel,"Center");
					    this.enableEvents(AWTEvent.MOUSE_EVENT_MASK);

					    thread = new Thread(this);
					    thread.setPriority(Thread.MAX_PRIORITY);
					    thread.start();

					    setVisible(true);
					    toFront ();
				  }


				  protected void processMouseEvent(MouseEvent e) {
				    super.processMouseEvent(e);
				    int id = e.getID();
				    if (id==MouseEvent.MOUSE_CLICKED)
				      running=false;
				  }

				  public void run()
				  {

				    for (int i=0; i<50 && running; i++) {

				      try
				      {
				     		thread.sleep(50);
				      }
				      catch(Exception e){System.out.println(e);}

				      toFront();
				    }
				    setVisible(false);
					  HostelManagementSystem hms=new HostelManagementSystem();
											hms.setVisible(true);
                        hms.setSize(1200,800);
				  }

				  class SplashPanel extends JPanel
				  {
				    public void paint ( Graphics g )
				    {
				      g.drawImage ( imgSplash, 0, 0, this );

				    }
				  }
}





                public static void main(String[] args) {


                        Splash sp=new Splash();


                    }
                }
