
/**
 * Write a description of class AIModel here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public abstract class AIModel
{
    private String modelName;
    private int ModelParameter,contextWindowSize,price;
    
    // constructor
    public AIModel(String name, int context, int model, int price)
    {
        this.modelName= name;
        this.contextWindowSize = context;
        this.ModelParameter = model;
        this.price = price;
    }
    
    // getter setter for model name
    public String getModelName()
    {
        return this.modelName;
    }
    public void setModelName(String name)
    {
        this.modelName = name;
    }
    
    // getter setter for context window size
    public int getContextWindowSize()
    {
        return this.contextWindowSize;
    }
    public void setContextWindowSize(int context)
    {
        this.contextWindowSize = context;
    }
    
    // getter setter for price
    public int getPrice()
    {
        return this.price;
    }
    public void setPrice(int p)
    {
        this.price = p;
    }
    
    // getter setter for model parameter
    public int getModelParameter()
    {
        return this.ModelParameter;
    }
    public void setModelParameter(int para)
    {
        this.ModelParameter = para;
    }
    
    // display method
    public abstract String display();
    
    // enter prompt method
    public abstract String enterPrompt(String prompt, int tokens);
    // calculate total tokens
    public int calculateTotalTokens(String promptText, int expectedOutputTokens){
        return promptText.split(" ").length + expectedOutputTokens;
    }
    
}