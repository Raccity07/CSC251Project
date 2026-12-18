import java.util.Scanner;

   public class Project_Ryan_Cook {
      
      public static void main(String[] args){
         Scanner keyboard = new Scanner(System.in);
         
         System.out.print("Please enter the Policy Pumber: ");
         int policyNumber = Integer.parseInt(keyboard.nextLine().trim());
         
         System.out.print("Please enter the Provider Name: ");
         String providerName = keyboard.nextLine();
         
         System.out.print("Please enter the Policyholder's First Name: ");
         String firstName = keyboard.nextLine();
         
         System.out.print("Please enter the Policyholder's Last Name: ");
         String lastName = keyboard.nextLine();
         
         System.out.print("Please enter the Policyholder's Age: ");
         int age = Integer.parseInt(keyboard.nextLine().trim());
         
         System.out.print("Please enter the Policyholder's Smoking Status (smoker/non-smoker): ");
         String smokingStatus = keyboard.nextLine().trim();

         System.out.print("Please enter the Policyholder's Height (in inches): ");
         double height = Double.parseDouble(keyboard.nextLine().trim());

         System.out.print("Please enter the Policyholder's Weight (in pounds): ");
         double weight = Double.parseDouble(keyboard.nextLine().trim());

         Policy policy = new Policy(policyNumber, providerName, firstName, lastName, age, smokingStatus, height, weight);

         System.out.println();
         System.out.println("Policy Number: " + policy.getPolicyNumber());
         System.out.println("Provider Name: " + policy.getProviderName());
         System.out.println("Policyholder's First Name: " + policy.getFirstName());
         System.out.println("Policyholder's Last Name: " + policy.getLastName());
         System.out.println("Policyholder's Age: " + policy.getAge());
         System.out.println("Policyholder's Smoking Status: " + policy.getSmokingStatus());
         System.out.printf("Policyholder's Height: %.1f inches%n", policy.getHeight());
         System.out.printf("Policyholder's Weight: %.1f pounds%n", policy.getWeight());
         System.out.printf("Policyholder's BMI: %.2f%n", policy.calculateBMI());
         System.out.printf("Policy Price: $%.2f%n", policy.calculatePrice());

         keyboard.close();
    }
}

class Policy {
   

   private int policyNumber;
   private String providerName;
   private String firstName;
   private String lastName;
   private int age;
   private String smokingStatus;   
   private double height;          
   private double weight;          

   public Policy() {
       policyNumber = 0;
       providerName = "";
       firstName = "";
       lastName = "";
       age = 0;
       smokingStatus = "non-smoker";
       height = 0.0;
       weight = 0.0;
   }

   public Policy(int policyNumber, String providerName, String firstName, String lastName, int age, String smokingStatus, double height, double weight) {
       
       this.policyNumber = policyNumber;
       this.providerName = providerName;
       this.firstName = firstName;
       this.lastName = lastName;
       this.age = age;
       this.smokingStatus = smokingStatus;
       this.height = height;
       this.weight = weight;
   }
   

   public int getPolicyNumber() { return policyNumber; }
   public String getProviderName() { return providerName; }
   public String getFirstName() { return firstName; }
   public String getLastName() { return lastName; }
   public int getAge() { return age; }
   public String getSmokingStatus() { return smokingStatus; }
   public double getHeight() { return height; }
   public double getWeight() { return weight; }

   public void setPolicyNumber(int policyNumber) { this.policyNumber = policyNumber; }
   public void setProviderName(String providerName) { this.providerName = providerName; }
   public void setFirstName(String firstName) { this.firstName = firstName; }
   public void setLastName(String lastName) { this.lastName = lastName; }
   public void setAge(int age) { this.age = age; }
   public void setSmokingStatus(String smokingStatus) { this.smokingStatus = smokingStatus; }
   public void setHeight(double height) { this.height = height; }
   public void setWeight(double weight) { this.weight = weight; }


   public double calculateBMI() {
      if (height <= 0) {
         return 0.0;   
        }
        return (weight * 703) / (height * height);
    }

   public double calculatePrice() {
      double price = 600.0;
         
         if (age > 50) {
            price += 75;
        }

         if (smokingStatus.equalsIgnoreCase("smoker")) {
            price += 100;
        }

         double bmi = calculateBMI();
            if (bmi > 35) {
               price += (bmi - 35) * 20;
        }

        return price;
    }
}