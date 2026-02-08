import java.io.*;
import java.util.ArrayList;

interface  Alterable{
     void sendEmergencyAlert();
}
interface Reportable{
    String generateUsageReport();
}

abstract class CityResource implements  Serializable{
    protected String resourceId;
    protected String location;
    protected String status;
    public CityResource(String id,String l,String s){
        if(s.equalsIgnoreCase("active")||s.equalsIgnoreCase("inactive")){
            resourceId=id;
            location=l;
            status=s;
        }else{
           throw new IllegalArgumentException("Invalid Input.\nTry Again");
        }
    }

    public boolean matchids(String i){
        if(this.resourceId==i){
            return true;
        }else{
            return false;
        }
    }
    public void setlocation(String l){
        this.location=l;
    }
    public void setstatus(String s){
        this.status=s;
    }
    public String getlocation(){
        return location;
    }
    public String getstatus(){
        return status;
    }
    public void setid(String n){
        this.resourceId=n;
    }
    public String getResourceId() {
        return resourceId;
    }
    abstract double calculateMaintenanceCost();

    public String toString(){
                return(getClass().getSimpleName()+"Resource ID: "+resourceId+"|"+
                            "Location: "+location+"|"+
                            "Status: "+status);
    }
}

abstract class TransportUnit extends CityResource implements Reportable ,Serializable  {
    protected int passengerCount;         
    protected double fuelCostPerKm;       
    protected double distanceCovered;     
    protected String type;               
    public TransportUnit(String id,String l,String s,int p,double f,double d,String t){
        super(id,l,s);
        if(p>0 && f>0 && d>0 && (t.equalsIgnoreCase("buses")|| t.equalsIgnoreCase("trains"))){
            this.passengerCount=p;
            this.fuelCostPerKm=f;
            this.distanceCovered=d;
            this.type=t;
        }else{
            throw new IllegalArgumentException("Invalid Input.\nTry Again");
        }
    }
    @Override
    public double calculateMaintenanceCost(){
        double val=fuelCostPerKm*distanceCovered;
        return val;
    }
    @Override
    public String toString(){
        return super.toString()+"\n"+"Transport Type: "+type+"|"+
                "Total Passengers: "+passengerCount+"|"+
                "Total Distance Covered: "+distanceCovered+"|"+
                "Fuel Cost per Kg: "+fuelCostPerKm;
    }
    public int getpassengercount(){
        return passengerCount;
    }
    public String gettype(){
        return type;
    }
    public double getFuelCostPerKm() {
        return fuelCostPerKm;
    }
    public double getDistanceCovered() {
        return distanceCovered;
    }

    abstract void operate();

    
    public String generateUsageReport() {
        String report =
            "------Transport Unit Resource Usage Report------\n" +
            "Resource Id: " + resourceId + "\n" +
            "Location: " + location + "\n" +
            "Status: " + status + "\n" +
            "Total Passengers: " + passengerCount + "\n" +
            "Total Distance Covered: " + distanceCovered + "\n" +
            "Fuel Price Per Km: " + fuelCostPerKm + "\n" +
            "Transport Type: " + type + "\n" +
            "Estimated Fuel Cost: " + calculateMaintenanceCost() + "\n" +
            "-------------------------------------------------\n";
    
        return report;
    }

}
class bus extends TransportUnit implements  Serializable{
    private String model;
    private int maxspeed;
    public bus(String id,String l,String s,int p,double f,double d,String t,String mo,int m){
        super(id, l, s, p, f, d, t);
        if(m>0){
            this.model=mo;
            this.maxspeed=m;
        }else{
            throw new IllegalArgumentException("Enter correctly speed value:");
        }
    }
    public String getModel() {
        return model;
    }
    public int getMaxspeed() {
        return maxspeed;
    }
    @Override
    public void operate(){
        
        System.out.println("Bus Id: "+resourceId);
        System.out.println("Bus Model: "+model);
        System.out.println("Max speed of bus: "+maxspeed);
        System.out.println("Total passenger count: "+passengerCount);
        System.out.println("-----------------------------");
    }
    @Override
    public String toString(){
        return super.toString()+"Max speed: "+maxspeed+"|"+
        "Bus Model: "+model;
    }
}

