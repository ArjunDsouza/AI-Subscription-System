import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.io.*;

public class SubscriptionGUI extends JFrame implements ActionListener
{
    private JTextField modelNameField, priceField, parameterField, contextField;
    private JTextField promptQuotaField, teamSlotsField;
    private JTextField promptTextField, responseLengthField;
    private JTextField memberNameField, indexField;

    private JTextArea displayArea;

    private JButton addPersonalBtn, addProBtn, displayBtn, clearBtn;
    private JButton promptBtn, addMemberBtn, removeMemberBtn, saveBtn, loadBtn, checkTypeBtn;

    private ArrayList<AIModel> plans = new ArrayList<>();

    public SubscriptionGUI()
    {
        setTitle("AI Subscription System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900,650);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        JPanel input = new JPanel(new GridLayout(10,2,5,5));

        modelNameField = new JTextField();
        priceField = new JTextField();
        parameterField = new JTextField();
        contextField = new JTextField();
        promptQuotaField = new JTextField();
        teamSlotsField = new JTextField();
        promptTextField = new JTextField();
        responseLengthField = new JTextField();
        memberNameField = new JTextField();
        indexField = new JTextField();

        input.add(new JLabel("Model Name")); input.add(modelNameField);
        input.add(new JLabel("Price")); input.add(priceField);
        input.add(new JLabel("Parameters")); input.add(parameterField);
        input.add(new JLabel("Context Window")); input.add(contextField);
        input.add(new JLabel("Prompt Quota")); input.add(promptQuotaField);
        input.add(new JLabel("Team Slots")); input.add(teamSlotsField);
        input.add(new JLabel("Prompt Text")); input.add(promptTextField);
        input.add(new JLabel("Response Length")); input.add(responseLengthField);
        input.add(new JLabel("Member Name")); input.add(memberNameField);
        input.add(new JLabel("Index")); input.add(indexField);

        add(input, BorderLayout.NORTH);

        JPanel buttons = new JPanel(new GridLayout(2,5,5,5));

        addPersonalBtn = new JButton("Add Personal");
        addProBtn = new JButton("Add Pro");
        displayBtn = new JButton("Display");
        clearBtn = new JButton("Clear");
        promptBtn = new JButton("Prompt");
        addMemberBtn = new JButton("Add Member");
        removeMemberBtn = new JButton("Remove Member");
        saveBtn = new JButton("Save");
        loadBtn = new JButton("Load");
        checkTypeBtn = new JButton("Check Type");

        buttons.add(addPersonalBtn);
        buttons.add(addProBtn);
        buttons.add(displayBtn);
        buttons.add(clearBtn);
        buttons.add(promptBtn);
        buttons.add(addMemberBtn);
        buttons.add(removeMemberBtn);
        buttons.add(saveBtn);
        buttons.add(loadBtn);
        buttons.add(checkTypeBtn);

        add(buttons, BorderLayout.CENTER);

        displayArea = new JTextArea(10,50);
        displayArea.setEditable(false);

        add(new JScrollPane(displayArea), BorderLayout.SOUTH);

        addPersonalBtn.addActionListener(this);
        addProBtn.addActionListener(this);
        displayBtn.addActionListener(this);
        clearBtn.addActionListener(this);
        promptBtn.addActionListener(this);
        addMemberBtn.addActionListener(this);
        removeMemberBtn.addActionListener(this);
        saveBtn.addActionListener(this);
        loadBtn.addActionListener(this);
        checkTypeBtn.addActionListener(this);

        setVisible(true);
    }

    private int getValidIndex()
    {
        try
        {
            int index = Integer.parseInt(indexField.getText());

            if(index < 0 || index >= plans.size())
            {
                JOptionPane.showMessageDialog(this,
                    "Index out of range.");
                return -1;
            }

            return index;
        }
        catch(NumberFormatException e)
        {
            JOptionPane.showMessageDialog(this,
                "Invalid index input.");
            return -1;
        }
    }

    private void checkPlanType(int index)
    {
        AIModel model = plans.get(index);

        if(model instanceof PersonalPlan)
        {
            JOptionPane.showMessageDialog(this,
                "This is a Personal Plan.");
        }
        else if(model instanceof ProPlan)
        {
            JOptionPane.showMessageDialog(this,
                "This is a Pro Plan.");
        }
        else
        {
            JOptionPane.showMessageDialog(this,
                "Unknown Plan Type.");
        }
    }

    public void actionPerformed(ActionEvent e)
    {
        try
        {
            if(e.getSource() == addPersonalBtn)
            {
                PersonalPlan p = new PersonalPlan(
                    modelNameField.getText(),
                    Double.parseDouble(priceField.getText()),
                    Integer.parseInt(parameterField.getText()),
                    contextField.getText(),
                    Integer.parseInt(promptQuotaField.getText())
                );

                plans.add(p);

                JOptionPane.showMessageDialog(this,
                    "Personal Plan Added");
            }

            if(e.getSource() == addProBtn)
            {
                ProPlan p = new ProPlan(
                    modelNameField.getText(),
                    Double.parseDouble(priceField.getText()),
                    Integer.parseInt(parameterField.getText()),
                    contextField.getText(),
                    Integer.parseInt(teamSlotsField.getText())
                );

                plans.add(p);

                JOptionPane.showMessageDialog(this,
                    "Pro Plan Added");
            }

            if(e.getSource() == displayBtn)
            {
                String output = "";

                for(int i=0;i<plans.size();i++)
                {
                    output += "Index " + i + "\n";
                    output += plans.get(i).display() + "\n\n";
                }

                displayArea.setText(output);

                JOptionPane.showMessageDialog(
                    this,
                    output,
                    "Plan Details",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }

            if(e.getSource() == promptBtn)
            {
                int index = getValidIndex();

                if(index == -1)
                    return;

                AIModel m = plans.get(index);

                if(m instanceof PersonalPlan)
                {
                    JOptionPane.showMessageDialog(this,
                        ((PersonalPlan)m).enterPrompt(
                            promptTextField.getText(),
                            Integer.parseInt(responseLengthField.getText())
                        ));
                }
                else
                {
                    JOptionPane.showMessageDialog(this,
                        "Only Personal Plan allowed.");
                }
            }

            if(e.getSource() == addMemberBtn)
            {
                int index = getValidIndex();

                if(index == -1)
                    return;

                AIModel m = plans.get(index);

                if(m instanceof ProPlan)
                {
                    JOptionPane.showMessageDialog(this,
                        ((ProPlan)m).addTeamMember(
                            memberNameField.getText()
                        ));
                }
                else
                {
                    JOptionPane.showMessageDialog(this,
                        "Only Pro Plan allowed.");
                }
            }

            if(e.getSource() == removeMemberBtn)
            {
                int index = getValidIndex();

                if(index == -1)
                    return;

                AIModel m = plans.get(index);

                if(m instanceof ProPlan)
                {
                    JOptionPane.showMessageDialog(this,
                        ((ProPlan)m).removeTeamMember(
                            memberNameField.getText()
                        ));
                }
                else
                {
                    JOptionPane.showMessageDialog(this,
                        "Only Pro Plan allowed.");
                }
            }

            if(e.getSource() == checkTypeBtn)
            {
                int index = getValidIndex();

                if(index == -1)
                    return;

                checkPlanType(index);
            }

            if(e.getSource() == saveBtn)
            {
                FileWriter fw =
                    new FileWriter("plans.txt");

                for(AIModel m : plans)
                {
                    fw.write(m.display()
                        + "\n---\n");
                }

                fw.close();

                JOptionPane.showMessageDialog(this,
                    "Plans exported successfully.");
            }

            if(e.getSource() == loadBtn)
            {
                BufferedReader br =
                    new BufferedReader(
                        new FileReader("plans.txt")
                    );

                displayArea.setText("");

                String line;
                String output = "";

                while((line = br.readLine()) != null)
                {
                    output += line + "\n";
                }

                br.close();

                displayArea.setText(output);

                JOptionPane.showMessageDialog(
                    this,
                    output,
                    "Loaded Plans",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }

            if(e.getSource() == clearBtn)
            {
                modelNameField.setText("");
                priceField.setText("");
                parameterField.setText("");
                contextField.setText("");
                promptQuotaField.setText("");
                teamSlotsField.setText("");
                promptTextField.setText("");
                responseLengthField.setText("");
                memberNameField.setText("");
                indexField.setText("");
                displayArea.setText("");
            }
        }
        catch(Exception ex)
        {
            JOptionPane.showMessageDialog(this,
                "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args)
    {
        new SubscriptionGUI();
    }
}