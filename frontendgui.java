
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.sound.sampled.SourceDataLine;
import javax.swing.table.DefaultTableModel;
import javax.swing.*;
import java.awt.event.*;
import java.io.*;


public class frontendgui extends JFrame {
    public frontendgui(){
        setTitle("Smart City System");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        
        getContentPane().setBackground(Color.PINK);

      
        JLabel title = new JLabel("Welcome to SMART CITY", JLabel.CENTER);
        title.setFont(new Font("ALGERIAN",Font.BOLD, 30));
        title.setForeground(new Color(33, 33, 33));
        title.setBounds(50, 50, 400, 50);
        add(title);

        
        JButton admin = new JButton("ADMIN");
        admin.setBounds(150, 200, 200, 40);
        admin.setBackground(Color.CYAN); // Smart Blue
        admin.setForeground(Color.black);
        admin.setFont(new Font("ALgerian", Font.BOLD, 16));
        add(admin);

        
        JButton user = new JButton("USER");
        user.setBounds(150, 260, 200, 40);
        user.setBackground(Color.DARK_GRAY); 
        user.setForeground(Color.WHITE);
        user.setFont(new Font("ALgerian", Font.BOLD, 16));
        add(user);

        admin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                new adminLog();
            } 
        });

        user.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                new userView();
            } 
        });

        

        






        setVisible(true);


    }

    public static void main(String[] args) {
        new frontendgui();
        new backend();
    }   
}
class adminLog extends JFrame{
    String User="admin";

    String Pass="1234";

    public void setPass(String pass) {
        Pass = pass;
    }

    public void setUser(String user) {
        User = user;
    }
    public adminLog(){
        setTitle("Admin Log_in");
        setSize(400,400);
        setLayout(null);
        getContentPane().setBackground(Color.PINK);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocation(100, 100);
        
        JLabel l=new JLabel("LOG_IN",JLabel.CENTER);
        l.setBounds(100, 30, 200, 50);
        l.setFont(new Font("ALgerian", Font.BOLD, 50));
        add(l);

        
        JLabel l1=new JLabel("Enter User-Name.");
        l1.setBounds(30, 100, 150, 30);
        add(l1);

        JTextField t1= new JTextField();
        t1.setBounds(200, 100, 150, 30);
        t1.setBackground(Color.LIGHT_GRAY);
        add(t1);

        JLabel l2=new JLabel("Enter Password.");
        l2.setBounds(30, 200, 150, 30);
        add(l2);

        JPasswordField p1=new JPasswordField();
        p1.setBounds(200, 200, 150, 30);
        p1.setBackground(Color.LIGHT_GRAY);
        add(p1);

        JButton b1=new JButton("LOG IN");
        b1.setBounds(190, 300, 150, 30);
        b1.setBackground(Color.LIGHT_GRAY);
        add(b1);

        



        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                char[] passwordChars = p1.getPassword();
                String password = new String(passwordChars);
                if(t1.getText().equals("admin")&&password.equals("1234")){
                    JOptionPane.showMessageDialog(adminLog.this, "Successfully Logged In..");
                    new Access();

                }else{
                    JOptionPane.showMessageDialog(adminLog.this, "Invalid Credentials.");
                    return;
                }
            }
        });



       



        setVisible(true);

    }

}
class userView extends JFrame{
    public userView(){
        setTitle("Public View");
        setSize(400, 600);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocation(100, 100);
        getContentPane().setBackground(Color.PINK);

        JLabel l1=new JLabel("Public View");
        l1.setBounds(80, 100, 200, 40);
        l1.setFont(new Font("Algerian",Font.BOLD,30));
        add(l1);

        JPanel panel = new JPanel();
        panel.setBounds(0, 200, 400, 200);
        panel.setLayout(null); 
        panel.setBackground(Color.PINK);
        

        JButton b1 = new JButton("See Resources");
        b1.setBounds(30, 0, 150, 30); 
        b1.setBackground(new Color(106, 27, 154));
        b1.setForeground(Color.WHITE); 
        panel.add(b1);

        JButton b2 = new JButton("generateUsageReport");
        b2.setBounds(220, 0, 150, 30);
        b2.setBackground(new Color(106, 27, 154));
        b2.setForeground(Color.WHITE); 
        panel.add(b2);

        JButton b3 = new JButton("calculateMaintenanceCost");
        b3.setBounds(30, 90, 150, 30);
        b3.setBackground(new Color(106, 27, 154));
        b3.setForeground(Color.WHITE); 
        panel.add(b3);

        JButton b4 = new JButton("TransportSummary");
        b4.setBounds(220, 90, 150, 30);
        b4.setBackground(new Color(106, 27, 154));
        b4.setForeground(Color.WHITE); 
        panel.add(b4);

        JButton b5 = new JButton("SmartGridReport");
        b5.setBounds(30, 170, 150, 30);
        b5.setBackground(new Color(106, 27, 154));
        b5.setForeground(Color.WHITE); 
        panel.add(b5);

        JButton b6 = new JButton("TotalGridConsumption");
        b6.setBounds(220, 170, 150, 30);
        b6.setBackground(new Color(106, 27, 154));
        b6.setForeground(Color.WHITE); 
        panel.add(b6);
        add(panel);

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Type");
        model.addColumn("Status");


        
        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                new seeResource();
                
            }
            
        });
        b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                new seeUsageReports();
                
            }
            
        });
        b3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                new Maintain();
                
            }
            
        });
        b5.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                new GridReport();
                
            }
            
        });

        b6.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                JOptionPane.showMessageDialog(userView.this,"total energy consumption" + SmartGrid.totalEnergyConsumedAcrossAllGrids);
            }
        });
        
        setVisible(true);
        
    }

}
class Access extends JFrame{
    public Access(){
        setTitle("Alteration Window");
        setSize(400, 600);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocation(100, 100);
        getContentPane().setBackground(Color.PINK);

        JLabel j1=new JLabel("Hello Admin! ");
        j1.setBounds(30,10,300,150);
        j1.setBackground(Color.pink);
        j1.setFont(new Font("ALgerian", Font.BOLD, 20));
        add(j1);

        JButton b1=new JButton("RESOURCES");
        b1.setBounds(30, 120, 200, 30);
        b1.setBackground(Color.CYAN);
        add(b1);

        JButton b2=new JButton("SMART GRID");
        b2.setBounds(30, 170, 200, 30);
        b2.setBackground(Color.CYAN);
        add(b2);

        JButton b3=new JButton("CITY ZONE");
        b3.setBounds(30, 220, 200, 30);
        b3.setBackground(Color.CYAN);
        add(b3);

        JButton b4=new JButton("Update Status");
        b4.setBounds(30, 270, 200, 30);
        b4.setBackground(Color.CYAN);
        add(b4);
        



        

        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                new Resourcess();
            }
        });
        b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                new Grid();
            }
        });
        b3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                new Zone();
            }
        });


        b4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                String id= JOptionPane.showInputDialog("Enter the Resource ID");
                if(id!=null && !id.isEmpty()){
                    if(id.startsWith("B")||id.startsWith("T")||id.startsWith("P")||id.startsWith("E")){
                        String sta= JOptionPane.showInputDialog("Enter the Status");
                        boolean found=false;
                        ArrayList<Object> n2=FileHandler.getAll();
                            for(Object al:n2){
                                if(id.startsWith("B")){
                                    if(al instanceof bus){
                                        bus b=(bus)al;
                                        if(b.getResourceId().equalsIgnoreCase(id)){
                                            found=true;
                                            b.setstatus(sta);
                                            FileHandler.overwriteObjects("CityResource.ser",n2);
                                            JOptionPane.showMessageDialog(null, "Status updated Successfully");
                                            break;
                                        }
    
                                    }
                                }
                                if(id.startsWith("T")){
                                    if(al instanceof train){
                                        train b=(train)al;
                                        if(b.getResourceId().equalsIgnoreCase(id)){
                                            found=true;
                                            b.setstatus(sta);
                                            FileHandler.overwriteObjects("CityResource.ser",n2);
                                            JOptionPane.showMessageDialog(null, "Status updated Successfully");
                                            break;
                                        }
    
                                    }
                                }
                                if(id.startsWith("P")){
                                    if(al instanceof PowerStation){
                                        PowerStation b=(PowerStation)al;
                                        if(b.getResourceId().equalsIgnoreCase(id)){
                                            found=true;
                                            b.setstatus(sta);
                                            FileHandler.overwriteObjects("CityResource.ser",n2);
                                            JOptionPane.showMessageDialog(null, "Status updated Successfully");
                                            break;
                                        }
    
                                    }
                                }
                                if(id.startsWith("E")){
                                    if(al instanceof EmergencyService){
                                        EmergencyService b=(EmergencyService)al;
                                        if(b.getResourceId().equalsIgnoreCase(id)){
                                            found=true;
                                            b.setstatus(sta);
                                            FileHandler.overwriteObjects("CityResource.ser",n2);
                                            JOptionPane.showMessageDialog(null, "Status updated Successfully");
                                            break;
                                        }
    
                                    }
                                }
                            }
                            if(!found){
                                JOptionPane.showMessageDialog(null, "ID not Found");
                            }

                    }else{
                        JOptionPane.showMessageDialog(null, "ID Must Start with B,T,P or E");

                    }
                }
            }
        });



        




        



        setVisible(true);
        

    }


}
class Zone extends JFrame {
    private ArrayList<CityZone> zones = new ArrayList<>();
    private JTextArea output;

