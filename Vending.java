//Devon Kiessling 3/13/2025
//Mini Project 2
//Vending Machine

//I did not copy code from other people or sources other than our CIS-172 textbook


import java.awt.*;
import java.awt.event.*;
import java.text.DecimalFormat;
import java.util.*;
import javax.swing.*;
public class Vending extends JFrame{
    public static void main (String[] args){
        new Vending();
    }

    private JPanel items;
    private JPanel belowActions;
    private JPanel totalCost;
    private JPanel itemList;
    private JPanel itemModify;
    private JButton purchase;
    private JButton removeItem;
    private JButton removeAll;
    private JButton crunchButton;
    private JButton hersheysButton;
    private JButton mandmsButton;
    private JButton twixButton;
    private JButton reesesButton;
    private JButton threeMusketeersButton;
    private JLabel totalPriceLabel;
    private JLabel itemListLabel;
    private JTextArea cart; //this allows entering candies on different lines
    private ButtonListener buttonListener;
    private final int HEIGHT = 600, WIDTH = 800;
    private ImageIcon twix, mandms, hersheys, reeses, crunch, threemusketeers, soldout; 
    private ImageIcon tnTwix, tnMandms, tnHersheys, tnReeses, tnCrunch, tnThreeMusks, tnSoldOut;
    

    public Vending(){
        super("Vending Machine");
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        buildFrame();
        add(items, BorderLayout.NORTH);
        add(belowActions, BorderLayout.CENTER);
        setVisible(true);
    }

    private void buildFrame(){
        
        soldout = new ImageIcon("soldout.png");
        twix = new ImageIcon("twix.png");
        mandms = new ImageIcon("mandms.png");
        crunch = new ImageIcon("nestlecrunch.png");
        reeses = new ImageIcon("reeses.png");
        threemusketeers = new ImageIcon("threemusks.png");
        hersheys = new ImageIcon("hersheys.png");
        tnTwix = scale(twix, 104, 41);
        tnMandms = scale(mandms, 100, 100);
        tnHersheys = scale(hersheys, 100, 61);
        tnReeses = scale(reeses, 106, 50);
        tnCrunch = scale(crunch, 107, 46);
        tnThreeMusks = scale(threemusketeers, 100, 100);
        tnSoldOut = scale(soldout, 75, 50);

        twixButton = new JButton("Twix\n $1.50");
        reesesButton = new JButton("Reese's\n $1.80");
        hersheysButton = new JButton("Hershey's $2.75");
        crunchButton = new JButton("Crunch\n $1.50");
        mandmsButton = new JButton("M&M's\n $3.45");
        threeMusketeersButton = new JButton("Three Musketeers $2.00");
        buttonListener = new ButtonListener();
        twixButton.addActionListener(buttonListener);
        reesesButton.addActionListener(buttonListener);
        hersheysButton.addActionListener(buttonListener);
        crunchButton.addActionListener(buttonListener);
        mandmsButton.addActionListener(buttonListener);
        threeMusketeersButton.addActionListener(buttonListener);


        twixButton.setIcon(tnTwix);
        reesesButton.setIcon(tnReeses);
        hersheysButton.setIcon(tnHersheys);
        mandmsButton.setIcon(tnMandms);
        threeMusketeersButton.setIcon(tnThreeMusks);
        crunchButton.setIcon(tnCrunch);
        
        
        items = new JPanel();
        items.setLayout(new GridLayout(3,2));
        items.add(twixButton);
        items.add(mandmsButton);
        items.add(hersheysButton);
        items.add(crunchButton);
        items.add(reesesButton);
        items.add(threeMusketeersButton);

        

        totalCost = new JPanel();
        totalCost.setLayout(new FlowLayout());
        totalPriceLabel = new JLabel("Cost: $0.00");
        totalCost.add(totalPriceLabel);
        
        itemList = new JPanel();
        itemList.setLayout(new BoxLayout(itemList, BoxLayout.Y_AXIS)); //sets layout for the cart allowing it to 
        itemListLabel = new JLabel("Cart: ");
        itemList.add(itemListLabel);
        cart = new JTextArea("\n");
        cart.setEditable(false);
        itemList.add(cart);


        itemModify = new JPanel();
        itemModify.setLayout(new GridLayout(3,1));
        removeItem = new JButton("Remove last");
        removeAll = new JButton("Remove all");
        purchase = new JButton("Purchase");
        removeItem.addActionListener(buttonListener);
        removeAll.addActionListener(buttonListener);
        purchase.addActionListener(buttonListener);
        itemModify.add(removeItem);
        itemModify.add(removeAll);
        itemModify.add(purchase);

        belowActions = new JPanel();
        belowActions.setLayout(new GridLayout(1,3));
        belowActions.add(totalCost);
        belowActions.add(itemList);
        belowActions.add(itemModify);




    }

