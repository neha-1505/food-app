import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class MealMatrixUI {

    static JFrame frame;
    static boolean isMember = false;
    static String user = "";

    static ArrayList<String> cart = new ArrayList<>();
    static int restaurantTotal = 0;

    static int[][] chart = new int[5][2];

    public static void main(String[] args) {

        frame = new JFrame("MealMatrix");
        frame.setSize(400, 700);
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(255,228,225));

        showHome();

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    // BUTTON
    static JButton btn(String t,int x,int y){
        JButton b=new JButton(t);

        int width = 180;
        x = (400 - width)/2;

        b.setBounds(x,y,width,40);
        b.setBackground(new Color(255,105,180));
        b.setForeground(Color.white);
        b.setFocusPainted(false);
        b.setFont(new Font("Segoe UI",Font.BOLD,14));

        return b;
    }

    // HOME
    static void showHome(){

        frame.getContentPane().removeAll();

        JLabel title = new JLabel("🍽️ MealMatrix");
        title.setBounds(0,120,400,30);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI",Font.BOLD,22));

        JButton login = btn("Login",0,250);
        JButton register = btn("Register",0,310);

        frame.add(title);
        frame.add(login);
        frame.add(register);

        login.addActionListener(e->showLogin());
        register.addActionListener(e->showRegister());

        frame.repaint();
    }

    // LOGIN
    static void showLogin(){

        frame.getContentPane().removeAll();

        JLabel n = new JLabel("Enter Name:");
        n.setBounds(50,200,200,20);

        JTextField name = new JTextField();
        name.setBounds(50,220,300,30);

        JLabel m = new JLabel("Enter Mobile:");
        m.setBounds(50,260,200,20);

        JTextField mob = new JTextField();
        mob.setBounds(50,280,300,30);

        JButton submit = btn("Login",0,350);

        frame.add(n); frame.add(name);
        frame.add(m); frame.add(mob);
        frame.add(submit);

        submit.addActionListener(e->{
            user = name.getText();
            JOptionPane.showMessageDialog(frame,"Login Successful ✅");
            showMember();
        });

        frame.repaint();
    }

    // REGISTER
    static void showRegister(){

        frame.getContentPane().removeAll();

        JLabel n = new JLabel("Enter Name:");
        n.setBounds(50,200,200,20);

        JTextField name = new JTextField();
        name.setBounds(50,220,300,30);

        JLabel m = new JLabel("Enter Mobile:");
        m.setBounds(50,260,200,20);

        JTextField mob = new JTextField();
        mob.setBounds(50,280,300,30);

        JButton submit = btn("Register",0,350);

        frame.add(n); frame.add(name);
        frame.add(m); frame.add(mob);
        frame.add(submit);

        submit.addActionListener(e->{
            user = name.getText();
            JOptionPane.showMessageDialog(frame,"Registered Successfully ✅");
            showMember();
        });

        frame.repaint();
    }

    // MEMBER (FIXED)
    static void showMember(){

        frame.getContentPane().removeAll();

        JLabel label = new JLabel("Are you a Mess Member?");
        label.setBounds(0,200,400,30);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setFont(new Font("Segoe UI",Font.BOLD,16));

        JButton yes = btn("Yes",0,280);
        JButton no = btn("No",0,340);

        frame.add(label);
        frame.add(yes);
        frame.add(no);

        yes.addActionListener(e->{
            isMember = true;
            showMenu();
        });

        no.addActionListener(e->{
            isMember = false;
            showMenu();
        });

        frame.repaint();
    }

    // MENU
    static void showMenu(){

        frame.getContentPane().removeAll();

        JButton rest = btn("Restaurant",0,250);
        JButton mess = btn("Mess",0,310);

        frame.add(rest);
        frame.add(mess);

        if(isMember){
            JButton chartBtn = btn("View Chart",0,370);
            frame.add(chartBtn);
            chartBtn.addActionListener(e->showChart());
        }

        rest.addActionListener(e->restaurantType());
        mess.addActionListener(e->messMenu());

        frame.repaint();
    }

    // RESTAURANT
    static void restaurantType(){

        String[] opt={"Veg","Non-Veg"};
        int ch=JOptionPane.showOptionDialog(frame,"Select Type","Restaurant",0,0,null,opt,opt[0]);

        if(ch==0) vegMenu();
        else nonVegMenu();
    }

    static void vegMenu(){

        String[] opt={"Vaishali","Wadeshwar","Paneer","Cakes","Sweets"};

        int ch=JOptionPane.showOptionDialog(frame,"Select","Veg Menu",0,0,null,opt,opt[0]);

        if(ch==0) selectItem(new String[]{"Idli ₹50","Dosa ₹80"}, new int[]{50,80});
        else if(ch==1) selectItem(new String[]{"Upma ₹60","Poha ₹50"}, new int[]{60,50});
        else if(ch==2) selectItem(new String[]{"Paneer Butter ₹200","Paneer Tikka ₹180","Paneer Masala ₹190"}, new int[]{200,180,190});
        else if(ch==3) selectItem(new String[]{"Chocolate Cake ₹400","Black Forest ₹350","Butterscotch ₹380"}, new int[]{400,350,380});
        else selectItem(new String[]{"Rasmalai ₹120","Gulab Jamun ₹100","Kaju Katli ₹800"}, new int[]{120,100,800});
    }

    static void nonVegMenu(){
        selectItem(new String[]{"Chicken Biryani ₹250","Mutton Biryani ₹350"}, new int[]{250,350});
    }

    static void selectItem(String[] items,int[] price){

        int ch=JOptionPane.showOptionDialog(frame,"Select Item","Menu",0,0,null,items,items[0]);

        int qty=Integer.parseInt(JOptionPane.showInputDialog("Enter Quantity"));

        int cost=price[ch]*qty;

        restaurantTotal+=cost;
        cart.add(items[ch]+" x"+qty+" = ₹"+cost);

        int next=JOptionPane.showOptionDialog(frame,"Added ₹"+cost,"Cart",0,0,null,new String[]{"Add More","Checkout"},null);

        if(next==0) restaurantType();
        else showCart();
    }

    static void showCart(){

        String bill="===== CART =====\n\n";

        for(String s:cart) bill+=s+"\n";

        bill+="\nTotal ₹"+restaurantTotal;

        int ch=JOptionPane.showOptionDialog(frame,bill,"Cart",0,0,null,new String[]{"Checkout","Back"},null);

        if(ch==0) checkout();
        else showMenu();
    }

    static void checkout(){

        int finalTotal=restaurantTotal+50;

        String bill="===== BILL =====\n\n";

        for(String s:cart) bill+=s+"\n";

        bill+="\nFood ₹"+restaurantTotal;
        bill+="\nDelivery ₹50";
        bill+="\nFinal ₹"+finalTotal;

        JOptionPane.showMessageDialog(frame,bill);
        JOptionPane.showMessageDialog(frame,"💳 Pay Now");
        JOptionPane.showMessageDialog(frame,"✅ Order Placed\n📦 30 min delivery");

        cart.clear();
        restaurantTotal=0;

        showMenu();
    }

    // MESS
    static void messMenu(){

        String[] opt={"Thali ₹120","Dal Rice ₹60","Bhaji Chapati"};

        int ch=JOptionPane.showOptionDialog(frame,"Mess Menu","Mess",0,0,null,opt,opt[0]);

        int price=0;

        if(ch==0){
            JOptionPane.showMessageDialog(frame,"Thali Selected ₹120");
            price=120;
        }
        else if(ch==1){
            int q=Integer.parseInt(JOptionPane.showInputDialog("Qty"));
            price=60*q;
        }
        else{
            int q=Integer.parseInt(JOptionPane.showInputDialog("Roti Qty"));
            price=40+(8*q);
        }

        if(isMember){
            int d=Integer.parseInt(JOptionPane.showInputDialog("Day 1-5"));
            int t=JOptionPane.showOptionDialog(frame,"Time","",0,0,null,new String[]{"Morning","Night"},null);
            chart[d-1][t]+=price;
            JOptionPane.showMessageDialog(frame,"Added to Chart ₹"+price);
        }
        else{
            int finalBill=price+50;
            JOptionPane.showMessageDialog(frame,"Total ₹"+finalBill);
        }
    }

    // CHART
    static void showChart(){

        String s="===== 📊 5 DAYS MESS CHART =====\n\n";
        int total=0;

        for(int i=0;i<5;i++){
            int m=chart[i][0];
            int n=chart[i][1];
            int d=m+n;
            total+=d;

            s+="Day "+(i+1)+" | Morning ₹"+m+" | Night ₹"+n+" | Total ₹"+d+"\n";
        }

        s+="\nTotal ₹"+total;

        JOptionPane.showMessageDialog(frame,s);
    }
}