    public Zone() {
        setTitle("Alteration Resources");
        setSize(600, 600);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocation(100, 100);
        getContentPane().setBackground(Color.PINK);

        JButton addHubBtn = new JButton("Add Resource Hub");
        addHubBtn.setBounds(50, 30, 200, 30);
        add(addHubBtn);

        JButton removeHubBtn = new JButton("Remove Resource Hub");
        removeHubBtn.setBounds(300, 30, 200, 30);
        add(removeHubBtn);

        JButton displayBtn = new JButton("Display All Hubs");
        displayBtn.setBounds(50, 80, 200, 30);
        add(displayBtn);

        JButton addUnitBtn = new JButton("Add Transport Unit");
        addUnitBtn.setBounds(300, 80, 200, 30);
        add(addUnitBtn);

        JButton removeUnitBtn = new JButton("Remove Transport Unit");
        removeUnitBtn.setBounds(50, 130, 200, 30);
        add(removeUnitBtn);
        JButton displayUnitsBtn = new JButton("Show All Transport Units");
        displayUnitsBtn.setBounds(300, 130, 200, 30);
        add(displayUnitsBtn);


        output = new JTextArea();
        output.setEditable(false);
        JScrollPane scroll = new JScrollPane(output);
        scroll.setBounds(50, 180, 480, 350);
        add(scroll);

        
        CityZone zone1 = new CityZone(1, "Zone A");
        zones.add(zone1);

        addHubBtn.addActionListener(e -> {
            String name = JOptionPane.showInputDialog("Enter Resource Hub Name:");
            if (name != null && !name.isEmpty()) {
                zone1.addresourcehub(new ResourceHub(name));
                JOptionPane.showMessageDialog(this, "Hub added!");
            }
        });

        removeHubBtn.addActionListener(e -> {
            String name = JOptionPane.showInputDialog("Enter Resource Hub Name to Remove:");
            if (name != null && !name.isEmpty()) {
                for (ResourceHub r : new ArrayList<>(zone1.reshubs)) {
                    if (r.gethubname().equalsIgnoreCase(name)) {
                        zone1.removehub(r);
                        JOptionPane.showMessageDialog(this, "Hub removed!");
                        return;
                    }
                }
                JOptionPane.showMessageDialog(this, "Hub not found.");
            }
        });

        displayBtn.addActionListener(e -> {
            output.setText("");
            output.append("City Zone Hubs:\n");
            for (ResourceHub r : zone1.reshubs) {
                output.append("Hub: " + r.gethubname() + "\n");
            }
        });

        addUnitBtn.addActionListener(e -> {
            String hubName = JOptionPane.showInputDialog("Enter Hub Name to Add Unit:");
            for (ResourceHub r : zone1.reshubs) {
                if (r.gethubname().equalsIgnoreCase(hubName)) {
                    String id = JOptionPane.showInputDialog("Enter Transport Unit ID:");
                    if (!r.matchingids(id)) {
                        String location = JOptionPane.showInputDialog("Enter Location:");
                        String status = JOptionPane.showInputDialog("Enter Status:");
                        int passengers = Integer.parseInt(JOptionPane.showInputDialog("Enter Passenger Count:"));
                        double fuelCost = Double.parseDouble(JOptionPane.showInputDialog("Enter Fuel Cost Per Km:"));
                        double distance = Double.parseDouble(JOptionPane.showInputDialog("Enter Distance Covered:"));
                        String type = JOptionPane.showInputDialog("Enter Type:");
                        String model = JOptionPane.showInputDialog("Enter Model:");
                        int maxspeed = Integer.parseInt(JOptionPane.showInputDialog("Enter Max Speed:"));

                        bus bus = new bus(id, location, status, passengers, fuelCost, distance, type, model, maxspeed);
                        r.addunit(bus);
                        JOptionPane.showMessageDialog(this, "VBus added!");
                        return;
                    } else {
                        JOptionPane.showMessageDialog(this, "ID already exists.");
                        return;
                    }
                }
            }
            JOptionPane.showMessageDialog(this, "Hub not found.");
        });

        displayUnitsBtn.addActionListener(e -> {
            output.setText("Transport Units in All Hubs:\n\n");
            for (ResourceHub r : zone1.reshubs) {
                output.append("Hub: " + r.gethubname() + "\n");
                ArrayList<bus> units =FileHandler.loadObjects("CityResource.ser",bus.class);
                if (units.isEmpty()) {
                    output.append("  No Transport Units.\n");
                } else {
                    for (bus t : units) {      
                            
                            output.append("  ID: " + t.getResourceId() +
                                          ", Type: " + t.gettype() +
                                          ", Model: " + t.getModel() +
                                          ", Passengers: " + t.getpassengercount() +
                                          ", FuelCost/Km: " + t.getFuelCostPerKm() +
                                          ", Distance: " + t.getDistanceCovered() +
                                          ", MaxSpeed: " + t.getMaxspeed() + "\n");
                        
                    }
                }
                output.append("\n");
            }
        });
        

        removeUnitBtn.addActionListener(e -> {
            String hubName = JOptionPane.showInputDialog("Enter Hub Name to Remove Unit:");
            for (ResourceHub r : zone1.reshubs) {
                if (r.gethubname().equalsIgnoreCase(hubName)) {
                    String id = JOptionPane.showInputDialog("Enter Transport Unit ID to remove:");
                    for (TransportUnit t : new ArrayList<>(r.getTunits())) {
                        if (t.matchids(id)) {
                            r.removetunits(t);
                            JOptionPane.showMessageDialog(this, "Unit removed!");
                            return;
                        }
                    }
                    JOptionPane.showMessageDialog(this, "Unit not found.");
                    return;
                }
            }
            JOptionPane.showMessageDialog(this, "Hub not found.");
        });

        setVisible(true);
    }
} 