class train extends TransportUnit implements  Serializable{
    private int NumofCarriages;
    public train(String id,String l,String s,int p,double f,double d,String t,int num){
        super(id, l, s, p, f, d, t);
        if(num>0){
            this.NumofCarriages=num;
        }else{
            throw new IllegalArgumentException("Enter correct value: ");
        }
    }
    public int getNumofCarriages() {
        return NumofCarriages;
    }

    
 
    public void operate(){
       System.out.println("Train Id: "+resourceId);
       System.out.println("Total passenger count: "+passengerCount);
       System.out.println("Number of carriages: " +NumofCarriages);
       System.out.println("--------------------------------------");
    }
    @Override
    public String toString(){
        return super.toString()+"Number of Carriages: "+NumofCarriages;
    }
}
class PowerStation extends CityResource implements Alterable,Reportable,Serializable{
    private int activehours;
    private double probablityfactor;
    private double outputrate;
    private double maintananceCostUnit;
    private double totalenergysupplied;
    public PowerStation(String id,String l,String s,int a,double p,double m,double o,double t){
        super(id, l, s);
        if(a>0 && (p>0.0 && p<1.0)&& o>0 && t>0 && m>0 ){
            this.activehours=a;
            this.probablityfactor=p;
            this.outputrate=o;
            this.totalenergysupplied=t;
            this.maintananceCostUnit=m;
        }else{
            throw new IllegalArgumentException("Invalid Input.\nTry Again");
        }
    }
    public int getActivehours() {
        return activehours;
    }
    public double getMaintananceCostUnit() {
        return maintananceCostUnit;
    }
    public double getOutputrate() {
        return outputrate;
    }
    public double getProbablityfactor() {
        return probablityfactor;
    }
    public double getTotalenergysupplied() {
        return totalenergysupplied;
    }
    
    @Override
    public double calculateMaintenanceCost(){
        return maintananceCostUnit*totalenergysupplied;
    }
    @Override
    public String toString(){
        return super.toString()+"Active hours: "+activehours+"\n|"+
        "Probablity Factor"+probablityfactor+"\n|"+"Output Rate: "+outputrate+"\n|"+
        "Total Energy Supplied: "+totalenergysupplied;
    }
    @Override
    public void sendEmergencyAlert(){
        if(probablityfactor >0.5){
            System.out.println("-------Emergency ALert-------");
            System.out.println("Resource ID: "+resourceId);
            System.out.println("Power Outage Detected At Location: "+location);
            System.out.println("Current Status: "+status);
            System.out.println("High Risk Propability: "+probablityfactor);
            System.out.println("-----Dispatching Units Now-----");
        }
    }
    public void setOutputrate(double outputrate) {
        this.outputrate = outputrate;
    }
    
    public String generateUsageReport() {
        String report =
            "------Power Usage Report------\n" +
            "Resource ID: " + resourceId + "\n" +
            "Location Found: " + location + "\n" +
            "Current Status: " + status + "\n" +
            "Risk Probability: " + probablityfactor + "\n" +
            "Total Maintenance Cost Spent: " + calculateMaintenanceCost() + "\n" +
            "Total Energy Supplied: " + totalenergysupplied + "\n" +
            "Total Output Rate: " + outputrate + "\n" +
            "Total Active Hours Duration: " + activehours + "\n" +
            "----------------------------------\n";

        return report;
    }

}

