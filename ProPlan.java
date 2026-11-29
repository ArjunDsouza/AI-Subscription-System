public class ProPlan extends AIModel
{
    private int teamSlots;

    public ProPlan(String modelName, double price, int parameterCount, String contextWindow, int slots)
    {
        super(modelName, price, parameterCount, contextWindow);
        this.teamSlots = slots;
    }

    // Getter method
    public int getTeamSlots()
    {
        return teamSlots;
    }

    public String addTeamMember(String name)
    {
        if(teamSlots > 0)
        {
            teamSlots--;

            return name + " added successfully." +
                   "\nRemaining slots: " + teamSlots;
        }
        else
        {
            return "No slots available.";
        }
    }

    public String removeTeamMember(String name)
    {
        teamSlots++;

        return name + " removed successfully." +
               "\nAvailable slots: " + teamSlots;
    }

    @Override
    public String display()
    {
        return super.display() +
               "\nAvailable Team Slots: " + teamSlots;
    }
}