class Grid extends JFrame {
    public Grid() {
        setTitle("Alteration Resources");
        setSize(500, 600); // Slightly wider
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocation(100, 100);
        getContentPane().setBackground(Color.PINK);

        // Radio Buttons
        JRadioButton rb1 = new JRadioButton("Add GRID");
        rb1.setBounds(30, 30, 120, 30);
        rb1.setBackground(Color.cyan);

        JRadioButton rb2 = new JRadioButton("Add Consumer");
        rb2.setBounds(160, 30, 120, 30);
        rb2.setBackground(Color.cyan);

        JRadioButton rb3 = new JRadioButton("Add PowerST");
        rb3.setBounds(290, 30, 120, 30);
        rb3.setBackground(Color.cyan);

        JRadioButton rb5 = new JRadioButton("Remove Grid");
        rb5.setBounds(30, 80, 120, 30);
        rb5.setBackground(Color.cyan);

        JRadioButton rb6 = new JRadioButton("Remove Consumer");
        rb6.setBounds(160, 80, 120, 30);
        rb6.setBackground(Color.cyan);

        JRadioButton rb7 = new JRadioButton("Remove POwerST");
        rb7.setBounds(290, 80, 120, 30);
        rb7.setBackground(Color.cyan);

        // Group the buttons
        ButtonGroup group = new ButtonGroup();
        group.add(rb1);
        group.add(rb2);
        group.add(rb3);
        group.add(rb5);
        group.add(rb6);
        group.add(rb7);

        add(rb1);
        add(rb2);
        add(rb3);
        add(rb5);
        add(rb6);
        add(rb7);

       
        JTextArea info = new JTextArea();
        info.setEditable(false);
        JScrollPane scrollInfo = new JScrollPane(info);
        scrollInfo.setBounds(30, 140, 400, 200);
        scrollInfo.setVisible(false);
        add(scrollInfo);

        JLabel j1 = new JLabel("Enter the values separated by commas.");
        j1.setBounds(30, 360, 400, 30);
        j1.setVisible(false);
        add(j1);

        JLabel j2 = new JLabel("Enter Grid Name:");
        j2.setBounds(30, 390, 150, 30);
        j2.setVisible(false);
        add(j2);

        JTextField f1 = new JTextField();
        f1.setBounds(160, 390, 150, 30);
        f1.setVisible(false);
        add(f1);

        JTextField inputField = new JTextField();
        inputField.setBounds(30, 430, 400, 30);
        inputField.setVisible(false);
        add(inputField);

        JButton b1 = new JButton("Submit");
        b1.setBounds(150, 480, 200, 40);
        add(b1);

        // Radio Button Event Handlers
        rb1.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                scrollInfo.setVisible(true);
                inputField.setVisible(true);
                j1.setVisible(true);
                j2.setVisible(false);
                f1.setVisible(false);
                info.setText(
                        "Enter Smart Grid details:\n" +
                        "- Efficiency (0.0 - 1.0)\n" +
                        "- Response Time (Integer)\n" +
                        "- Grid Name (Text)"
                );
            }
        });

        rb2.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                scrollInfo.setVisible(true);
                inputField.setVisible(true);
                j1.setVisible(true);
                j2.setVisible(true);
                f1.setVisible(true);
                info.setText(
                        "Enter Consumer Details:\n" +
                        "- ID (e.g., C001)\n" +
                        "- Name\n" +
                        "- Type (Residential, Commercial, etc.)\n" +
                        "- Energy Consumed (Integer)"
                );
            }
        });

        rb3.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                scrollInfo.setVisible(true);
                inputField.setVisible(true);
                j1.setVisible(true);
                j2.setVisible(true);
                f1.setVisible(true);
                info.setText(
                        "Enter PowerStation Details:\n" +
                        "- ID (e.g., P001)\n" +
                        "- Location\n" +
                        "- Status (active/inactive)\n" +
                        "- Active Hours (int)\n" +
                        "- Risk Prob (double 0.0 - 1.0)\n" +
                        "- Output Rate (double)\n" +
                        "- Total Energy (int)\n" +
                        "- Maintenance Cost (double)"
                );
            }
        });
        rb5.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                scrollInfo.setVisible(true);
                inputField.setVisible(true);
                
                j1.setVisible(true);
                info.setText("Enter Grid Name");
            }
        });

        rb6.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                scrollInfo.setVisible(true);
                inputField.setVisible(true);
                j2.setVisible(true);
                f1.setVisible(true);
                j1.setVisible(true);
                info.setText("Enter Consumer ID to remove (e.g., T001)");
            }
        });

        rb7.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                scrollInfo.setVisible(true);
                inputField.setVisible(true);
               
                j1.setVisible(true);
                info.setText("Enter Power Station ID to remove (e.g., P001)");
            }
        });

        // Submit button logic
        b1.addActionListener(e -> {
            String input = inputField.getText().trim();
            String[] fields = input.split(",");

            if (rb1.isSelected()) {
                if (fields.length != 3) {
                    JOptionPane.showMessageDialog(null, "Enter 3 comma-separated fields for Smart Grid.");
                    return;
                }

                try {
                    SmartGrid b = new SmartGrid(
                            Double.parseDouble(fields[0].trim()),
                            Integer.parseInt(fields[1].trim()),
                            fields[2].trim()
                    );

                    for (SmartGrid op : SmartGrid.Gridd) {
                        if (fields[2].trim().equalsIgnoreCase(op.getGridname())) {
                            JOptionPane.showMessageDialog(null, "Grid Name already exists.");
                            return;
                        }
                    }

                    SmartGrid.Gridd.add(b);
                    FileHandler.saveObject(b, "CityResource.ser");
                    JOptionPane.showMessageDialog(null, "Grid added successfully!");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error parsing Grid input: " + ex.getMessage());
                }

            } else if (rb2.isSelected()) {
                String input1 = inputField.getText().trim();
               String[] fields1 = input1.split(",");
                boolean found = false;
                for (SmartGrid g : SmartGrid.Gridd) {
                    if (g.getGridname().equalsIgnoreCase(f1.getText())) {
                        found = true;

                        if (!fields1[0].trim().startsWith("C")) {
                            JOptionPane.showMessageDialog(null, "Consumer ID must start with 'C'.");
                            return;
                        }

                        if (fields1.length != 4) {
                            JOptionPane.showMessageDialog(null, "Enter 4 comma-separated fields for Consumer.");
                            return;
                        }

                        try {
                            consumer b = new consumer(
                                    fields1[0].trim(),
                                    fields1[1].trim(),
                                    fields1[2].trim(),
                                    Integer.parseInt(fields1[3].trim())
                            );

                            if (g.findconsumerexistance(fields1[0].trim())) {
                                JOptionPane.showMessageDialog(null, "Consumer ID already exists.");
                                return;
                            }

                            SmartGrid.addconsumer(b);
                            ArrayList<Object> n2 = FileHandler.getAll();
                            for (Object n : n2) {
                                if (n instanceof SmartGrid) {
                                    SmartGrid g1 = (SmartGrid) n;
                                    if (g1.getGridname().equalsIgnoreCase(f1.getText())) {
                                        g1.addconsumer(b);
                                    }
                                }
                            }

                            FileHandler.overwriteObjects("CityResource.ser", n2);
                            JOptionPane.showMessageDialog(null, "Consumer added successfully!");
                        } catch (Exception ex) {
                            JOptionPane.showMessageDialog(null, "Error parsing Consumer input: " + ex.getMessage());
                        }
                    }
                }

                if (!found) {
                    JOptionPane.showMessageDialog(null, "Grid not found.");
                }

            } else if (rb3.isSelected()) {
                String input2 = inputField.getText().trim();
               String[] field = input2.split(",");
                boolean found = false;

                for (SmartGrid g : SmartGrid.Gridd) {
                    if (g.getGridname().equalsIgnoreCase(f1.getText())) {
                        found = true;

                        if (!fields[0].trim().startsWith("P")) {
                            JOptionPane.showMessageDialog(null, "PowerStation ID must start with 'P'.");
                            return;
                        }

                        if (fields.length != 8) {
                            JOptionPane.showMessageDialog(null, "Enter 8 comma-separated fields for PowerStation.");
                            return;
                        }

                        try {
                            PowerStation ps = new PowerStation(
                                    fields[0].trim(),
                                    fields[1].trim(),
                                    fields[2].trim(),
                                    Integer.parseInt(fields[3].trim()),
                                    Double.parseDouble(fields[4].trim()),
                                    Double.parseDouble(fields[5].trim()),
                                    Integer.parseInt(fields[6].trim()),
                                    Double.parseDouble(fields[7].trim())
                            );

                            if (g.findpowerstation(fields[0].trim())) {
                                JOptionPane.showMessageDialog(null, "PowerStation ID already exists.");
                                return;
                            }

                            g.addpowerstation(ps);
                            ArrayList<Object> n2 = FileHandler.getAll();
                            for (Object n : n2) {
                                if (n instanceof SmartGrid) {
                                    SmartGrid g1 = (SmartGrid) n;
                                    if (g1.getGridname().equalsIgnoreCase(f1.getText())) {
                                        g1.addpowerstation(ps);
                                    }
                                }
                            }

                            FileHandler.overwriteObjects("CityResource.ser", n2);
                            JOptionPane.showMessageDialog(null, "PowerStation added successfully!");
                        } catch (Exception ex) {
                            JOptionPane.showMessageDialog(null, "Error parsing PowerStation input: " + ex.getMessage());
                        }

                        break;
                    }
                }

                if (!found) {
                    JOptionPane.showMessageDialog(null, "Grid not found.");
                }
            }else if (rb5.isSelected()) {
                String gridName = f1.getText().trim();
                if (gridName.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter the Grid Name to remove.");
                    return;
                }
            
                ArrayList<Object> all = FileHandler.getAll();
                SmartGrid toRemove = null;

                for (Object o : all) {
                    if (o instanceof SmartGrid) {
                        SmartGrid g = (SmartGrid) o;
                        if (g.getGridname().equalsIgnoreCase(gridName)) {
                            toRemove = g;
                            break;
                        }
                    }
                }

                if (toRemove != null) {
                    all.remove(toRemove);
                    FileHandler.overwriteObjects("CityResource.ser", all);
                    JOptionPane.showMessageDialog(null, "Grid removed successfully.");
                } else {
                    JOptionPane.showMessageDialog(null, "Grid not found.");
                }
            }else if (rb6.isSelected()) {
                String gridName = f1.getText().trim();
                String input1 = inputField.getText().trim();

                if (gridName.isEmpty() || input1.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter both Grid Name and Consumer ID.");
                    return;
                }

                ArrayList<Object> objs = FileHandler.getAll();
                for (Object o : objs) {
                    if (o instanceof SmartGrid) {
                        SmartGrid g = (SmartGrid) o;
                        if (g.getGridname().equalsIgnoreCase(f1.getText())) {
                            boolean removed = g.removeconsumer(input1);
                            if (removed) {
                                FileHandler.overwriteObjects("CityResource.ser", objs);
                                JOptionPane.showMessageDialog(null, "Consumer removed successfully!");
                            } else {
                                JOptionPane.showMessageDialog(null, "Consumer not found.");
                            }
                        }
                    }
                }

            }else if (rb7.isSelected()) {
           String gridName = f1.getText().trim();
           String input2 = inputField.getText().trim();

           if (gridName.isEmpty() || input.isEmpty()) {
               JOptionPane.showMessageDialog(null, "Please enter both Grid Name and PowerStation ID.");
               return;
           }

           ArrayList<Object> all = FileHandler.getAll();
           boolean gridFound = false;
           boolean removed = false;

           for (Object o : all) {
               if (o instanceof SmartGrid) {
                   SmartGrid g = (SmartGrid) o;
                   if (g.getGridname().equalsIgnoreCase(gridName)) {
                       gridFound = true;
                       removed = g.removepowerstation(input);
                       break;
                   }
               }
           }

           if (!gridFound) {
               JOptionPane.showMessageDialog(null, "Grid not found.");
           } else if (!removed) {
               JOptionPane.showMessageDialog(null, "PowerStation not found in specified grid.");
           } else {
               FileHandler.overwriteObjects("CityResource.ser", all);
               JOptionPane.showMessageDialog(null, "PowerStation removed successfully.");
           }
       }





        });

        setVisible(true);
    }
}

