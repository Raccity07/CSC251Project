import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

   public class Project_Ryan_Cook {
      
      public static void main(String[] args) throws IOException {ArrayList<Policy> policies = new ArrayList<Policy>();
         Scanner inputFile = new Scanner(new File("PolicyInformation.txt"));
         
         // Read one policy at a time until the end of the file
         while(inputFile.hasNext()) {
            String line = inputFile.nextLine().trim();
            
         // Ignore any blank lines between policies
         if(line.length() > 0) {
         int policyNumber = Integer.parseInt(line);
         String providerName = inputFile.nextLine().trim();
         String firstName = inputFile.nextLine().trim();
         String lastName = inputFile.nextLine().trim();
         int age = Integer.parseInt(inputFile.nextLine().trim());
         String smokingStatus = inputFile.nextLine().trim();
         double height = Double.parseDouble(inputFile.nextLine().trim());
         double weight = Double.parseDouble(inputFile.nextLine().trim());
         
         policies.add(new Policy(policyNumber, providerName, firstName, lastName, age, smokingStatus, height, weight));
         }
         }
         inputFile.close();
         
         int smokers = 0;
         int nonSmokers = 0;
         
         // Display each policy and count smokers and non-smokers
         for(Policy policy : policies) {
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
            System.out.println();
            
            if(policy.getSmokingStatus().equalsIgnoreCase("smoker")) {
               smokers++; }
            else {
               nonSmokers++; }
               }
         
         System.out.println("The number of policies with a smoker is: " + smokers);
         System.out.println("The number of policies with a non-smoker is: " + nonSmokers);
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
   
   /**
   * Constrcuts a Policy with default values.
   */        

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
   
   /**
   * Constructs a Policy with the given values.
   * @Param policyNumber the policy number
   * @param providerName the provider name
   * @param firstName the policyholder's first name
   * @param lastName the policyholder's last name
   * @param age the policyholder's age
   * @param smokingStatus the policyholder's smoking status
   * @param height the policyholder's height in inches
   * @param weight the policyholder's weight in pounds
   */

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
   
   /**
    * Gets the policy number.
    * @return the policy number
    */
   public int getPolicyNumber() { return policyNumber; }
   
   /**
    * Gets the provider name.
    * @return the provider name
    */
   public String getProviderName() { return providerName; }
   
   /**
    * Gets the policyholder's first name.
    * @return the policyholder's first name
    */
   public String getFirstName() { return firstName; }
   
   /**
    * Gets the policyholder's last name.
    * @return the policyholder's last name
    */
   public String getLastName() { return lastName; }
   
   /**
    * Gets the policyholder's age.
    * @return the policyholder's age
    */
   public int getAge() { return age; }
   
   /**
    * Gets the policyholder's smoking status.
    * @return the policyholder's smoking status
    */
   public String getSmokingStatus() { return smokingStatus; }
   
   /**
    * Gets the policyholder's height in inches.
    * @return the policyholder's height in inches
    */
   public double getHeight() { return height; }
   
   /**
    * Gets the policyholder's weight in pounds.
    * @return the policyholder's weight in pounds
    */
   public double getWeight() { return weight; }
   
   /**
    * Sets the policy number.
    * @param policyNumber the policy number
    */

   public void setPolicyNumber(int policyNumber) { this.policyNumber = policyNumber; }
   /**
    * Sets the provider name.
    * @param providerName the provider name
    */
   public void setProviderName(String providerName) { this.providerName = providerName; }
   /**
    * Sets the policyholder's first name.
    * @param firstName the policyholder's first name
    */
   public void setFirstName(String firstName) { this.firstName = firstName; }
   /**
    * Sets the policyholder's last name.
    * @param lastName the policyholder's last name
    */
   public void setLastName(String lastName) { this.lastName = lastName; }
   /**
    * Sets the policyholder's age.
    * @param age the policyholder's age
    */
   public void setAge(int age) { this.age = age; }
   /**
    * Sets the policyholder's smoking status.
    * @param smokingStatus the policyholder's smoking status
    */
   public void setSmokingStatus(String smokingStatus) { this.smokingStatus = smokingStatus; }
   /**
    * Sets the policyholder's height in inches.
    * @param height the policyholder's height in inches
    */
   public void setHeight(double height) { this.height = height; }
   /**
    * Sets the policyholder's weight in pounds.
    * @param weight the policyholder's weight in pounds
    */
   public void setWeight(double weight) { this.weight = weight; }
   /**
    * Calculates the policyholder's body mass index (BMI).
    * @return the BMI, or 0.0 if the height is not positive
    */

   public double calculateBMI() {
      if (height <= 0) {
         return 0.0;   
        }
        return (weight * 703) / (height * height);
    }
    
   /**
    * Calculates the price of the policy based on age, smoking status, and BMI.
    * @return the policy price in dollars
    */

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