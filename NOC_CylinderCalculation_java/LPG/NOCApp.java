import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.*;
import java.io.*;

public class NOCApp extends JFrame implements ActionListener   {
    private JPanel headerPanel, sidePanel, centerPanel, southPanel, namePanel, Base_Panel, Commercial_Panel, Domestic_Panel,Display_Panel,Tabel_Panel;
    private JLabel hello, headerLabel, Booking_ID, Cylinder, Cylinder_Id, Base_Price, Weight, Month_Area, Subsidy_Panel, Citizenship_Panel, Total_Booking_Panel, Business_License, Quantity;
    private JButton btnHome,Domestic_Cylinder,Commercial_Cylinder,Clear_Form,DisplayDuplicate,ClearText_Field,Display_Domestic,Display_Commercial,check_Discount,ID,load;
    private String[] Type_cylinder = {"Domestic", "Commercial"};
    private String[] Month = {"Baisakh", "Jestha", "Ashad", "Shrawan", "Bhadra", "Ashoj", "Kartik", "Margha", "Poush", "Magh", "Falgun", "Chaitra"};
    private Double[] Cylinder_Weight={14.2,19.0};
    private JComboBox Cylinder_Type, Month_Type,weight;
    private JTextArea displayArea;
    private JTable domesticTabel,commercialTable;
    private DefaultTableModel domesticModel,commercialModel;
    private JTextField Booking_Text, Cylinder_Id_Text, Base_Price_Text, Weight_Text, Subsidy_Panel_Text, Citizenship_Text, Total_Booking_Text, Business_License_Text, Quantity_Text;
    ArrayList<LPGCylinder> cylinder = new ArrayList<>();
         public NOCApp() {

        setTitle("Nepal Oil Corporation");
        setSize(850, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // NORTH PANEL - FlowLayout
        headerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        headerLabel = new JLabel("Nepal Oil Corporation");
        headerLabel.setFont(new Font("Arial", Font.BOLD, 22));
        headerPanel.add(headerLabel);
        headerPanel.setBackground(Color.decode("#D35400"));
        add(headerPanel, BorderLayout.NORTH);

        // WEST PANEL - BoxLayout
        sidePanel = new JPanel();
        sidePanel.setLayout(new BoxLayout(sidePanel, BoxLayout.Y_AXIS));
        sidePanel.setBorder(BorderFactory.createTitledBorder("Button"));
        sidePanel.setPreferredSize(new Dimension(180, 0));
        sidePanel.add(Box.createVerticalGlue());

         Domestic_Cylinder = new JButton("Book_Dom");
         Commercial_Cylinder=new JButton("Book_Comm");
        Clear_Form = new JButton("Clear_Form");
         DisplayDuplicate = new JButton("SaveToFile");
         ClearText_Field=new JButton("Clear Text");
         Display_Domestic=new JButton("Display Domestic");
         Display_Commercial=new JButton("Display Commercial");
         check_Discount=new JButton("Calculate Discount or Subsidy");
         ID=new JButton("Check Cylinder Type");
         load=new JButton("Load from file");
         
         
        
        Domestic_Cylinder.setAlignmentX(Component.CENTER_ALIGNMENT);
        Commercial_Cylinder.setAlignmentX(Component.CENTER_ALIGNMENT);
        Clear_Form.setAlignmentX(Component.CENTER_ALIGNMENT);
        DisplayDuplicate.setAlignmentX(Component.CENTER_ALIGNMENT);
        load.setAlignmentX(Component.CENTER_ALIGNMENT);
        ClearText_Field.setAlignmentX(Component.CENTER_ALIGNMENT);
        Display_Domestic.setAlignmentX(Component.CENTER_ALIGNMENT);
        Display_Commercial.setAlignmentX(Component.CENTER_ALIGNMENT);
        check_Discount.setAlignmentX(Component.CENTER_ALIGNMENT);
        ID.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        sidePanel.add(Box.createVerticalStrut(15));
        sidePanel.add(Domestic_Cylinder);
        sidePanel.add(Box.createVerticalStrut(10));
        sidePanel.add(Commercial_Cylinder);
        sidePanel.add(Box.createVerticalStrut(10));
        sidePanel.add(Clear_Form);
        sidePanel.add(Box.createVerticalStrut(10));
        sidePanel.add(DisplayDuplicate);
        sidePanel.add(Box.createVerticalStrut(10));
        sidePanel.add(load);
        sidePanel.add(Box.createVerticalStrut(10));
        sidePanel.add(ClearText_Field);
        sidePanel.add(Box.createVerticalStrut(10));
        sidePanel.add(Display_Domestic);
        sidePanel.add(Box.createVerticalStrut(10));
        sidePanel.add(Display_Commercial);
        sidePanel.add(Box.createVerticalStrut(10));
        sidePanel.add(check_Discount);
        sidePanel.add(Box.createVerticalStrut(10));
        sidePanel.add(ID);
        sidePanel.add(Box.createVerticalGlue());
        
        

        add(sidePanel, BorderLayout.WEST);
        sidePanel.setBackground(Color.decode("#E67E22"));

        // CENTER PANEL
        centerPanel = new JPanel();
        centerPanel.setBorder(BorderFactory.createTitledBorder("Cylinder Details"));
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        
        centerPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));


