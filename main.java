/**
 * Write a description of class main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class main
{
    public static void main(String[] args)
    {
        PersonalPlan per = new PersonalPlan("gpt","50 tokens",1,500,3); 
        ProPlan pro = new ProPlan("gemini","20 tokens",60,600,10);
        AIModel ai = new AIModel("gemini","20 tokens",60,600);
        //Test1:
        System.out.println("test1: " +per.Prompt("hello world", 30));
        
        //Test2:
        System.out.println("test2: "+per.Prompt("hello world. this should break it.", 45));
        
        //Test3:
        System.out.println("test 3: ");
        System.out.println(per.Prompt("There are 5 vowels", 5));
        System.out.println(per.Prompt("We are studying ", 7));
        System.out.println(per.Prompt("Java is fun", 4));
        System.out.println(per.purchasePrompts(5)); 
        System.out.println(per.Prompt("Purchasing more prompts", 25));
        
        // test 4
        System.out.println("test 4: ");
        System.out.println(pro.Prompt("hello hello hello", 5));
        System.out.println(pro.Prompt("hello hello hello", 5));
        System.out.println(pro.Prompt("hello hello hello", 5));
        System.out.println(pro.Prompt("hello hello hello", 5));
        System.out.println(pro.Prompt("hello hello hello", 5));


    }
}