class EmergencyService extends CityResource implements Alterable ,Serializable{
    private String servicetype;
    private double riskprobability;
    private int noOfWorkers;
    private int salaryperperson;
    public EmergencyService(String id,String l,String s,String ser,double rp,int n,int spp){
        super(id, l, s);
        if((rp>0.0 && rp<1.0) && n>0 && spp>0 && (ser.equalsIgnoreCase("police") || ser.equalsIgnoreCase("fire brigade"))){
            this.servicetype=ser;
            this.riskprobability=rp;
            this.salaryperperson=spp;
            this.noOfWorkers=n;
        }else{
            throw new IllegalArgumentException("Invalid Arguments\nTry Again");
        }
    }
    public String checkrisk(double rp){
        if(rp>0.5){
            return "HIGH RISK";
        }else{
            return "NORMAL";
        }
    }
    public int getNoOfWorkers() {
        return noOfWorkers;
    }
    public String getServicetype() {
        return servicetype;
    }
    public double getRiskprobability() {
        return riskprobability;
    }
    public int getSalaryperperson() {
        return salaryperperson;
    }
    public double calculateMaintenanceCost(){
        return noOfWorkers*salaryperperson;
    }
    @Override
    public void sendEmergencyAlert(){
        System.out.println("-------Emergency Service Report--------");
        System.out.println("Resource ID: "+resourceId);
        System.out.println("Location: "+location);
        System.out.println("Current Status: "+status);
        System.out.println("Services Type: "+servicetype);
        System.out.println("Total No Of Workers Availasable: "+noOfWorkers);
        System.out.println("Current Risk Condition: "+checkrisk(this.riskprobability));
        System.out.println("------------------------------------------");
    }
    @Override
    public String toString(){
        return super.toString()+"\nTotal No Of Workers Available: "+noOfWorkers+"\nServices Type: "+servicetype+"\nSalaray per Employee: "+salaryperperson+"Risk Propability: "+riskprobability;
    }
}

class ResourceHub{
    private String Hubname;
    private ArrayList<TransportUnit> tunits;
    public ResourceHub(String n){
        this.Hubname=n;
        tunits=new ArrayList<>();
    }
    

    public ArrayList<TransportUnit> getTunits() {
    return tunits;
}

    
    public void addunit(TransportUnit t) {
    tunits.add(t);
}

    public String gethubname(){
        return Hubname;
    }
    public void removetunits(TransportUnit t){
        if(!matchingids(t.resourceId)){
            System.out.println("Resource ID does not exists.\nFailed to remove the unit.");
            return;
        }
        tunits.remove(t);
    }
    

    public boolean matchingids(String id) {
    for (TransportUnit t : tunits) {
        if (t.getResourceId().equalsIgnoreCase(id)) {
            return true;
        }
    }
    return false;
}


    public void setlocationbyid(String n,String l){
        boolean result=false;
        for(int i=0;i<tunits.size();i++){
            if(tunits.get(i).matchids(n)){
                this.tunits.get(i).setlocation(l);
                result=true;
                break;
            }
        }
        if(!result){
            System.out.println("Sorry, Given ID does not exists.\nTry Again.");
        }
    }

    public void setstatus(String n,String s){
        boolean result=false;
        for(int i=0;i<tunits.size();i++){
            if(tunits.get(i).matchids(n)){
                this.tunits.get(i).setstatus(s);
                result=true;
                break;
            }
        }
        if(!result){
            System.out.println("Sorry, Given ID does not exists.\nTry Again.");
        }
    }

    public void getlocationbyid(String n){
        boolean found=false;
        for(int i=0;i<tunits.size();i++){
            if(tunits.get(i).matchids(n)){
                System.out.println(this.tunits.get(i).getlocation());
                found=true;
                break;
            }
        }
        if(!found){
            System.out.println("Sorry, Given ID does not exists.\nTry Again.");
        }
    }

    public void getstatusbyid(String n){
        boolean found=false;
        for(int i=0;i<tunits.size();i++){
            if(tunits.get(i).matchids(n)){
                System.out.println(this.tunits.get(i).getstatus());
                found=true;
                break;
            }
        }
        if(!found){
            System.out.println("Sorry, Given ID does not exists.\nTry Again.");
        }
    }