        // namePanel
        namePanel = new JPanel(new GridLayout(1,4,10,0));
        namePanel.setMaximumSize(new Dimension(800, 30));
        namePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        
        Cylinder_Type = new JComboBox(Type_cylinder);
        Booking_Text = new JTextField(20);
        Cylinder = new JLabel("Cylinder_Type");
        Booking_ID = new JLabel("Booking_ID");
        Cylinder_Id = new JLabel("Cylinder_ID");
        Cylinder_Id_Text = new JTextField(20);

        namePanel.add(Booking_ID);
        namePanel.add(Booking_Text);
        namePanel.add(Cylinder);
        namePanel.add(Cylinder_Type);
        namePanel.add(Cylinder_Id);
        namePanel.add(Cylinder_Id_Text);

        // Base_Panel
        Base_Panel = new JPanel(new GridLayout(1,4,10,0));
        Base_Panel.setMaximumSize(new Dimension(800, 30));
        Base_Panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        Base_Price = new JLabel("Base Price");
        Base_Price_Text = new JTextField(20);
        Weight = new JLabel("Weight");
        weight=new JComboBox(Cylinder_Weight);
        Month_Area = new JLabel("Month");
        Month_Type = new JComboBox(Month);

        Base_Panel.add(Base_Price);
        Base_Panel.add(Base_Price_Text);
        Base_Panel.add(Weight);
        Base_Panel.add(weight);
        Base_Panel.add(Month_Area);
        Base_Panel.add(Month_Type);

        // Domestic Panel
        Domestic_Panel = new JPanel(new GridLayout(1,4,10,0));
        Domestic_Panel.setMaximumSize(new Dimension(800, 30));
        Domestic_Panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        Subsidy_Panel = new JLabel("Subsidy");
        Subsidy_Panel_Text = new JTextField(20);
        Citizenship_Panel = new JLabel("Citizenship Number");
        Citizenship_Text = new JTextField(20);
        Total_Booking_Panel = new JLabel("Total Booking");
        Total_Booking_Text = new JTextField(20);

        Domestic_Panel.add(Subsidy_Panel);
        Domestic_Panel.add(Subsidy_Panel_Text);
        Domestic_Panel.add(Citizenship_Panel);
        Domestic_Panel.add(Citizenship_Text);
        Domestic_Panel.add(Total_Booking_Panel);
        Domestic_Panel.add(Total_Booking_Text);

        // Commercial Panel
        Commercial_Panel = new JPanel(new GridLayout(1,4,10,0));
        Commercial_Panel.setMaximumSize(new Dimension(800, 30));
        Commercial_Panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        Business_License = new JLabel("Business License");
        Business_License_Text = new JTextField(20);
        Quantity = new JLabel("Quantity");
        Quantity_Text = new JTextField(20);

        Commercial_Panel.add(Business_License);
        Commercial_Panel.add(Business_License_Text);
        Commercial_Panel.add(Quantity);
        Commercial_Panel.add(Quantity_Text);
        
        // display Text panel
        Display_Panel=new JPanel(new GridLayout(1,4,10,0));
        JLabel Name=new JLabel("Display");
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setLineWrap(true);
        displayArea.setWrapStyleWord(true);