class Resourcess extends JFrame{
    public Resourcess(){
        setTitle("Alteration Resources");
        setSize(400, 600);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocation(100, 100);
        getContentPane().setBackground(Color.PINK);

        JRadioButton rb1 = new JRadioButton("Add Bus");
        rb1.setBounds(30, 30, 120, 30);
        rb1.setBackground(Color.cyan);

        JRadioButton rb2 = new JRadioButton("Add Train");
        rb2.setBounds(160, 30, 120, 30);
        rb2.setBackground(Color.cyan);

        JRadioButton rb3 = new JRadioButton("Add PowerST");
        rb3.setBounds(290, 30, 120, 30);
        rb3.setBackground(Color.cyan);

        JRadioButton rb4 = new JRadioButton("Add EmerUnit");
        rb4.setBounds(420, 30, 120, 30);
        rb4.setBackground(Color.cyan);

        JRadioButton rb5 = new JRadioButton("Remove Bus");
        rb5.setBounds(30, 80, 120, 30);
        rb5.setBackground(Color.cyan);

        JRadioButton rb6 = new JRadioButton("Remove Train");
        rb6.setBounds(160, 80, 120, 30);
        rb6.setBackground(Color.cyan);

        JRadioButton rb7 = new JRadioButton("Remove POwerST");
        rb7.setBounds(290, 80, 120, 30);
        rb7.setBackground(Color.cyan);

        JRadioButton rb8 = new JRadioButton("Remove EmerUnit");
        rb8.setBounds(420, 80, 120, 30);
        rb8.setBackground(Color.cyan);

        // Add them to a ButtonGroup (only one can be selected)
        ButtonGroup group = new ButtonGroup();
        group.add(rb1);
        group.add(rb2);
        group.add(rb3);
        group.add(rb4);
        group.add(rb5);
        group.add(rb6);
        group.add(rb7);
        group.add(rb8);
        add(rb1);
        add(rb2);
        add(rb3);
        add(rb4);
        add(rb5);
        add(rb6);
        add(rb7);
        add(rb8);

        JTextArea info = new JTextArea();
        info.setEditable(false);
        info.setLineWrap(true);
        info.setWrapStyleWord(true);

        JScrollPane scrollInfo = new JScrollPane(info);
        scrollInfo.setBounds(30, 140, 620, 200);
        scrollInfo.setVisible(false);
        add(scrollInfo);

        JLabel j1=new JLabel("enter the values seprated by comma in same order as above instructions");
        j1.setBounds(30, 360, 300, 30);
        j1.setVisible(false);
        add(j1);

        JButton b1=new JButton("Submit");
        b1.setBounds(200,450,200,40);
        add(b1);

    

        
        JTextField inputField = new JTextField();
        inputField.setBounds(30, 400, 300, 30);
        inputField.setVisible(false);
        add(inputField);

         rb1.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                scrollInfo.setVisible(true);
                inputField.setVisible(true);
                j1.setVisible(true);
                info.setText(
                    "Enter bus details in the following format:\n" +
                    "Bus ID (e.g., B001)\n" +
                    "Location (e.g., Zone A)\n" +
                    "Status [active/inactive]\n" +
                    "Passenger Count (e.g., 50)\n" +
                    "Fuel Cost per Km (e.g., 4.5)\n" +
                    "Distance Covered (e.g., 120)\n" +
                    "Transport Type (e.g., buses)\n" +
                    "Bus Model (e.g., Volvo)\n" +
                    "Capacity (e.g., 100)"
                );
            }
        });

        rb2.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                scrollInfo.setVisible(true);
                inputField.setVisible(true);
                j1.setVisible(true);
                info.setText(
                    "Enter train details:\n" +
                    "Train ID (e.g., T001)\n" +
                    "Location (e.g., Zone B)\n" +
                    "Status [active/inactive]\n" +
                    "Passenger Count (e.g., 120)\n" +
                    "Fuel Cost per Km (e.g., 6.0)\n" +
                    "Distance Covered (e.g., 500)\n" +
                    "Transport Type (e.g., buses)\n"+
                    "NO of Carragies (e.g.,2)\n" 
                );
            }
        });

        rb3.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                scrollInfo.setVisible(true);
                inputField.setVisible(true);
                j1.setVisible(true);
                info.setText(
                   "Enter Power Station details in the following format:\n" +
                    "- Resource ID (e.g., P001)\n" +
                    "- Location (e.g., Station A)\n" +
                    "- Status [active/inactive]\n" +
                    "- Active Hours Duration (e.g., 500)\n" +
                    "- Risk Probability Factor (0.0 to 1.0) (e.g., 0.6)\n" +
                    "- Output Rate per Hour (e.g., 1.2)\n" +
                    "- Total Energy Supplied (in kWh) (e.g., 1000)\n" +
                    "- Maintenance Cost per Unit (e.g., 20)"
                );
            }
        });

        rb4.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                scrollInfo.setVisible(true);
                inputField.setVisible(true);
                j1.setVisible(true);
                info.setText(
                    "Enter Emergency Unit details in the following format:\n" +
                    "- Resource ID (e.g., E001)\n" +
                    "- Location (e.g., Emergency Zone 3)\n" +
                    "- Status [active/inactive]\n" +
                    "- Service Type (e.g., Ambulance, Fire, Police)\n" +
                    "- Risk Probability (0.0 to 1.0) (e.g., 0.3)\n" +
                    "- Salary Per Worker (e.g., 15000)\n" +
                    "- Number of Workers (e.g., 5)"
                );
            }
        });

       
        rb5.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                scrollInfo.setVisible(true);
                inputField.setVisible(true);
                
                j1.setVisible(true);
                info.setText("Enter Bus ID to remove (e.g., B001)");
            }
        });

        rb6.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                scrollInfo.setVisible(true);
                inputField.setVisible(true);
               
                j1.setVisible(true);
                info.setText("Enter Train ID to remove (e.g., T001)");
            }
        });

        rb7.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                scrollInfo.setVisible(true);
                inputField.setVisible(true);
               
                j1.setVisible(true);
                info.setText("Enter Power Station ID to remove (e.g., P001)");
            }
        });

        rb8.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                scrollInfo.setVisible(true);
                inputField.setVisible(true);
              
                j1.setVisible(true);
                info.setText("Enter Emergency Unit ID to remove (e.g., E001)");
            }
        });
       

        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                String input = inputField.getText().trim();
                String[] fields = input.split(",");

                if (rb1.isSelected()) { // Add Bus
                    if (!fields[0].trim().startsWith("B")) {
                        JOptionPane.showMessageDialog(Resourcess.this, "Bus ID must start with 'B' (e.g., B001)");
                        return;
                    }
                    if (fields.length != 9) {
                        JOptionPane.showMessageDialog(Resourcess.this, "Enter 9 comma-separated fields for Bus.");
                        return;
                    }

    
                   try {
                       bus b = new bus(
                            fields[0].trim(), // ID
                            fields[1].trim(), // Location
                            fields[2].trim(), // Status
                            Integer.parseInt(fields[3].trim()),  // Passenger count
                            Double.parseDouble(fields[4].trim()),// Fuel cost per km
                            Integer.parseInt(fields[5].trim()),  // Distance
                            fields[6].trim(),                    // Transport type
                           fields[7].trim(),                    // Bus model
                            Integer.parseInt(fields[8].trim())
                            
                        );
                         CityRepository<bus> busRepo = new CityRepository<>();
                         if (busRepo.findById(fields[0].trim()) != null) {
                            JOptionPane.showMessageDialog(Resourcess.this, "A bus with this ID already exists.");
                            return;
                        }
                        busRepo.add(b);
                        FileHandler.saveObject(b,"CityResource.ser");

                        JOptionPane.showMessageDialog(Resourcess.this, "Bus created successfully!");
                    } catch (Exception ey) {
                        JOptionPane.showMessageDialog(Resourcess.this, "Error parsing Bus input: " + ey.getMessage());
                    }
                
                } else if (rb3.isSelected()) { // Add PowerStation
                    if (!fields[0].trim().startsWith("P")) {
                        JOptionPane.showMessageDialog(Resourcess.this, "PowerStation ID must start with 'P' (e.g., P001)");
                        return;
                    }
                    if (fields.length != 8) {
                        JOptionPane.showMessageDialog(Resourcess.this, "Enter 8 comma-separated fields for PowerStation.");
                        return;
                    }

                    try {
                        PowerStation ps = new PowerStation(
                            fields[0].trim(), // ID
                            fields[1].trim(), // Location
                            fields[2].trim(), // Status
                            Integer.parseInt(fields[3].trim()),  // Active hours
                           Double.parseDouble(fields[4].trim()),// Risk prob.
                           Double.parseDouble(fields[5].trim()),// Output rate
                           Integer.parseInt(fields[6].trim()),  // Total energy
                            Double.parseDouble(fields[7].trim()) // Maintenance
                        );
                        CityRepository<PowerStation> powerRepo = new CityRepository<>();
                        if (powerRepo.findById(fields[0].trim()) != null) {
                            JOptionPane.showMessageDialog(Resourcess.this, "A powerstation with this ID already exists.");
                            return;
                        }
                        powerRepo.add(ps);
                        FileHandler.saveObject(ps,"CityResource.ser");
                        JOptionPane.showMessageDialog(Resourcess.this, "PowerStation created successfully!");
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(Resourcess.this, "Error parsing PowerStation input: " + ex.getMessage());
                    }
                
                }else if (rb2.isSelected()) {
    
                    if (!fields[0].trim().startsWith("T")) {
                        JOptionPane.showMessageDialog(Resourcess.this, "Train ID must start with 'T' (e.g., T001)");
                        return;
                    }

                    if (fields.length != 8) {
                        JOptionPane.showMessageDialog(Resourcess.this, "Please enter exactly 8 comma-separated values for Train.");
                        return;
                    }

                    try {
                        train t = new train(
                            fields[0].trim(), // ID
                            fields[1].trim(), // Location
                            fields[2].trim(), // Status
                            Integer.parseInt(fields[3].trim()),  // Passenger count
                            Double.parseDouble(fields[4].trim()),// Fuel cost per km
                            Integer.parseInt(fields[5].trim()),  // Distance
                            fields[6].trim(),                    // Transport type
                            Integer.parseInt(fields[7].trim())                 // Bus mode
                        );

                        CityRepository<train> trainRepo = new CityRepository<>();
                        if (trainRepo.findById(fields[0].trim()) != null) {
                            JOptionPane.showMessageDialog(Resourcess.this, "A Train with this ID already exists.");
                            return;
                        }
                        trainRepo.add(t);
                        FileHandler.saveObject(t,"CityResource.ser");
                        JOptionPane.showMessageDialog(Resourcess.this, "Train added successfully!");

                    } catch (Exception el) {
                        JOptionPane.showMessageDialog(Resourcess.this, "Error processing Train: " + el.getMessage());
                    }
                }else if (rb4.isSelected()) { // Add PowerStation
                    if (!fields[0].trim().startsWith("E")) {
                        JOptionPane.showMessageDialog(Resourcess.this, "PowerStation ID must start with 'P' (e.g., P001)");
                        return;
                    }
                    if (fields.length != 7) {
                        JOptionPane.showMessageDialog(Resourcess.this, "Enter 8 comma-separated fields for PowerStation.");
                        return;
                    }

                    try {
                        EmergencyService eu = new EmergencyService(
                            fields[0].trim(),  // ID
                            fields[1].trim(),  // Location
                            fields[2].trim(),  // Status
                            fields[3].trim(),  // Service Type
                            Double.parseDouble(fields[4].trim()), // Risk Probability
                            Integer.parseInt(fields[5].trim()), // Salary per person
                            Integer.parseInt(fields[6].trim())    // Number of workers
                        );
                        CityRepository<EmergencyService> tRepo = new CityRepository<>();
                        if (tRepo.findById(fields[0].trim()) != null) {
                            JOptionPane.showMessageDialog(Resourcess.this, "A EmergencyUnit with this ID already exists.");
                            return;
                        }
                        tRepo.add(eu);
                        FileHandler.saveObject(eu,"CityResource.ser");

                        JOptionPane.showMessageDialog(Resourcess.this, "PowerStation created successfully!");
                    } catch (Exception ez) {
                        JOptionPane.showMessageDialog(Resourcess.this, "Error parsing PowerStation input: " + ez.getMessage());
                    }
                
                }
                String inputId = inputField.getText().trim();
                ArrayList<Object> n1 = new ArrayList<>();
                    try {
                        FileInputStream fileIn = new FileInputStream("CityResource.ser");
                        ObjectInputStream in = new ObjectInputStream(fileIn);

                        while (true) {
                            try {
                                Object s = in.readObject();
                                n1.add(s);
                            } catch (EOFException eof) {
                                break; 
                            }
                        }

                        in.close();
                        fileIn.close();

                    } catch (IOException | ClassNotFoundException eu) {
                        JOptionPane.showMessageDialog(null,  "error");
                    }                    


                if (rb5.isSelected()) { 
                    if (!inputId.startsWith("B")) {
                        JOptionPane.showMessageDialog(null, "Bus ID must start with 'B' (e.g., B001)");
                        return;
                    }
                   boolean found = false;
                   for(Object oo:n1){
                    if(oo instanceof bus){
                        bus b=(bus)oo;
                        if (b.getResourceId().equalsIgnoreCase(inputId)) {
                            n1.remove(oo);
                            found = true;
                            break;
                        }
                    }
                   }


                    if (found) {
                        FileHandler.overwriteObjects("CityResource.ser",n1);
                        JOptionPane.showMessageDialog(null, "Bus removed successfully!");
                    } else {
                        JOptionPane.showMessageDialog(null, "Bus ID not found.");
                    }

                } else if (rb6.isSelected()) { 
                    if (!inputId.startsWith("T")) {
                        JOptionPane.showMessageDialog(null, "Train ID must start with 'T' (e.g., T001)");
                        return;
                    }

                    
                    boolean found = false;
                   for(Object oo:n1){
                    if(oo instanceof train){
                        train b=(train)oo;
                        if (b.getResourceId().equalsIgnoreCase(inputId)) {
                            n1.remove(oo);
                            found = true;
                            break;
                        }
                    }
                   }
        
                    if (found) {
                        FileHandler.overwriteObjects("CityResource.ser", n1);
                        JOptionPane.showMessageDialog(null, "Train removed successfully!");
                    } else {
                        JOptionPane.showMessageDialog(null, "Train ID not found.");
                   }

                } else if (rb7.isSelected()) { 
                    if (!inputId.startsWith("P")) {
                        JOptionPane.showMessageDialog(null, "PowerStation ID must start with 'P' (e.g., P001)");
                        return;
                    }

                    
                    boolean found = false;
                    for(Object oo:n1){
                    if(oo instanceof PowerStation){
                        PowerStation b=(PowerStation)oo;
                        if (b.getResourceId().equalsIgnoreCase(inputId)) {
                            n1.remove(oo);
                            found = true;
                            break;
                        }
                    }
                   }

                    if (found) {
                        FileHandler.overwriteObjects("CityResource.ser", n1);
                        JOptionPane.showMessageDialog(null, "PowerStation removed successfully!");
                    } else {
                        JOptionPane.showMessageDialog(null, "PowerStation ID not found.");
                    }
        
                } else if (rb8.isSelected()) { 
                    if (!inputId.startsWith("E")) {
                        JOptionPane.showMessageDialog(null, "Emergency Unit ID must start with 'E' (e.g., E001)");
                        return;
                    }

                    
                    boolean found = false;
                    for(Object oo:n1){
                    if(oo instanceof EmergencyService){
                        EmergencyService b=(EmergencyService)oo;
                        if (b.getResourceId().equalsIgnoreCase(inputId)) {
                            n1.remove(oo);
                            found = true;
                            break;
                        }
                    }
                   }
        
                    if (found) {
                        FileHandler.overwriteObjects("CityResource.ser", n1);
                        JOptionPane.showMessageDialog(null, "Emergency Unit removed successfully!");
                    } else {
                       JOptionPane.showMessageDialog(null, "Emergency Unit ID not found.");
                    }
                }
                 
            }
            
        });

        




        setVisible(true);


    }

}
class GridReport extends JFrame{
    public GridReport(){
        setTitle("Grid Report");
        setSize(400, 600);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocation(100, 100);
        getContentPane().setBackground(Color.PINK);

        JLabel j1=new JLabel("Grid REPORTS");
        j1.setBounds(70, 50, 400, 200);
        j1.setForeground(Color.black);
        j1.setFont(new Font("ALgerian", Font.BOLD, 40));; 
        add(j1);

        JLabel j2=new JLabel("Enter the Name of Grid.");
        j2.setBounds(30, 150, 150, 100);
        add(j2);

        JTextField t1=new JTextField();
        t1.setBounds(30, 220, 200, 30);
        t1.setBackground(Color.gray);
        add(t1);

        JButton b1=new JButton("Find");
        b1.setBounds(250, 270, 120, 50);
        b1.setBackground(Color.gray);
        add(b1);
        JTextArea textArea = new JTextArea();

        JScrollPane p1=new JScrollPane(textArea);
        p1.setBounds(30, 350, 500, 200);
        p1.setBackground(Color.white);
        add(p1);

        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                boolean found=false;
                String input = t1.getText();

                ArrayList<SmartGrid> grids = FileHandler.loadObjects("CityResource.ser", SmartGrid.class);
                

                if (grids != null) {
                    for (SmartGrid el : grids) {
                       if (input.equalsIgnoreCase(el.getGridname())) {
                            textArea.setText(el.smartGridReport());
                            found = true;
                        }
                    }
                }

                    
                    if(!found){
                        JOptionPane.showMessageDialog(GridReport.this, "NOt Found");
                    }

                }
            
            
        });

        

        



        setVisible(true);

    }
}
class Maintain extends JFrame{
    public Maintain(){
        setTitle("Maintainace Calculation");
        setSize(400, 400);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocation(100, 100);
        getContentPane().setBackground(Color.PINK);

        JLabel j1=new JLabel("MAINTAINANCE REPORTS");
        j1.setBounds(30,10, 200, 100);
        j1.setForeground(Color.black);
        j1.setFont(new Font("ALgerian", Font.BOLD, 10));; 
        add(j1);



        JTextArea t1=new JTextArea();
        JScrollPane p1=new JScrollPane(t1);
        p1.setBounds(30,70,300,250);
        p1.setBackground(Color.white);
        add(p1);

        ArrayList<CityResource> a1=FileHandler.loadObjects("CityResource.ser", CityResource.class);
        for(CityResource r:a1){
            if(r instanceof bus){

                t1.append("BUS->"+"fuelCostPerKm*distanceCovered : "+r.calculateMaintenanceCost()+ "\n"+"---------------"+"\n");
            }
            if(r instanceof train){
                t1.append("TRAIN->"+"fuelCostPerKm*distanceCovered : "+r.calculateMaintenanceCost()+ "\n"+"---------------"+"\n");
            }
            if(r instanceof PowerStation){
                t1.append("POWERST->"+"maintananceCostUnit*totalenergysupplied : "+r.calculateMaintenanceCost()+ "\n"+"---------------"+"\n");
            }
        }


        



        setVisible(true);
        

    }

}
class seeUsageReports extends JFrame{
    public seeUsageReports(){
        setTitle("UsageReports");
        setLocation(100, 100);
        setSize(600, 600);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.PINK);