    public void setidbymatching(String n,String newid){
        boolean found=false;
        for(int i=0;i<tunits.size();i++){
            if(tunits.get(i).matchids(n)){
                this.tunits.get(i).setid(newid);
                found=true;
                break;
            }
        }
        if(!found){
            System.out.println("Sorry, Given ID does not exists.\nTry Again.");
        }
    }
    public void displayunits(){
        System.out.println("--------Details of Resource Hub "+Hubname+" Transport Units -------");
        if(tunits.isEmpty()){
            System.out.println("No units available");
        }else{
            for(int i=0;i<tunits.size();i++){
                System.out.println("UNIT: "+(i+1));
                System.out.println(tunits.get(i).toString());
            }
        }
    }

    
}

class CityZone implements Serializable{
    private int zoneId;
    private String zoneName;
    public ArrayList<ResourceHub> reshubs;
    public CityZone(int i,String n){
        if(i>0){
            this.zoneId=i;
            this.zoneName=n;
            reshubs=new ArrayList<>();
        }
    }
    public void addresourcehub(ResourceHub r){
        reshubs.add(r);
    }
    public void removehub(ResourceHub r){
        reshubs.remove(r);
    }
    public void displayallhubs(){
        System.out.println("-------Details of City Zone "+zoneName+"'s Resource Hubs-----------");
        if(reshubs.isEmpty()){
            System.out.println("Not Available any Hubs right now...");
        }else{
            for(int i=0;i<reshubs.size();i++){
                System.out.println("Resource Hub "+(i+1));
                System.out.println(reshubs.get(i).toString());
            }
        }
    }
}

class consumer implements Serializable{
    protected String consumername;
    private String consumerid;
    private String consumertype;
    private int energyconsumed;
    public consumer(String n,String i,String t,int cec){
        if( cec>0){
            this.consumerid=i;
            this.consumername=n;
            this.consumertype=t;
            this.energyconsumed=cec;
        }else{
            throw new IllegalArgumentException("Invalid input.\nTry Again.");
        }
    }

    public void addnewconsumedenergy(int c){
        if(c>0){
            this.energyconsumed+=c;
        }else{
            throw new IllegalArgumentException("Invalid input.\nTry Again.");
        }
    }

    public void setconsumerid(String i){
       
            this.consumerid=i;
    }
    public boolean matchconsumerid(String id){
        if(this.consumerid==id){
            return true;
        }else{
            return false;
        }
    }
    public void setconsumername(String n){
        this.consumername=n;
    }
    
    public void setconsumertype(String t){
        if(t.equalsIgnoreCase("household")|| t.equalsIgnoreCase("industry")){
            this.consumertype=t;
        }else{
            System.out.println("Invalid Input.\nTry Again.");
        }
    }
    public String getconsumerid(){
        return consumerid;
    }
    public String getconsumername(){
        return consumername;
    }
    public String gettype(){
        return consumertype;
    }
    public double getenergyconsumed(){
        return energyconsumed;
    }
    public void displayall(){
        System.out.println("-----------Consumer Details----------");
        System.out.println("Consumer-ID: "+consumerid);
        System.out.println("Consumer-Name: "+consumername);
        System.out.println("Consumer-Type: "+consumertype);
        System.out.println("Total Consumed Energy: "+energyconsumed);
        System.out.println("---------------------------------------");
    }
}

class HouseholdConsumer extends consumer{
    private String address;
    public HouseholdConsumer(String n,String i,double ce,String t,int cec,String ad){
        super(n, i,t,cec);
        this.address=ad;
    }
    public String getaddress(){
        return address;
    }
    public void setaddress(String add){
        this.address=add;
    }
    @Override
    public void displayall(){
        super.displayall();
        System.out.println("Address: "+address);
    }
}
class IndustryConsumer extends consumer{
    private int numofmachines;
    public IndustryConsumer(String n,String i,double ce,String t,int cec,int num){
        super(n, i,t,cec);
        if(num>0){
            this.numofmachines=num;
        }else{
            throw new IllegalArgumentException("Invaid Input.\nTry Again.");
        }
    }
    public void setnumofmachines(int n){
        if(n>0){
            this.numofmachines=n;
        }else{
            throw new IllegalArgumentException("Invaid Input.\nTry Again.");
        }
    }
    public int getnumofmachines(){
        return numofmachines;
    }
    public void displayall(){
        super.displayall();
        System.out.println("Total Number Of Machines: "+numofmachines);
    }
}