        JScrollPane textScrollPane = new JScrollPane(displayArea);
        textScrollPane.setPreferredSize(new Dimension(780, 120));
        textScrollPane.setAlignmentX(Component.LEFT_ALIGNMENT);
        Display_Panel.add(textScrollPane);
        
        
        //Tabel panel
        Tabel_Panel=new JPanel(new GridLayout(1,4,10,0));
        
        String[] colunmNames={"ID","Booking_Id","Cylinder_Type","Cylinder_ID","Base_Price","Weight","Month","Subsidy","Citizenship","Total Booking","Final Price"};
        domesticModel = new DefaultTableModel(colunmNames, 0);
        domesticTabel = new JTable(domesticModel);

        JScrollPane tableScrollPane = new JScrollPane(domesticTabel);
        tableScrollPane.setPreferredSize(new Dimension(780, 160));
        Tabel_Panel.add(tableScrollPane);
        
        //Tabel panel 2
        JPanel Tabel_Panel2=new JPanel(new GridLayout(1,4,10,0));
        
        String[] colunmNames2={"ID","Booking_Id","Cylinder_Type","Cylinder_ID","Base_Price","Weight","Month","Business_License","Quantity","Final_Price"};
        commercialModel = new DefaultTableModel(colunmNames2, 0);
        commercialTable= new JTable(commercialModel);

        JScrollPane tableScrollPane2 = new JScrollPane(commercialTable);
        tableScrollPane.setPreferredSize(new Dimension(780, 160));
        Tabel_Panel2.add(tableScrollPane2);
         
        centerPanel.add(Box.createVerticalStrut(5));
        centerPanel.add(namePanel);
        centerPanel.add(Box.createVerticalStrut(25));
        centerPanel.add(Base_Panel);
        centerPanel.add(Box.createVerticalStrut(25));
        centerPanel.add(Domestic_Panel);
        centerPanel.add(Box.createVerticalStrut(25));
        centerPanel.add(Commercial_Panel);
        centerPanel.add(Box.createVerticalStrut(35));
        centerPanel.add(Display_Panel);
        centerPanel.add(Box.createVerticalStrut(35));
        centerPanel.add(Tabel_Panel);
        centerPanel.add(Box.createVerticalStrut(35));
        centerPanel.add(Tabel_Panel2);
        
        
        Domestic_Cylinder.addActionListener(this);
        Commercial_Cylinder.addActionListener(this);
        Clear_Form.addActionListener(this);
        DisplayDuplicate.addActionListener(this);
        ClearText_Field.addActionListener(this);
        Display_Domestic.addActionListener(this);
        Display_Commercial.addActionListener(this);  
        check_Discount.addActionListener(this); 
        ID.addActionListener(this); 
        load.addActionListener(this);
        

        // Wrap centerPanel so it hugs the top instead of stretching to fill all space
        //JPanel centerWrapper = new JPanel(new BorderLayout());
        //centerWrapper.add(centerPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);

