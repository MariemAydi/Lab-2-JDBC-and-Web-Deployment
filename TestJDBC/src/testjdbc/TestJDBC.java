package testjdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.PreparedStatement;

public class TestJDBC {
public static void main(String[] args) throws Exception {

	 String url = "jdbc:mysql://localhost:3306/isimm_lab2";
     String user = "root";
     String password = "Your_pwd"; 

     try {
         Class.forName("com.mysql.cj.jdbc.Driver");

         Connection con = DriverManager.getConnection(url, user, password);

         System.out.println("Connexion réussie à la base de données !");
         
      // Question 2
         Statement st = con.createStatement();
         ResultSet rs = st.executeQuery("SELECT * FROM students");
         System.out.println("Liste des étudiants :");
         while (rs.next()) {

             int id = rs.getInt("id");
             String name = rs.getString("name");
             String section = rs.getString("section");
             double grade = rs.getDouble("grade");

             System.out.println(id + " | " + name + " | "
                     + section + " | " + grade);
         }
         rs.close();
         st.close();
       
      // Question 3 

         String sql = "SELECT * FROM students WHERE section = ?";

         PreparedStatement ps = con.prepareStatement(sql);

         ps.setString(1, "GL");

         ResultSet rsGL = ps.executeQuery();

         System.out.println("Etudiants de la section GL :");

         while (rsGL.next()) {
             int id = rsGL.getInt("id");
             String name = rsGL.getString("name");
             String section = rsGL.getString("section");
             double grade = rsGL.getDouble("grade");

             System.out.println(id + " | " + name + " | " + section + " | " + grade);
         }

         rsGL.close();
         ps.close();
         System.out.println("\n--------QUESTION 4 : MODIFICATION DES DONNEES --------");
         
         
         // Question 4 :
         PreparedStatement psInsert = con.prepareStatement(
                 "INSERT INTO students (name, section, grade) VALUES (?, ?, ?)");
         psInsert.setString(1, "Amine");
         psInsert.setString(2, "GL");
         psInsert.setDouble(3, 13.5);
         int lignesInsert = psInsert.executeUpdate();
         System.out.println("INSERT : " + lignesInsert + " ligne(s) affectée(s)");
         psInsert.close();

        
         PreparedStatement psUpdate = con.prepareStatement(
                 "UPDATE students SET grade = ? WHERE name = ?");
         psUpdate.setDouble(1, 16.0);
         psUpdate.setString(2, "Amine");
         int lignesUpdate = psUpdate.executeUpdate();
         System.out.println("UPDATE : " + lignesUpdate + " ligne(s) affectée(s)");
         psUpdate.close();

         
         PreparedStatement psDelete = con.prepareStatement(
                 "DELETE FROM students WHERE name = ?");
         psDelete.setString(1, "Amine");
         int lignesDelete = psDelete.executeUpdate();
         System.out.println("DELETE : " + lignesDelete + " ligne(s) affectée(s)");
         psDelete.close();
         
         // QUESTION 5 : 

         System.out.println("\n----------- QUESTION 5 : VERIFICATION FINALE ----------");

         System.out.println("Contenu final de la table students :");

         Statement stFinal = con.createStatement();

         ResultSet rsFinal = stFinal.executeQuery(
                 "SELECT * FROM students");

         

         while (rsFinal.next()) {

             int id = rsFinal.getInt("id");
             String name = rsFinal.getString("name");
             String section = rsFinal.getString("section");
             double grade = rsFinal.getDouble("grade");

             System.out.println(id + " | " + name + " | "
                     + section + " | " + grade);
         }

         System.out.println("----------------------------------------");
         System.out.println("Verification terminee avec succes !");

         rsFinal.close();
         stFinal.close();

         System.out.println("ResultSet et Statement fermes.");


         // FERMETURE DE LA CONNEXION

         con.close();

         System.out.println("\nConnexion MySQL fermee.");
         System.out.println("Programme termine avec succes !");


     } catch (ClassNotFoundException e) {

         System.out.println("Erreur : pilote JDBC introuvable !");
         e.printStackTrace();

     } catch (SQLException e) {

         System.out.println("Erreur lors de l'execution d'une operation SQL !");
         e.printStackTrace();

     }

 }
}