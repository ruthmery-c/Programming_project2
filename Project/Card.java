/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Project;

/**
 *
 * @author amylu
 */
public class Card {
    //atributes
    private String name;
    private double price;
    private boolean holo;
    private boolean graded;
    private int grade;
    //ID
    private int id;
    private static int counter = 1;
    
    //constructors
    //full constructor
    public Card(String name, double price, boolean holo, boolean graded, int grade){
        this.name = name;
        this.price = price;
        this.holo = holo;
        this.graded = graded;
        this.grade = grade;
        //Assign ID automatically
        this.id = counter;
        counter++;
    }
    //non-argument (empty) cobstructor        
    public Card(){
        this.name = "";
        this.price = 0;
        this.holo = false;
        this.graded = false;
        this.grade = 0;
        this.id = counter;
        counter++;
    }        
    //partial constructors        
     public Card(String name){
        this.name = name;
        this.price = 0;
        this.holo = false;
        this.graded = false;
        this.grade = 0;
        this.id = counter;
        counter++;
    }       
    public Card(double price){
        this.name = "";
        this.price = price;
        this.holo = false;
        this.graded = false;
        this.grade = 0;
        this.id = counter;
        counter++;
    }        
    public Card(boolean holo){
        this.name = "";
        this.price = 0;
        this.holo = holo;
        this.graded = false;
        this.grade = 0;
        this.id = counter;
        counter++;
    }        
    public Card(boolean graded, int grade){//because if it happens to be graded it must have a grade. Besides apache doesnt let me have 2 booleans alone
        this.name = "";
        this.price = 0;
        this.holo = false;
        this.graded = graded;
        this.grade = grade;
        this.id = counter;
        counter++;
    }        
    public Card(int grade){//because if it has a grade, graded must be true.
        this.name = "";
        this.price = 0;
        this.holo = false;
        this.graded = true;
        this.grade = grade;
        this.id = counter;
        counter++;
    }         
    public Card(String name, double price){
        this.name = name;
        this.price = price;
        this.holo = false;
        this.graded = false;
        this.grade = 0;
        this.id = counter;
        counter++;
    }           
    public Card(String name, boolean holo){
        this.name = name;
        this.price = 0;
        this.holo = holo;
        this.graded = false;
        this.grade = 0;
        this.id = counter;
        counter++;
    }           
    public Card(String name, boolean graded, int grade){//doesnt let me do string and boolean alone again
        this.name = name;
        this.price = 0;
        this.holo = false;
        this.graded = graded;
        this.grade = grade;
        this.id = counter;
        counter++;
    }     
    public Card(String name, int grade){//doesnt let me do string and boolean alone again
        this.name = name;
        this.price = 0;
        this.holo = false;
        this.graded = true;
        this.grade = grade;
        this.id = counter;
        counter++;
    }    
    public Card(double price, boolean holo){
        this.name = "";
        this.price = price;
        this.holo = holo;
        this.graded = false;
        this.grade = 0;
        this.id = counter;
        counter++;
    }               
    public Card(double price, boolean graded, int grade){
        this.name = "";
        this.price = price;
        this.holo = false;
        this.graded = graded;
        this.grade = grade;
        this.id = counter;
        counter++;
    }               
    public Card(double price, int grade){
        this.name = "";
        this.price = price;
        this.holo = false;
        this.graded = true;
        this.grade = grade;
        this.id = counter;
        counter++;
    }            
    public Card(boolean holo, boolean graded, int grade){
        this.name = "";
        this.price = 0;
        this.holo = holo;
        this.graded = graded;
        this.grade = grade;
        this.id = counter;
        counter++;
    } 
    public Card(String name,double price, boolean graded, int grade){//doesnt let me do string and boolean alone again
        this.name = name;
        this.price = price;
        this.holo = false;
        this.graded = graded;
        this.grade = grade;
        this.id = counter;
        counter++;
    }    
    public Card(String name,double price, boolean holo){//doesnt let me do string and boolean alone again
        this.name = name;
        this.price = price;
        this.holo = false;
        this.graded = false;
        this.grade = 0;
        this.id = counter;
        counter++;
    }   
    public Card(double price, boolean holo, boolean graded, int grade){
        this.name = "";
        this.price = price;
        this.holo = holo;
        this.graded = graded;
        this.grade = grade;
        this.id = counter;
        counter++;
    }
   //getters
    public String getName(){
        return name;
    }
    public double getPrice(){
        return price;
    }    
    public boolean getHolo(){
        return holo;
    }
    public boolean getGraded(){
        return graded;
    }
    public int getGrade(){
        return grade;
    }
    //setters
    public void setName(String name){
        this.name = name;
    }
    public void setPrice(double price){
        this.price = price;
    }
    public void setHolo(boolean holo){
        this.holo = holo;
    }
    public void setGraded(boolean graded){
        this.graded = graded;
    }
    public void setGRade(int grade){
        this.grade = grade;
    }
    //toString
    public String toString()
    {
        return "\nCard #"+id+" {name = "+name+"; price = "+price+"; holo = "+holo+"; graded ="+graded+"; grade = "+grade+"}";
    }















    
}
