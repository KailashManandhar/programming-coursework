import java.util.ArrayList;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Write a description of class SubscriptionGUI here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SubscriptionGUI extends JFrame implements ItemListener,ActionListener
{
    ArrayList<AIModel> subs = new ArrayList<>();
    JButton indexBtn, displayAllBtn,clearFormBtn,clearDisplayBtn, submitBtn,promptBtn,checkTypeBtn;
    JTextArea displayArea;
    JTextField modelName,pricing,parameterCount,contextWindow;
    JPanel classPanel, centerPanel, invisibleBtns;
    ButtonGroup btn;
    String category;
    //  personal class
    JTextField initialTokens;
    JPanel sidePanel;
    //  pro plan
    JTextField initialTeamMembers, teamMemberCount;
    ArrayList<String> members = new ArrayList<>();
    JButton addMemberBtn, removeMemberBtn;
    
    // pro or personal?
    JRadioButton pro, personal;
    JTextField memberName1, memberName2, memberName3;
    
    public SubscriptionGUI(){
        setTitle("coursework"); 
        setSize(800,675); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        setVisible(true);
        
        // making the header portion
        JPanel header = new JPanel();
        JLabel headerText = new JLabel("Programming Coursework");
        
        header.add(headerText);
        add(header, BorderLayout.NORTH);
        
        // side panel
        sidePanel = new JPanel();
        sidePanel.setLayout(new BoxLayout(sidePanel, BoxLayout.Y_AXIS));
        sidePanel.setBackground(Color.WHITE);
        // buttons on side panel
        indexBtn = new JButton("Find from index");
        indexBtn.addActionListener(this);
        
        displayAllBtn = new JButton("display All");
        displayAllBtn.addActionListener(this);
        
        clearDisplayBtn = new JButton("clear Display");
        clearDisplayBtn.addActionListener(this);
        
        clearFormBtn = new JButton("clear form");
        clearFormBtn.addActionListener(this);
        
        promptBtn = new JButton("Prompt");
        promptBtn.addActionListener(this);
        
        checkTypeBtn = new JButton("check type");
        checkTypeBtn.addActionListener(this);
        
        // invisible buttons until a pro plan is in subs arraylist
        
        addMemberBtn = new JButton("add member");
        removeMemberBtn = new JButton("remove member");
        addMemberBtn.addActionListener(this);
        removeMemberBtn.addActionListener(this);
        
        
        sidePanel.add(indexBtn);
        sidePanel.add(Box.createVerticalStrut(15));
        sidePanel.add(displayAllBtn);
        sidePanel.add(Box.createVerticalStrut(15));
        sidePanel.add(clearDisplayBtn);
        sidePanel.add(Box.createVerticalStrut(15));
        sidePanel.add(clearFormBtn);
        sidePanel.add(Box.createVerticalStrut(15));
        sidePanel.add(promptBtn);
        sidePanel.add(Box.createVerticalStrut(15));
        sidePanel.add(checkTypeBtn);
        
        add(sidePanel, BorderLayout.WEST);
        
        // center panel
        centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        
        // fields
        // name field
        JPanel namePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel nameLabel = new JLabel("Model name: ");
        modelName = new JTextField(15);
        namePanel.add(nameLabel);
        namePanel.add(modelName);
        namePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        namePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, namePanel.getPreferredSize().height));
        centerPanel.add(namePanel);
        
        
        //pricing
        JPanel pricePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel priceLabel = new JLabel("Price: ");
        pricing = new JTextField(15);
        pricePanel.add(priceLabel);
        pricePanel.add(pricing);
        pricePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        pricePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, pricePanel.getPreferredSize().height));
        centerPanel.add(pricePanel);
        
        // parameterCount
        JPanel parameterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel parameterLabel = new JLabel("Parameter Count: ");
        parameterCount = new JTextField(15);
        parameterPanel.add(parameterLabel);
        parameterPanel.add(parameterCount);
        parameterPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        parameterPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, parameterPanel.getPreferredSize().height));
        centerPanel.add(parameterPanel);
        
        //context window
        JPanel contextPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel contextLabel = new JLabel("Context window size: ");
        contextWindow = new JTextField(15);
        contextPanel.add(contextLabel);
        contextPanel.add(contextWindow);
        contextPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        contextPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, contextPanel.getPreferredSize().height));
        centerPanel.add(contextPanel);
        
        
        
        // pro or personal radio buttons
        JPanel proOrPersonalPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel categoryLabel = new JLabel("Category: ");
        btn = new ButtonGroup();
        pro = new JRadioButton("Pro");
        personal = new JRadioButton("Personal");
        btn.add(pro);
        btn.add(personal);
        pro.addItemListener(this);
        personal.addItemListener(this);
        proOrPersonalPanel.add(categoryLabel);
        proOrPersonalPanel.add(pro);
        proOrPersonalPanel.add(personal);
        proOrPersonalPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        proOrPersonalPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, proOrPersonalPanel.getPreferredSize().height));
        centerPanel.add(proOrPersonalPanel);
        
        
        // invisible panel
        classPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        centerPanel.add(classPanel);
        centerPanel.add(Box.createVerticalGlue());
        
        // submit button
        centerPanel.add(Box.createVerticalStrut(50));
        JPanel submitPanel = new JPanel();
        submitBtn = new JButton("submit");
        submitBtn.addActionListener(this);
        submitPanel.add(submitBtn);
        submitPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        submitPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, submitPanel.getPreferredSize().height));
        centerPanel.add(submitPanel);
        // display area
        JPanel displayPanel = new JPanel();
        displayArea = new JTextArea(15,78);
        displayPanel.add(displayArea);
        add(centerPanel, BorderLayout.CENTER);
        add(displayPanel, BorderLayout.SOUTH);
    }
    
    @Override
    public void itemStateChanged(ItemEvent e){
        if(e.getSource() == pro && pro.isSelected()){
            category = "pro";
            addCategory(category);
        }
        else if(e.getSource() == personal && personal.isSelected()){
            category = "personal";
            addCategory(category);
        }
    }
    
    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == clearFormBtn){
            clearForm();
        }
        else if(e.getSource() == clearDisplayBtn){
            displayArea.setText("");
        }
        else if(e.getSource() == submitBtn){
            String name = modelName.getText().trim();
            String contextText = (contextWindow.getText());
            String modelText = (parameterCount.getText());
            String priceText = (pricing.getText());
            if(name.isEmpty()|| contextText.isEmpty() || modelText.isEmpty() || priceText.isEmpty()){
                JOptionPane.showMessageDialog(this, "Invalid input");
                return;
            }
            int context,model,price;
            try{
                context = Integer.parseInt(contextText);
                model = Integer.parseInt(modelText);
                price = Integer.parseInt(priceText);
                
            }
            catch(Exception ek){
                JOptionPane.showMessageDialog(this,"invalid input");
                return;
            }
            if(category.equals("personal")){
                int tokens = Integer.parseInt(initialTokens.getText());
                AIModel ai = new PersonalPlan(name,context,model,price,tokens);
                subs.add(ai);
            }
            else if(category.equals("pro")){
                if(!memberName1.getText().isEmpty()){
                    members.add(memberName1.getText());
                }
                if(!memberName2.getText().isEmpty()){
                    members.add(memberName2.getText());
                }
                if(!memberName3.getText().isEmpty()){
                    members.add(memberName3.getText());
                }
                
                AIModel ai = new ProPlan(name,context,model,price,new ArrayList<>(members));
                subs.add(ai);
                members.clear();
            }
            clearForm();
            findProPlan();
            JOptionPane.showMessageDialog(null,"form submitted");
            
        }
        else if (e.getSource() == indexBtn) {
            try {
                int index = getIndexFromDialog();
                if (index == -1) return;
    
    
                AIModel a = subs.get(index);
                displayArea.setText(a.display());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid Response Length.");
            }
        }
        else if(e.getSource() == displayAllBtn){
            displayArea.setText("");
            if (subs.isEmpty()) {
                displayArea.setText("No models registered yet.");
                return;
            }
            for(AIModel sub: subs){
                if(sub instanceof PersonalPlan){
                    displayArea.append("---Personal Plan---\n"+sub.display());
                }
                else if(sub instanceof ProPlan){
                    displayArea.append("---Pro Plan---\n"+sub.display());
                }
                displayArea.append("\n\n");
            }
        }
        else if(e.getSource() == promptBtn){
            int index = getIndexFromDialog();
            int expectedOutputLength;
            if(index == -1){
                JOptionPane.showMessageDialog(this, "invalid index");
            }
            String inputPrompt = JOptionPane.showInputDialog("Enter prompt");
            if(inputPrompt == null){
                JOptionPane.showMessageDialog(this, "Prompt cannot be empty");
                return;
            }
            try{
                expectedOutputLength = Integer.parseInt(JOptionPane.showInputDialog("expected output length"));
            }
            catch(Exception ez){
                JOptionPane.showMessageDialog(this, "invalid prompt");
                return;
            }
            
            AIModel ai = subs.get(index);
            
            if(ai instanceof PersonalPlan){
                displayArea.setText("*personal class*\t"+ai.enterPrompt(inputPrompt,expectedOutputLength));
            }
            else if(ai instanceof ProPlan){
                displayArea.setText("*pro class*\t"+ai.enterPrompt(inputPrompt,expectedOutputLength));
            }
        }
        else if(e.getSource() == addMemberBtn){
            int indexx = getIndexFromDialog();
            if(indexx == -1) return;
            String newMember = JOptionPane.showInputDialog("add new member");
            if(newMember == null || newMember.isBlank()) return;
        
            AIModel ar = subs.get(indexx);
        
            if(ar instanceof ProPlan){
                ProPlan pro = (ProPlan) ar;
                JOptionPane.showMessageDialog(this, pro.addMember(newMember));
            }
            else if(ar instanceof PersonalPlan){
                JOptionPane.showMessageDialog(this,"this module is a personalPlan");
                return;
            }
        }
        else if(e.getSource() == removeMemberBtn){
            int idx = getIndexFromDialog();
            if(idx == -1) return;
        
            String removeMember = JOptionPane.showInputDialog("remove a member");
            if(removeMember == null || removeMember.isBlank()) return;
        
            AIModel ar = subs.get(idx);
        
            if(ar instanceof ProPlan){
                ProPlan pro = (ProPlan) ar;
                JOptionPane.showMessageDialog(this, pro.removeMember(removeMember));
            }   
        }
        else if(e.getSource() == checkTypeBtn){
            int index = getIndexFromDialog();
            if(index == -1){
                return;
            }
            
            AIModel a = subs.get(index);
            
            if(a instanceof PersonalPlan){
                displayArea.setText("* Personal Plan *");
            }
            else if(a instanceof ProPlan){
                displayArea.setText("* Pro Plan *");
            }
        }
}
    public void findProPlan() {
        // check if already added
        if (addMemberBtn.getParent() != null) {
            return;
        }
        
    
        for (AIModel sub : subs) {
            if (sub instanceof ProPlan) {
                sidePanel.add(Box.createVerticalStrut(10));
                sidePanel.add(addMemberBtn);
                sidePanel.add(Box.createVerticalStrut(10));
                sidePanel.add(removeMemberBtn);
    
                sidePanel.revalidate();
                sidePanel.repaint();
                break; // stop after first ProPlan
            }
        }
}
    public void clearForm(){
        modelName.setText("");
        pricing.setText("");
        parameterCount.setText("");
        contextWindow.setText("");
        if(personal.isSelected()){
            initialTokens.setText("");
        }
        else if(pro.isSelected()){
            memberName1.setText("");
            memberName2.setText("");
            memberName3.setText("");
        }
        btn.clearSelection();
    }
    public void addCategory(String category){
        classPanel.removeAll();
        if(category.equals("pro")){
            JLabel memberCountLabel = new JLabel("add initial team members");
            classPanel.add(memberCountLabel);
            
            memberName1 = new JTextField(15);
            classPanel.add(memberName1);
            
            memberName2 = new JTextField(15);
            classPanel.add(memberName2);
            
            memberName3 = new JTextField(15);
            classPanel.add(memberName3);
            
            classPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
            classPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, classPanel.getPreferredSize().height));
        }
        else if(category.equals("personal")){
            JLabel tokenCountLabel = new JLabel("Initial tokens: ");
            initialTokens = new JTextField(10);
            classPanel.add(tokenCountLabel);
            classPanel.add(initialTokens);
            classPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
            classPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, classPanel.getPreferredSize().height));
        }
        classPanel.revalidate();
        classPanel.repaint();
    }
    private int getIndexFromDialog() 
    {
        int index = -1;

        try 
        {
            String input = JOptionPane.showInputDialog(this, "Enter Index:");

            if(input == null) return -1;

            index = Integer.parseInt(input.trim());

            if(index < 0 || index >= subs.size()) 
            {
                JOptionPane.showMessageDialog(this, "Index out of range!");
                return -1;
            }
        } 
        catch(Exception ex) 
        {
            JOptionPane.showMessageDialog(this, "Enter only numbers!");
        }

        return index;
    }
    public static void main(String[] args)
    { 
        SwingUtilities.invokeLater(() -> 
        { 
            new SubscriptionGUI(); 
        }); 
        }
}