class SmartGrid implements Serializable{  
    private static ArrayList<consumer> consumerlist;
    private static ArrayList<PowerStation>powerstationlist;
    public static ArrayList<SmartGrid>Gridd=new ArrayList<>();
    private double gridefficiency;
    public static double totalEnergyConsumedAcrossAllGrids = 0.0;
    private int responsetime;
    private String gridname;
    public SmartGrid(double ge,int r,String gn){
        if((ge>0.0 && ge<1.0) && r>0){
            this.gridefficiency=ge;
            this.responsetime=r;
            this.gridname=gn;
            this.powerstationlist=new ArrayList<>();
            this.consumerlist=new ArrayList<>();
            
            
        }else{
            throw new IllegalArgumentException("Invaid Input.\nTry Again.");
        }
    }
    public String getGridname() {
        return gridname;
    }
    public static ArrayList<consumer> getConsumerlist() {
        return consumerlist;
    }
    
    public static boolean findconsumerexistance(String id){
        for(int i=0;i<consumerlist.size();i++){
            if(consumerlist.get(i).matchconsumerid(id)){
                return true;
            }
        }
        return false;
    }

    public void setconsumerid(String prev,String newid){
        boolean result=false;
        for(int i=0;i<consumerlist.size();i++){
            if(consumerlist.get(i).matchconsumerid(prev)){
                this.consumerlist.get(i).setconsumerid(newid);
                result=true;
                break;
            }
        }
        if(!result){
            throw new IllegalArgumentException("This ID does not exists.");
        }
    }
   
    public static void addconsumer(consumer c){
        if(findconsumerexistance(c.getconsumerid())){
            System.out.println("This ID already exists.\nTry Again");
        }else{
            consumerlist.add(c); 
             totalEnergyConsumedAcrossAllGrids+=c.getenergyconsumed();  
        }
    }

    public static boolean removeconsumer(String id) {
    for (int i = 0; i < consumerlist.size(); i++) {
        if (consumerlist.get(i).getconsumerid().equalsIgnoreCase(id)) {
            consumerlist.remove(i);
            return true;
        }
    }
    return false;
}

    public static boolean findpowerstation(String id){
        for(int i=0;i<powerstationlist.size();i++){
            if(powerstationlist.get(i).matchids(id)){
                return true;
            }
        }
        return false;
    }

    public double overallenergyconsumed(){
        double total=0.0;
        if(consumerlist.isEmpty()){
            System.out.println("No Consumer Available.\nZero Energy Usage.");
        }else{
            for(int i=0;i<consumerlist.size();i++){
                total+=consumerlist.get(i).getenergyconsumed();
            }
            

        }
        return total;
    }

    public double overallenergysupplied(){
        double total=0.0;
        if(powerstationlist.isEmpty()){
            System.out.println("No Power Stations Available.\nZero Energy Supplied.");
        }else{
            for(PowerStation p:powerstationlist){
                total+=p.getTotalenergysupplied();
            }
        }
        return total;
    }

    public double getNetEnergyAvailable(){
        double net=overallenergysupplied()-overallenergyconsumed();
        return net;
    }

    public String isEnergyBalanced(){
        if(getNetEnergyAvailable()>=0){
            return "Status:: Balanced";
        }else{
            return "Status:: Inbalanced";
        }
    }

    public static void addpowerstation(PowerStation p){
        if(findpowerstation(p.resourceId)){
            System.out.println("This ID already exists.\nTry Again.");
        }else{
            powerstationlist.add(p);
        }
    }

    public boolean removepowerstation(String id) {
    PowerStation toRemove = null;

    for (PowerStation p : powerstationlist) {
        if (p.getResourceId().equalsIgnoreCase(id)) {
            toRemove = p;
            break;
        }
    }

    if (toRemove != null) {
        powerstationlist.remove(toRemove);
        return true;
    }

    return false;
}


