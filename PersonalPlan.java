    /**
 * Write a description of class PersonalPlan here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PersonalPlan extends AIModel
{
    private int availableTokens;
    
    // constructor for this class
    public PersonalPlan(String name, int context, int model, int price, int tokens)
    {
        super(name,context,model,price);
        this.availableTokens = tokens;
    }
    
    // setter for prompt limit
    public void setavailableTokens(int limit)
    {
        this.availableTokens = limit;
    }
    // getter for prompt limit
    public int getavailableTokens()
    {
        return availableTokens;
    }

    
    
    // purchasing method
    public String purchasePrompts(int n)
    {
        if(n < 0)
        {
            return "enter a positive number or upgrade to Pro plan";
        }
        this.availableTokens += n;
        return "successfully added "+ n + " prompts to your quota";
    }
    
    // prompt method   // expected outpot token hunu paryo , input prompt ra tokens will cover the available tokens.
    public String enterPrompt(String prompt, int tokens)
    {
        int tokensUsed = calculateTotalTokens(prompt, tokens);
        if(availableTokens > 0  )
        {
            if(tokensUsed <= super.getContextWindowSize())
            {
                availableTokens -= tokensUsed;
                return "available tokens: " + availableTokens + "tokens Used: " + tokensUsed;
            }
            else
            {
                return "exceeded context window size";
            }
        }
        else
        {
            return "monthly token limit reached";
        }
    }
    
    // overriding display method
    
    @Override
    public String display()
    {
            return String.format(
            "name: %s\ncontext size: %d\nmodel: %d\n" +
            "total availableTokens: %d\n",
            super.getModelName(),
            super.getContextWindowSize(),
            super.getModelParameter(),
            this.availableTokens
            );
            }
}
        