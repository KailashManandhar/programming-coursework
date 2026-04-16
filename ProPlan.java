import java.util.ArrayList;

/**
 * Write a description of class ProPlan here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ProPlan extends AIModel
{
    private ArrayList<String> slots = new ArrayList<>();
    
    public ProPlan(String name, int context, int model, int price, ArrayList<String> slots)
    {
        super(name,context,model,price);
        this.slots = new ArrayList<>(slots);
    }
    
    // method for adding team  member
    public String addMember(String name)
    {
        if(slots.size() > 0)
        {
            slots.add(name);
            return "successfully added " + name + " to the team";
        }
        return "not enough slots available";
    }
    // method for removing a member
    public String removeMember(String name)
    {
        if(slots.remove(name))
        {
            return "removed " + name;
        }
        return "no " + name + " found in the team";
    }
    
    public String enterPrompt(String prompt, int tokens)
    {
        int tokensUsed = calculateTotalTokens(prompt, tokens);
        try{
            if(tokensUsed <= getContextWindowSize())
            {
                return "tokens used: " + tokensUsed;
            }
            else
            {
                throw new IllegalArgumentException();
            }
        }
        catch(IllegalArgumentException e){
            return "exceeded windowtokensize";
        }
        
    }
    
    // overriding the display method
    
    @Override
public String display()
{
    StringBuilder sb = new StringBuilder();

    for (String member : slots) {
        sb.append(member).append("\n");
    }

    return String.format(
        "name: %s\ncontext size: %d\nmodel: %d\nTeam Members:\n%s",
        super.getModelName(),
        super.getContextWindowSize(),
        super.getModelParameter(),
        sb.toString()
    );
}
}  
    