    public String toString(){
        return super.toString()+ "----- SmartGrid Status for " + gridname + " -----\n"+"|"+"Grid Efficiency: "+gridefficiency+"|"+
        "Grid Name: "+gridname+"|"+"Response Time: "+responsetime+"|"+
           "Total Energy Supplied: " + overallenergysupplied() + " kWh\n" +"|"+
           "Total Energy Consumed: " + overallenergyconsumed() + " kWh\n" +"|"+
           "Net Energy Available: " + getNetEnergyAvailable() + " kWh\n" +"|"+
           isEnergyBalanced() + "\n" +
           "--------------------------------------------";
}

    public String smartGridReport() {
    String report = "--------Details of SmartGrid " + gridname + "'s Consumers----------\n";

    if (consumerlist.isEmpty()) {
        report += "No consumers available.\n";
    } else {
        for (int i = 0; i < consumerlist.size(); i++) {
            report += "Consumer: " + (i + 1) + "\n";
            report += consumerlist.get(i).toString() + "\n"; // Assuming displayall() returns a String
        }
    }

    report += "----------Details of SmartGrid " + gridname + "'s Power Stations----------\n";

    if (powerstationlist.isEmpty()) {
        report += "No power station available.\n";
    } else {
        for (int i = 0; i < powerstationlist.size(); i++) {
            report += "Power Station: " + (i + 1) + "\n";
            report += powerstationlist.get(i).toString() + "\n";
        }
    }

    return report;
}

}
class CityRepository<T extends CityResource > implements Serializable {
    

    private ArrayList<T> resources = new ArrayList<>();

    public void add(T resource) {
        resources.add(resource);
    }

    public boolean  remove(String resourceID) {
        for (T res : resources) {
            if (res.getResourceId().equals(resourceID)){
                resources.remove(res);
                return true;
            } 
        }
        return false;
       
        
    }

    public ArrayList<T> getAll() {
        return resources;
    }

    public T findById(String id) {
        for (T res : resources) {
            if (res.getResourceId().equals(id)) return res;
        }
        return null;
    }

 
    public String describeResources() {
        String result = "CityRepository Resources:\n";
        for (T res : resources) {
            result += "ID: " + res.getResourceId()
            + ", Location: " + res.getlocation()
            + ", Status: " + res.getstatus()
            + "\n";
        }
        return result;
    }

}

class FileHandler {

    // Append a single object to file ( one by one)
    public static  boolean saveObject(Object object, String filename) {
        boolean append = new File(filename).exists();

        try (FileOutputStream fos = new FileOutputStream(filename, true);
             ObjectOutputStream oos = append
                     ? new AppendableObjectOutputStream(fos)
                     : new ObjectOutputStream(fos)) {

            oos.writeObject(object);
            System.out.println("Saved object to " + filename);
            return true;
            
        } catch (IOException e) {
            System.err.println("Error saving object: " + e.getMessage());
            return false;
        }
    }
    public static void overwriteObjects(String filename, ArrayList<Object> objects) {
    try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
        for (Object obj : objects) {
            if(obj instanceof bus){
                bus b=(bus)obj;
                oos.writeObject(b);
            }if(obj instanceof train){
                train b=(train)obj;
                oos.writeObject(b);
            }if(obj instanceof PowerStation){
                PowerStation b=(PowerStation)obj;
                oos.writeObject(b);
            }if(obj instanceof bus){
                EmergencyService b=(EmergencyService)obj;
                oos.writeObject(b);
            }if(obj instanceof SmartGrid){
                SmartGrid b=(SmartGrid)obj;
                oos.writeObject(b);
            }if(obj instanceof CityZone){
                CityZone b=(CityZone)obj;
                oos.writeObject(b);
            }
            
        }
    } catch (IOException e) {
        System.err.println("Error writing to file: " + e.getMessage());
    }
}

    



    // Load all objects from file (read back one by one)
    public static <T extends Serializable> ArrayList<T> loadObjects(String filename, Class<T> clazz) {
        ArrayList<T> resource = new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            while (true) {
                try {
                    Object obj = ois.readObject();
                    if (clazz.isInstance(obj)) {
                        resource.add(clazz.cast(obj));
                    }
                } catch (EOFException eof) {
                    break; // Reached end of file safely
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading object: " + e.getMessage());
        }

        return resource;
    }
    public static ArrayList<Object> getAll( ){
        ArrayList<Object> n1 = new ArrayList<>();
                    try {
                        FileInputStream fileIn = new FileInputStream("CityResource.ser");
                        ObjectInputStream in = new ObjectInputStream(fileIn);

                        while (true) {
                            try {
                                Object s = in.readObject();
                                n1.add(s);
                            } catch (EOFException eof) {
                                break; // reached end of file
                            }
                        }

                        in.close();
                        fileIn.close();
                        return n1;

                    } catch (IOException | ClassNotFoundException eu) {
                        
                    }   
                    
                    return n1;

    }
    

    // Custom ObjectOutputStream that doesn't write header if appending
    static class AppendableObjectOutputStream extends ObjectOutputStream {
        public AppendableObjectOutputStream(OutputStream out) throws IOException {
            super(out);
        }

        @Override
        protected void writeStreamHeader() throws IOException {
            reset(); // Don't write new header
        }
    }
}

