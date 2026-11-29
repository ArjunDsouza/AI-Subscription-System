public class PersonalPlan extends AIModel
{
    private int remainingPrompts;

    public PersonalPlan(String modelName, double price, int parameterCount, String contextWindow, int prompts)
    {
        super(modelName, price, parameterCount, contextWindow);
        this.remainingPrompts = prompts;
    }

    public int getRemainingPrompts()
    {
        return remainingPrompts;
    }

    public String purchasePrompts(int prompts)
    {
        if(prompts <= 0)
        {
            return "Enter positive prompts.";
        }

        remainingPrompts += prompts;
        return "Prompts added. Total: " + remainingPrompts;
    }

    public String enterPrompt(String promptText, int responseLength)
    {
        if(remainingPrompts > 0)
        {
            remainingPrompts--;
            return "Prompt: " + promptText +
                   "\nResponse Length: " + responseLength +
                   "\nRemaining Prompts: " + remainingPrompts;
        }
        else
        {
            return "Monthly limit reached.";
        }
    }

    public String display()
    {
        return super.display() +
               "\nRemaining Prompts: " + remainingPrompts;
    }
}