    private ImageIcon scale(ImageIcon imageIcon, int height, int width){
        Image image = imageIcon.getImage();
        image = image.getScaledInstance(height, width, java.awt.Image.SCALE_SMOOTH);
        return new ImageIcon(image);
    }
    
     
    
    
    ArrayList<String> candies = new ArrayList<>();
    ArrayList<String> purchasedCandies = new ArrayList<>(); //this array list mainly serves to help with the remove last purchase option
    HashMap<String, Integer> candyAndAmount = new HashMap<>(); //Similar to python dictionary, will facilitate output
    DecimalFormat decFormat = new DecimalFormat("0.00");
    private class ButtonListener implements ActionListener{
        double total = 0.00;
        public void actionPerformed(ActionEvent e){

            if(e.getSource() == hersheysButton){
                if(hersheysButton.getIcon() == tnSoldOut){
                    JOptionPane.showMessageDialog(hersheysButton, "Out of stock!", "ERROR", JOptionPane.ERROR_MESSAGE);
                }
                else if(candyAndAmount.containsKey("Hersheys")){
                    candyAndAmount.replace("Hersheys", (candyAndAmount.get("Hersheys") + 1));
                    purchasedCandies.add("Hersheys");
                    if(candyAndAmount.get("Hersheys") == 5){
                        hersheysButton.setIcon(tnSoldOut);
                    }
                    total += 2.75;
                    candies.add(0,"Hersheys");
                    candies.remove(candies.lastIndexOf("Hersheys"));
                    //add candy to candies list
                    //use a for loop to iterate, find position where candy was first placed
                    //remove that position
                    //add the candy to the end
                    
                }
                else{
                    candyAndAmount.put("Hersheys", 1);
                    candies.add(0,"Hersheys");
                    purchasedCandies.add("Hersheys");
                    total += 2.75;
                }
                cart.setText("");
                for (String candy : candies){
                    cart.append(candyAndAmount.get(candy) + " " + candy + "\n");
                }
            
            totalPriceLabel.setText("Cost: $" + decFormat.format(total)); 
            }
            if(e.getSource() == twixButton){
                if(twixButton.getIcon() == tnSoldOut){
                    JOptionPane.showMessageDialog(hersheysButton, "Out of stock!", "ERROR", JOptionPane.ERROR_MESSAGE);
                }
                else if(candyAndAmount.containsKey("Twix")){
                    candyAndAmount.replace("Twix", (candyAndAmount.get("Twix") + 1));
                    purchasedCandies.add("Twix");
                    if(candyAndAmount.get("Twix") == 5){
                        twixButton.setIcon(tnSoldOut);
                    }
                    total += 1.50;
                    candies.add(0,"Twix");
                    candies.remove(candies.lastIndexOf("Twix"));
                    
                }
                else{
                    candyAndAmount.put("Twix", 1);
                    candies.add(0,"Twix");
                    purchasedCandies.add("Twix");
                    total += 1.50;
                }
                
                cart.setText("");
                for(String candy : candies){
                    cart.append(candyAndAmount.get(candy) + " " + candy + "\n");
                }
            
            totalPriceLabel.setText("Cost: $" + decFormat.format(total)); 
            }
            if(e.getSource() == reesesButton){
                if(reesesButton.getIcon() == tnSoldOut){
                    JOptionPane.showMessageDialog(reesesButton, "Out of stock!", "ERROR", JOptionPane.ERROR_MESSAGE);
                }
                else if(candyAndAmount.containsKey("Reeses")){
                    candyAndAmount.replace("Reeses", (candyAndAmount.get("Reeses") + 1));
                    purchasedCandies.add("Reeses");
                    if(candyAndAmount.get("Reeses") == 5){
                        reesesButton.setIcon(tnSoldOut);
                    }
                    total += 1.80;
                    candies.add(0,"Reeses");
                    candies.remove(candies.lastIndexOf("Reeses"));
                }
                else{
                    candyAndAmount.put("Reeses", 1);
                    candies.add(0,"Reeses");
                    purchasedCandies.add("Reeses");
                    total += 1.80;
                }
                cart.setText("");
                for(String candy : candies){
                    cart.append(candyAndAmount.get(candy) + " " + candy + "\n");
                }
            
            totalPriceLabel.setText("Cost: $" + decFormat.format(total));
            }
            if(e.getSource() == crunchButton){
                if(crunchButton.getIcon() == tnSoldOut){
                    JOptionPane.showMessageDialog(crunchButton, "Out of stock!", "ERROR", JOptionPane.ERROR_MESSAGE);
                }
                else if(candyAndAmount.containsKey("Crunch")){
                    candyAndAmount.replace("Crunch", (candyAndAmount.get("Crunch") + 1));
                    purchasedCandies.add("Crunch");
                    if(candyAndAmount.get("Crunch") == 5){
                        crunchButton.setIcon(tnSoldOut);
                    }
                    total += 1.50;
                    candies.add(0,"Crunch");
                    candies.remove(candies.lastIndexOf("Crunch"));
                }
                else{
                    candyAndAmount.put("Crunch", 1);
                    candies.add(0,"Crunch");
                    purchasedCandies.add("Crunch");
                    total += 1.50;
                }
                cart.setText("");
                
                for(String candy : candies){
                    cart.append(candyAndAmount.get(candy) + " " + candy + "\n");
                }
            
            totalPriceLabel.setText("Cost: $" + decFormat.format(total));
            }
            if(e.getSource() == mandmsButton){
                if(mandmsButton.getIcon() == tnSoldOut){
                    JOptionPane.showMessageDialog(mandmsButton, "Out of stock!", "ERROR", JOptionPane.ERROR_MESSAGE);
                }
                else if(candyAndAmount.containsKey("M&M's")){
                    candyAndAmount.replace("M&M's", (candyAndAmount.get("M&M's") + 1));
                    purchasedCandies.add("M&M's");
                    if(candyAndAmount.get("M&M's") == 5){
                        mandmsButton.setIcon(tnSoldOut);
                    }
                    total += 3.45;
                    candies.add(0,"M&M's");
                    candies.remove(candies.lastIndexOf("M&M's"));
                }
                else{
                    candyAndAmount.put("M&M's", 1);
                    candies.add(0,"M&M's");
                    purchasedCandies.add("M&M's");
                    total += 3.45;
                }
                cart.setText("");
                
                for(String candy : candies){
                    cart.append(candyAndAmount.get(candy) + " " + candy + "\n");
                }
            
            totalPriceLabel.setText("Cost: $" + decFormat.format(total));
            }
            if(e.getSource() == threeMusketeersButton){
                if(threeMusketeersButton.getIcon() == tnSoldOut){
                    JOptionPane.showMessageDialog(threeMusketeersButton, "Out of stock!", "ERROR", JOptionPane.ERROR_MESSAGE);
                }
                else if(candyAndAmount.containsKey("Three Musketeers")){
                    candyAndAmount.replace("Three Musketeers", (candyAndAmount.get("Three Musketeers") + 1));
                    purchasedCandies.add("Three Musketeers");
                    if(candyAndAmount.get("Three Musketeers") == 5){
                        threeMusketeersButton.setIcon(tnSoldOut);
                    }
                    total += 2.00;
                    candies.add(0,"Three Musketeers");
                    candies.remove(candies.lastIndexOf("Three Musketeers"));
                }
                else{
                    candyAndAmount.put("Three Musketeers", 1);
                    candies.add(0,"Three Musketeers");
                    purchasedCandies.add("Three Musketeers");
                    total += 2.00;
                }
                cart.setText("");
                
                for(String candy : candies){
                    cart.append(candyAndAmount.get(candy) + " " + candy + "\n");
                }
            
            totalPriceLabel.setText("Cost: $" + decFormat.format(total));
            }
            if(e.getSource() == removeAll){
                candies.clear();
                candyAndAmount.clear();
                cart.setText("");
                total = 0.00;
                totalPriceLabel.setText("Cost: $0.00");
                hersheysButton.setIcon(tnHersheys);
                mandmsButton.setIcon(tnMandms);
                twixButton.setIcon(tnTwix);
                reesesButton.setIcon(tnReeses);
                threeMusketeersButton.setIcon(tnThreeMusks);
                crunchButton.setIcon(tnCrunch);
            }
            if(e.getSource() == purchase){
                System.exit(0);//closes the system
            }
            if(e.getSource() == removeItem){ 
                //basically go through the same process as you would with adding a candy, except subtract the value from the key of the candy
                //then reset the cart to 0, reprint the cart with the updated total
                //if the value is 0 for the candy, remove the candy from the "candies" list by using: remove(indexOf(candy));
                String lastCandy = purchasedCandies.get(purchasedCandies.size() - 1); //returns the string of the candy in the last position (most recently purchased candy)
                int lastIndex = purchasedCandies.size() - 1;
                purchasedCandies.remove(lastIndex); //removes the last integer of the candy
                

                if(lastCandy.equals("Reeses")){
                    if(reesesButton.getIcon() == tnSoldOut){
                        reesesButton.setIcon(tnReeses);
                    }
                    total -= 1.80;
                    totalPriceLabel.setText("Cost: $" + decFormat.format(total));
                    if(purchasedCandies.isEmpty()){
                        totalPriceLabel.setText("Cost: $0.00");
                    }
                    
                    candyAndAmount.replace("Reeses", (candyAndAmount.get("Reeses") - 1));
                    if(candyAndAmount.get("Reeses") == 0){
                        candyAndAmount.remove("Reeses");
                        candies.remove(candies.indexOf("Reeses"));
                        
                    }
                    
                    cart.setText("");
                    for(String candy : candies){
                        cart.append(candyAndAmount.get(candy) + " " + candy + "\n");
                    }
                    
                }
                if(lastCandy.equals("Crunch")){
                    if(crunchButton.getIcon() == tnSoldOut){
                        crunchButton.setIcon(tnCrunch);
                    }
                    total -= 1.50;
                    totalPriceLabel.setText("Cost: $" + decFormat.format(total));
                    if(purchasedCandies.isEmpty()){
                        totalPriceLabel.setText("Cost: $0.00");
                    }
                    candyAndAmount.replace("Crunch", (candyAndAmount.get("Crunch") - 1));
                    if(candyAndAmount.get("Crunch") == 0){
                        candyAndAmount.remove("Crunch");
                        candies.remove(candies.indexOf("Crunch"));
                        
                    }
                    
                    cart.setText("");
                    for(String candy : candies){
                        cart.append(candyAndAmount.get(candy) + " " + candy + "\n");
                    }
                    
                    
                    
                }
                if(lastCandy.equals("M&M's")){
                    if(mandmsButton.getIcon() == tnSoldOut){
                        mandmsButton.setIcon(tnMandms);
                    }
                    total -= 3.45;
                    totalPriceLabel.setText("Cost: $" + decFormat.format(total));
                    if(purchasedCandies.isEmpty()){
                        totalPriceLabel.setText("Cost: $0.00");
                    }
                    candyAndAmount.replace("M&M's", (candyAndAmount.get("M&M's") - 1));
                    if(candyAndAmount.get("M&M's") == 0){
                        candyAndAmount.remove("M&M's");
                        candies.remove(candies.indexOf("M&M's"));
                        
                    }
                    cart.setText("");
                    for(String candy : candies){
                        cart.append(candyAndAmount.get(candy) + " " + candy + "\n");
                    }
                    
                    
                }
                if(lastCandy.equals("Twix")){
                    if(twixButton.getIcon() == tnSoldOut){
                        twixButton.setIcon(tnTwix);
                    }
                    total -= 1.50;
                    totalPriceLabel.setText("Cost: $" + decFormat.format(total));
                    if(purchasedCandies.isEmpty()){
                        totalPriceLabel.setText("Cost: $0.00");
                    }
                    candyAndAmount.replace("Twix", (candyAndAmount.get("Twix") - 1));
                    if(candyAndAmount.get("Twix") == 0){
                        candyAndAmount.remove("Twix");
                        candies.remove(candies.indexOf("Twix"));
                        
                    }
                    cart.setText("");
                    for(String candy : candies){
                        cart.append(candyAndAmount.get(candy) + " " + candy + "\n");
                    }
                    
                    
                    
                }
                if(lastCandy.equals("Three Musketeers")){
                    if(threeMusketeersButton.getIcon() == tnSoldOut){
                        threeMusketeersButton.setIcon(tnThreeMusks);
                    }
                    total -= 2.00;
                    totalPriceLabel.setText("Cost: $" + decFormat.format(total));
                    if(purchasedCandies.isEmpty()){
                        totalPriceLabel.setText("Cost: $0.00");
                    }
                    candyAndAmount.replace("Three Musketeers", (candyAndAmount.get("Three Musketeers") - 1));
                    if(candyAndAmount.get("Three Musketeers") == 0){
                        candyAndAmount.remove("Three Musketeers");
                        candies.remove(candies.indexOf("Three Musketeers"));
                        
                    }
                    cart.setText("");
                    for(String candy : candies){
                        cart.append(candyAndAmount.get(candy) + " " + candy + "\n");
                    }
                    
                    
                }
                if(lastCandy.equals("Hersheys")){
                    if(hersheysButton.getIcon() == tnSoldOut){
                        hersheysButton.setIcon(tnHersheys);
                    }
                    total -= 2.75;
                    totalPriceLabel.setText("Cost: $" + decFormat.format(total));
                    if(purchasedCandies.isEmpty()){
                        totalPriceLabel.setText("Cost: $0.00");
                    }
                    candyAndAmount.replace("Hersheys", (candyAndAmount.get("Hersheys") - 1));
                    if(candyAndAmount.get("Hersheys") == 0){
                        candyAndAmount.remove("Hersheys");
                        candies.remove(candies.indexOf("Hersheys"));
                        
                    }
                    cart.setText("");
                    for(String candy : candies){
                        cart.append(candyAndAmount.get(candy) + " " + candy + "\n");
                    }
                    
                    
                }
            }

        }
    }
}