        // SOUTH PANEL - FlowLayout
        southPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        southPanel.setBackground(new Color(192,192,192));
        JLabel footer=new JLabel("®Nepal Oil Corporation");
        southPanel.add(footer);
        add(southPanel, BorderLayout.SOUTH);
      }
       public void actionPerformed(ActionEvent e){
        if(e.getSource()==Domestic_Cylinder){
            bookDomestic();
        }
        else if(e.getSource()==Commercial_Cylinder){
            bookCommercial();
        }
        else if(e.getSource()==Clear_Form){
            clearform();
        }
        else if(e.getSource()==ClearText_Field){
            cleartext();
        }
        else if(e.getSource()==Display_Domestic){
            tabel();
        }
        else if(e.getSource()==Display_Commercial){
            tabel_Commercial();
        }
        else if(e.getSource()==check_Discount){
            discount();
        }
        else if(e.getSource()==ID){
            check_ID();
        }
        else if(e.getSource()==DisplayDuplicate){
            Loadtofile();
        }
        else if(e.getSource()==load){
            loadfromfile();
        }
   }
   // load to file
   public void Loadtofile() {


    if (cylinder.isEmpty())
    {
        JOptionPane.showMessageDialog(this,
                "No cylinders to save!");
        return;
    }

    try (BufferedWriter writer =new BufferedWriter(new FileWriter("Cylinder.txt")))
    {
        for (LPGCylinder c : cylinder)
        {
            if (c instanceof DomesticCylinder)
            {
                DomesticCylinder d =(DomesticCylinder) c;

                writer.write("Domestic," + d.getBooking_ID() + "," + d.getCylinderId() + "," + d.getcylinderType() + "," + d.getbasePrice() + "," + d.getweight() + "," + d.getmonth() + "," + d.getsubsidyAmount() + "," + d.getcitizenshipNumber() + "," + d.gettotal_booking());

                writer.newLine();
            }

            else if (c instanceof CommercialCylinder)
            {
                CommercialCylinder co = (CommercialCylinder) c;

                writer.write("Commercial,"  + co.getBooking_ID() + ","  + co.getCylinderId() + "," + co.getcylinderType() + "," + co.getbasePrice() + "," + co.getweight() + "," + co.getmonth() + "," + co.getbusinessLicense() + "," + co.getquantity());

                writer.newLine();
            }
        }

        JOptionPane.showMessageDialog(this, "Saved " + cylinder.size() + " cylinder(s) to " + "Cylinder.txt");
    }
    catch (IOException e)
    {
        JOptionPane.showMessageDialog(this, "Error saving file: " + e.getMessage());
    }

  }
    
    public void loadfromfile(){
      
    File file = new File("Cylinder.txt");

    if (!file.exists())
    {
        JOptionPane.showMessageDialog(this, "File  does not exist!");return;
    }

    try (BufferedReader reader =new BufferedReader(new FileReader(file)))
    {
         // Clear existing entries 
         cylinder.clear(); 

        String line;

        while ((line = reader.readLine()) != null)
        {
            if (line.trim().isEmpty())
                continue;

            String[] parts = line.split(",");
            String type = parts[0];

            // Domestic Cylinder
            if (type.equalsIgnoreCase("Domestic"))
            {
                String bookingID = parts[1];
                String cylinderID = parts[2];
                String cylinderType = parts[3];
                double basePrice = Double.parseDouble(parts[4]);
                double weight = Double.parseDouble(parts[5]);
                String month = parts[6];
                double subsidy = Double.parseDouble(parts[7]);
                String citizenship = parts[8];
                int totalBooking = Integer.parseInt(parts[9]);

                LPGCylinder c = new DomesticCylinder(
                        bookingID,
                        cylinderID,
                        cylinderType,
                        basePrice,
                        weight,
                        month,
                        subsidy,
                        citizenship,
                        totalBooking
                );

                cylinder.add(c);
                
            }

            // Commercial Cylinder
            else if (type.equalsIgnoreCase("Commercial"))
            {
                String bookingID = parts[1];
                String cylinderID = parts[2];
                String cylinderType = parts[3];
                double basePrice = Double.parseDouble(parts[4]);
                double weight = Double.parseDouble(parts[5]);
                String month = parts[6];
                String businessLicense = parts[7];
                int quantity = Integer.parseInt(parts[8]);

                LPGCylinder c = new CommercialCylinder(
                        bookingID,
                        cylinderID,
                        cylinderType,
                        basePrice,
                        weight,
                        month,
                        businessLicense,
                        quantity
                );

                cylinder.add(c);
            }
        }
        tabel();
        tabel_Commercial();

        JOptionPane.showMessageDialog(this,  "Cylinder Loaded ");
    }
    catch (IOException e)
    {
        JOptionPane.showMessageDialog(this,  "Error reading text file: " + e.getMessage());
    }
    catch (NumberFormatException e)
    {
        JOptionPane.showMessageDialog(this, "Invalid number in text file: "+ e.getMessage());
    }
      
  }
   


        
  public void bookDomestic() {

    String bookingID = Booking_Text.getText().trim();

    if (bookingID.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Booking ID cannot be empty.");
        return;
    }

    String cylinderID = Cylinder_Id_Text.getText().trim();

    if (!cylinderID.matches("NOC-[0-9]+")) {
        JOptionPane.showMessageDialog(this,
                "Cylinder ID must be in the format NOC-123.");
        return;
    }

    String cylinderType = Cylinder_Type.getSelectedItem().toString();

    double baseprice;

    try {
        baseprice = Double.parseDouble(Base_Price_Text.getText().trim());
    }
    catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this,
                "Base Price must be a number.");
        return;
    }

    if (baseprice <= 0) {
        JOptionPane.showMessageDialog(this,
                "Base Price must be greater than 0.");
        return;
    }

    double cylinderWeight =
            Double.parseDouble(weight.getSelectedItem().toString());

    String month = Month_Type.getSelectedItem().toString();

    double subsidy;

    try {
        subsidy = Double.parseDouble(
                Subsidy_Panel_Text.getText().trim());
    }
    catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this,
                "Subsidy must be a number.");
        return;
    }

    if (subsidy <= 0 || subsidy >= baseprice) {
        JOptionPane.showMessageDialog(this,
                "Subsidy must be greater than 0 and less than Base Price.");
        return;
    }

    String citizenship = Citizenship_Text.getText().trim();

    if (!citizenship.matches("[0-9]{12}")) {
        JOptionPane.showMessageDialog(this,
                "Citizenship Number must be exactly 12 digits.");
        return;
    }

    int totalBooking;

    try {
        totalBooking = Integer.parseInt(
                Total_Booking_Text.getText().trim());
    }
    catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this,
                "Total Booking should be an integer.");
        return;
    }

    if (totalBooking <= 0 || totalBooking > 2) {
        JOptionPane.showMessageDialog(this,
                "Total Booking must be between 1 and 2.");
        return;
    }


    // =====================================================
    // 1. CHECK DUPLICATE CYLINDER ID FIRST
    // =====================================================

    for (LPGCylinder obj : cylinder) {

        if (obj instanceof DomesticCylinder) {

            DomesticCylinder d1 = (DomesticCylinder) obj;

            if (d1.getCylinderId().equalsIgnoreCase(cylinderID)) {

                JOptionPane.showMessageDialog(this,
                        "Duplicate Domestic Cylinder ID found!");

                return;
            }
        }
    }


    // =====================================================
    // 2. CHECK MAXIMUM 2 BOOKINGS FOR SAME CITIZENSHIP
    //    IN THE SAME MONTH
    // =====================================================

    int bookingCount = 0;

    for (LPGCylinder obj : cylinder) {

        if (obj instanceof DomesticCylinder) {

            DomesticCylinder d1 = (DomesticCylinder) obj;

            if (d1.getcitizenshipNumber().equals(citizenship)
                    && d1.getmonth().equalsIgnoreCase(month)) {

                bookingCount += d1.gettotal_booking();
            }
        }
    }

    if (bookingCount >= 2) {

        JOptionPane.showMessageDialog(this,
                "This citizenship number has already booked "
                + "2 cylinders in " + month + ".");

        return;
    }


    // =====================================================
    // 3. ONLY NOW CREATE AND STORE THE OBJECT
    // =====================================================

    DomesticCylinder d = new DomesticCylinder(
            bookingID,
            cylinderID,
            cylinderType,
            baseprice,
            cylinderWeight,
            month,
            subsidy,
            citizenship,
            totalBooking
    );

    cylinder.add(d);


    // =====================================================
    // 4. DISPLAY SUCCESS
    // =====================================================

    displayArea.append("===== Domestic Cylinder Booking =====\n");
    displayArea.append("Booking ID : " + d.getBooking_ID() + "\n");
    displayArea.append("Cylinder ID : " + d.getCylinderId() + "\n");
    displayArea.append("Cylinder Type : " + d.getcylinderType() + "\n");
    displayArea.append("Base Price : " + d.getbasePrice() + "\n");
    displayArea.append("Weight : " + d.getweight() + " Kg\n");
    displayArea.append("Month : " + d.getmonth() + "\n");
    displayArea.append("Subsidy Amount : " + d.getsubsidyAmount() + "\n");
    displayArea.append("Citizenship Number : " + d.getcitizenshipNumber() + "\n");
    displayArea.append("Total Booking : "+ d.gettotal_booking() + "\n");
    displayArea.append("Final Price : " + d.calculateFinalPrice() + "\n");
    displayArea.append("-----------------------------------------\n");

    JOptionPane.showMessageDialog(this,"Domestic Cylinder Booked Successfully.");
}

 public void bookCommercial() {

    String bookingID = Booking_Text.getText().trim();

    if (bookingID.isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Booking ID cannot be empty.");
        return;
    }

    String cylinderID = Cylinder_Id_Text.getText().trim();

    if (!cylinderID.matches("NOC-[0-9]+")) {
        JOptionPane.showMessageDialog(this,
                "Cylinder ID must be in the format NOC-123.");
        return;
    }

    String cylinderType =
            Cylinder_Type.getSelectedItem().toString();

    double baseprice;

    try {
        baseprice = Double.parseDouble(
                Base_Price_Text.getText().trim());
    }
    catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this,
                "Base Price must be a number.");
        return;
    }

    if (baseprice <= 0) {
        JOptionPane.showMessageDialog(this,
                "Base Price must be greater than 0.");
        return;
    }

    double cylinderWeight =
            Double.parseDouble(weight.getSelectedItem().toString());

    String month =
            Month_Type.getSelectedItem().toString();

    String businessLicense =
            Business_License_Text.getText().trim();

    if (businessLicense.isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Business License cannot be empty.");
        Business_License_Text.requestFocusInWindow();
        return;
    }

    int quantity;

    try {
        quantity = Integer.parseInt(
                Quantity_Text.getText().trim());
    }
    catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this,
                "Quantity must be an integer.");
        Quantity_Text.requestFocusInWindow();
        return;
    }

    if (quantity <= 0) {
        JOptionPane.showMessageDialog(this,
                "Quantity must be greater than 0.");
        Quantity_Text.requestFocusInWindow();
        return;
    }


    // =====================================================
    // CHECK DUPLICATE CYLINDER ID
    // =====================================================

    for (LPGCylinder obj : cylinder) {

        if (obj instanceof CommercialCylinder) {

            CommercialCylinder c1 =
                    (CommercialCylinder) obj;

            if (c1.getCylinderId()
                    .equalsIgnoreCase(cylinderID)) {

                JOptionPane.showMessageDialog(this,
                        "Duplicate Commercial Cylinder ID found!");

                return;
            }
        }
    }



    // ONLY AFTER VALIDATION CREATE AND STORE OBJECT
    

    CommercialCylinder c = new CommercialCylinder(
            bookingID,
            cylinderID,
            cylinderType,
            baseprice,
            cylinderWeight,
            month,
            businessLicense,
            quantity
    );

    cylinder.add(c);

    // DISPLAY SUCCESS


    displayArea.append("===== Commercial Cylinder Booking =====\n");
    displayArea.append("Booking ID : " + c.getBooking_ID() + "\n");
    displayArea.append("Cylinder ID : " + c.getCylinderId() + "\n");
    displayArea.append("Cylinder Type : " + c.getcylinderType() + "\n");
    displayArea.append("Base Price : " + c.getbasePrice() + "\n");
    displayArea.append("Weight : " + c.getweight() + " Kg\n");
    displayArea.append("Month : " + c.getmonth() + "\n");
    displayArea.append("Business License : "
            + c.getbusinessLicense() + "\n");
    displayArea.append("Quantity : "
            + c.getquantity() + "\n");
    displayArea.append("Final Price : "
            + c.calculateFinalPrice() + "\n");
    displayArea.append("-----------------------------------------\n");

    JOptionPane.showMessageDialog(this,
            "Commercial Cylinder Booked Successfully.");
}
        
       
 
    public void clearform(){
        Booking_Text.setText("");
        Cylinder_Id_Text.setText("");
        Base_Price_Text.setText("");
        Subsidy_Panel_Text.setText("");
        Citizenship_Text.setText("");
        Total_Booking_Text.setText("");
        Business_License_Text.setText("");
        Quantity_Text.setText("");
        Cylinder_Type.setSelectedIndex(0);
        Month_Type.setSelectedIndex(0);
        weight.setSelectedIndex(0);

        displayArea.setText("");

        JOptionPane.showMessageDialog(this,"Form Cleared Successfully");
        
    }
    
 
  public  void cleartext(){
        displayArea.setText("");
        JOptionPane.showMessageDialog(this, "Display area cleared successfully.");
 }
    public void tabel(){
    domesticModel.setRowCount(0);

    int id = 1;

    for (LPGCylinder obj : cylinder)
    {
        if (obj instanceof DomesticCylinder)
        {
            DomesticCylinder d = (DomesticCylinder) obj;

            domesticModel.addRow(new Object[]
            {id,d.getBooking_ID(), d.getcylinderType(), d.getCylinderId(), d.getbasePrice(), d.getweight(), d.getmonth(), d.getsubsidyAmount(), d.getcitizenshipNumber(), d.gettotal_booking(), d.calculateFinalPrice()
            });

            id++;
        }
    }
        
 }
    public void tabel_Commercial(){
          commercialModel.setRowCount(0);

      int id = 1;

      for (LPGCylinder obj : cylinder)
      {
        if (obj instanceof CommercialCylinder)
        {
            CommercialCylinder c = (CommercialCylinder) obj;

            commercialModel.addRow(new Object[]
            {id, c.getBooking_ID(), c.getcylinderType(), c.getCylinderId(), c.getbasePrice(), c.getweight(), c.getmonth(), c.getbusinessLicense(), c.getquantity(), c.calculateFinalPrice()
            });

            id++;
        }
      }
         
 }
    
       public void check_ID(){
            String id = JOptionPane.showInputDialog(this, "Enter Cylinder ID:");

    if(id == null){
               return;
         }

    boolean found = false;

       for(int i = 0; i < cylinder.size(); i++){
        if(cylinder.get(i).getCylinderId().equalsIgnoreCase(id)){

            found = true;

            if(cylinder.get(i) instanceof DomesticCylinder){
                displayArea.setText("This is a Domestic Cylinder\n");
            }
            else if(cylinder.get(i) instanceof CommercialCylinder){
                displayArea.setText("This is a Commercial Cylinder\n");
            }



            
        }
    }

    if(!found){
        JOptionPane.showMessageDialog(this,"Cylinder ID does not exist.");
    }
      
 }
    public void discount(){
    
            String id = JOptionPane.showInputDialog(this, "Enter Cylinder ID:");

        if(id == null){
                return;
        }

        id = id.trim();

        if(id.isEmpty()){
            JOptionPane.showMessageDialog(this, "Cylinder ID cannot be empty.");
            return;
        }


        boolean found = false;

            for(int i = 0; i < cylinder.size(); i++){

            if(cylinder.get(i).getCylinderId().equalsIgnoreCase(id)){

            found = true;

            displayArea.setText("");

                if(cylinder.get(i) instanceof DomesticCylinder){

                DomesticCylinder d = (DomesticCylinder)cylinder.get(i);

                int total_booking = d.gettotal_booking();
                double basePrice = d.getbasePrice();
                double total = total_booking * basePrice;
                double subsidyAmount = total - d.calculateFinalPrice();

                displayArea.append("This is a Domestic Cylinder\n\n");
                displayArea.append("Booking ID : " + d.getBooking_ID() + "\n");
                displayArea.append("Cylinder ID : " + d.getCylinderId() + "\n");
                displayArea.append("Total without subsidy : " + total + "\n");
                displayArea.append("Final Price : " + d.calculateFinalPrice() + "\n");
                displayArea.append("Subsidy Amount : " + subsidyAmount + "\n");

            }

            else if(cylinder.get(i) instanceof CommercialCylinder){

            CommercialCylinder c = (CommercialCylinder)cylinder.get(i);

            double basePrice = c.getbasePrice();
            double quantity = c.getquantity();
            double finalTotal = basePrice * quantity;
            double discount = finalTotal - c.calculateFinalPrice();

            displayArea.append("This is a Commercial Cylinder\n\n");
            displayArea.append("Booking ID : " + c.getBooking_ID() + "\n");
            displayArea.append("Cylinder ID : " + c.getCylinderId() + "\n");
            displayArea.append("Total without discount : " + finalTotal + "\n");
            displayArea.append("Discount Amount : " + discount + "\n");
            displayArea.append("Final Price : " + c.calculateFinalPrice() + "\n");
        }

            break;
            }
    }

if(!found){
    JOptionPane.showMessageDialog(this,
            "Cylinder ID does not exist.\nPlease enter a valid ID.");
}
           
       }
      public static void main(String[] args) {
        ArrayList<LPGCylinder> cylinder = new ArrayList<>();
    
        SwingUtilities.invokeLater(() -> {
            NOCApp frame = new NOCApp();
            frame.setVisible(true);
       });
    }
    }
    