public class backend{
    public static ArrayList<CityResource> resource = new ArrayList<>();
    public static ArrayList<PowerStation> power = new ArrayList<>();
    public static void main(String[] args) {

        // Example buses
    //     bus b1 = new bus("B001", "Zone A", "active", 50, 4.5, 120, "buses", "Volvo", 100);
    //     bus b2 = new bus("B002", "Zone B", "inactive", 30, 3.8, 90, "buses", "Mercedes", 95);

    //     train t1 = new train("T001", "Zone C", "active", 200, 6.0, 300, "trains", 12);
    //     train t2 = new train("T002", "Zone D", "active", 150, 5.5, 250, "trains", 10);

    //        PowerStation ps1 = new PowerStation("P001", "Station A", "active", 20, 0.6, 1.2, 500, 1000);
    //      PowerStation ps2 = new PowerStation("P002", "Station B", "inactive", 15, 0.4, 1.0, 400, 800);

    //       EmergencyService es1 = new EmergencyService("E001", "Central", "active", "police", 0.7, 10, 25000);
    //      EmergencyService es2 = new EmergencyService("E002", "North", "inactive", "fire brigade", 0.3, 8, 20000);
    //     SmartGrid my = new SmartGrid(0.85, 5, "GreenCityGrid");
    //     HouseholdConsumer hc = new HouseholdConsumer(
    //         "Ali Khan",            // Name
    //         "HC101",               // ID
    //         500.0,                 // (unused ce param in your constructor)
    //         "Household",           // Type
    //         300,                   // Consumed energy
    //         "Model Town, Lahore"   // Address
    //     );
    //     my.addconsumer(hc);


        
    //     resource.add(b1);
    //     resource.add(b2);
    //     resource.add(t1);
    //     resource.add(t2);
    //     power.add(ps1);
    //     power.add(ps2);
    //     resource.add(es1);
    //     resource.add(es2); 
    //     for (PowerStation el :power) {
    //         System.out.println(el);
    //     }
    //     FileHandler.saveObject(b1,"CityResource.ser");
    //     FileHandler.saveObject(ps1,"CityResource.ser");
    //     FileHandler.saveObject(ps2,"CityResource.ser");
    //     FileHandler.saveObject(t2,"CityResource.ser");
    //     FileHandler.saveObject(es2,"CityResource.ser");
    //     FileHandler.saveObject(my,"CityResource.ser");
    // //    ArrayList<PowerStation> units = FileHandler.loadObjects("CityResource.ser",PowerStation.class);
    // //    for (CityResource elem : units) {
    // //     System.out.println(elem.getResourceId());


           
    // //    }
        



       
       new frontendgui();

       
        
        
    }
}