        JLabel j1=new JLabel("USAGE REPORTS");
        j1.setBounds(70, 50, 400, 200);
        j1.setForeground(Color.black);
        j1.setFont(new Font("ALgerian", Font.BOLD, 40));; 
        add(j1);

        JLabel j2=new JLabel("Enter the ID of Resource.");
        j2.setBounds(30, 150, 150, 100);
        add(j2);

        JTextField t1=new JTextField();
        t1.setBounds(30, 220, 200, 30);
        t1.setBackground(Color.gray);
        add(t1);

        JButton b1=new JButton("Find");
        b1.setBounds(250, 270, 120, 50);
        b1.setBackground(Color.gray);
        add(b1);
        JTextArea textArea = new JTextArea();

        JScrollPane p1=new JScrollPane(textArea);
        p1.setBounds(30, 350, 500, 200);
        p1.setBackground(Color.white);
        add(p1);

        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                boolean found=false;
                if(t1.getText().startsWith("B")||t1.getText().startsWith("T")||t1.getText().startsWith("P")){
                    if(t1.getText().startsWith("B")){
                        ArrayList<bus> power=FileHandler.loadObjects("CityResource.ser", bus.class);
                        for(bus el:power){
                            if(t1.getText().equalsIgnoreCase(el.getResourceId())){
                                textArea.setText(el.generateUsageReport());
                                found=true;
                                break;
                            }

                        }
                    }
                    if(t1.getText().startsWith("T")){
                        ArrayList<train> power=FileHandler.loadObjects("CityResource.ser", train.class);
                        for(train el:power){
                            if(t1.getText().equalsIgnoreCase(el.getResourceId())){
                                textArea.setText(el.generateUsageReport());
                                found=true;
                                break;
                            }

                        }
                    }
                    if(t1.getText().startsWith("P")){
                        ArrayList<PowerStation> power=FileHandler.loadObjects("CityResource.ser", PowerStation.class);
                        for(PowerStation el:power){
                            if(t1.getText().equalsIgnoreCase(el.getResourceId())){
                                textArea.setText(el.generateUsageReport());
                                found=true;
                                break;
                            }

                        }
                    }
                    if(!found){
                        JOptionPane.showMessageDialog(seeUsageReports.this, "NOt Found");
                    }

                }else{
                   JOptionPane.showMessageDialog(seeUsageReports.this, "Must Start with B,T or P"); 
                }
            }
            
        });


        setVisible(true);
    }


}
class seeResource extends JFrame{
    public seeResource(){
        setTitle("Resources.");
        setSize(600, 600);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocation(100, 100);
        getContentPane().setBackground(Color.PINK);



        JButton b1 = new JButton("BUS");
        b1.setBounds(30, 50, 150, 30); 
        b1.setBackground(new Color(106, 27, 154));
        b1.setForeground(Color.WHITE); 
        add(b1);

        JButton b2 = new JButton("TRAIN");
        b2.setBounds(220, 50, 150, 30);
        b2.setBackground(new Color(106, 27, 154));
        b2.setForeground(Color.WHITE); 
        add(b2);

        JButton b3 = new JButton("POWER STATIONS");
        b3.setBounds(30, 110, 150, 30);
        b3.setBackground(new Color(106, 27, 154));
        b3.setForeground(Color.WHITE); 
        add(b3);

        JButton b4 = new JButton("EMERGENCY CENTERS");
        b4.setBounds(220, 110, 150, 30);
        b4.setBackground(new Color(106, 27, 154));
        b4.setForeground(Color.WHITE); 
        add(b4);
        DefaultTableModel model = new DefaultTableModel();
        

        JTable t1=new JTable(model);
        t1.setBackground(new Color(30, 30, 30));
        t1.setForeground(Color.WHITE);
        t1.setGridColor(Color.GRAY);
        

        t1.getTableHeader().setBackground(new Color(50, 0, 100));
        t1.getTableHeader().setForeground(Color.WHITE);



        JScrollPane scroll = new JScrollPane(t1);
        
        scroll.setBounds(30,200,530,100);

        b3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                model.addColumn("Power ID");
                model.addColumn("Location");
                model.addColumn("Status");
                model.addColumn("Activehours");
                model.addColumn("Probablityfactor");
                model.addColumn("Outputrate");
                model.addColumn("MaintananceCostUnit");
                model.addColumn("Totalenergysupplied");
                ArrayList<PowerStation> power=FileHandler.loadObjects("CityResource.ser", PowerStation.class);
                for (PowerStation el : power) {
                    model.addRow(new Object[]{
                        el.getResourceId(),
                        el.getlocation(),
                        el.getstatus(),
                        el.getActivehours(),
                        el.getProbablityfactor(),
                        el.getOutputrate(),
                        el.getMaintananceCostUnit(),
                        el.getTotalenergysupplied()
                    });
                    
                }
                
            }
        });
        add(scroll);
        DefaultTableModel model1 = new DefaultTableModel();
        JTable t2=new JTable(model1);
        t2.setBackground(new Color(30, 30, 30));
        t2.setForeground(Color.WHITE);
        t2.setGridColor(Color.GRAY);
        

        t2.getTableHeader().setBackground(new Color(50, 0, 100));
        t2.getTableHeader().setForeground(Color.WHITE);



        JScrollPane scroll1 = new JScrollPane(t2);
        
        scroll1.setBounds(30,300,530,100);
        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                model1.addColumn("Bus ID");
                model1.addColumn("Location");
                model1.addColumn("Status");
                model1.addColumn("PassengerCount");
                model1.addColumn("FuelCostPerKm");
                model1.addColumn("DistanceCovered");
                model1.addColumn("Model");
                model1.addColumn("Maxspeed");
                ArrayList<bus> power=FileHandler.loadObjects("CityResource.ser", bus.class);
                for (bus el : power) {
                    model1.addRow(new Object[]{
                        el.getResourceId(),
                        el.getlocation(),
                        el.getstatus(),
                        el.getpassengercount(),
                        el.getFuelCostPerKm(),
                        el.getDistanceCovered(),
                        el.getModel(),
                        el.getMaxspeed()
                    });
                    
                }
                
            }
        });
        add(scroll1);
        DefaultTableModel model2 = new DefaultTableModel();
        JTable t3=new JTable(model2);
        t3.setBackground(new Color(30, 30, 30));
        t3.setForeground(Color.WHITE);
        t3.setGridColor(Color.GRAY);
        

        t3.getTableHeader().setBackground(new Color(50, 0, 100));
        t3.getTableHeader().setForeground(Color.WHITE);



        JScrollPane scroll2 = new JScrollPane(t3);
        
        scroll2.setBounds(30,400,530,100);
        b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                model2.addColumn("Train ID");
                model2.addColumn("Location");
                model2.addColumn("Status");
                model2.addColumn("PassengerCount");
                model2.addColumn("FuelCostPerKm");
                model2.addColumn("DistanceCovered");
                model2.addColumn("NumofCarriages");
                
                ArrayList<train> power=FileHandler.loadObjects("CityResource.ser", train.class);
                for (train el : power) {
                    model2.addRow(new Object[]{
                        el.getResourceId(),
                        el.getlocation(),
                        el.getstatus(),
                        el.getpassengercount(),
                        el.getFuelCostPerKm(),
                        el.getDistanceCovered(),
                        el.getNumofCarriages()
                        
                    });
                    
                }
                
            }
        });
        add(scroll2);
        DefaultTableModel model3 = new DefaultTableModel();
        JTable t4=new JTable(model3);
        t4.setBackground(new Color(30, 30, 30));
        t4.setForeground(Color.WHITE);
        t4.setGridColor(Color.GRAY);
        

        t4.getTableHeader().setBackground(new Color(50, 0, 100));
        t4.getTableHeader().setForeground(Color.WHITE);



        JScrollPane scroll3 = new JScrollPane(t4);
        
        scroll3.setBounds(30,500,530,100);
        b4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                model3.addColumn("EmerST ID");
                
                model3.addColumn("Location");
                model3.addColumn("Status");
                model3.addColumn("NoOfWorkers");
                model3.addColumn("Servicetype");
                model3.addColumn("Riskprobability");
                model3.addColumn("Salaryperperson");
                
                ArrayList<EmergencyService> power=FileHandler.loadObjects("CityResource.ser", EmergencyService.class);
                for (EmergencyService el : power) {
                    model3.addRow(new Object[]{
                        el.getResourceId(),
                        el.getlocation(),
                        el.getstatus(),
                        el.getNoOfWorkers(),
                        el.getServicetype(),
                        el.getRiskprobability(),
                        el.getSalaryperperson()
                        
                    });
                    
                }
                
            }
        });
        add(scroll3);





        setVisible(true);

    }

        
}
  