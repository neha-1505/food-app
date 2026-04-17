import java.util.*;

public class TestJDBC {

    static Scanner sc = new Scanner(System.in);

    static String user = "";
    static boolean isMember = false;

    static int total = 0;

    static int[][] chart = new int[5][2];

    // 🔴 restaurant cart
    static int restaurantTotal = 0;
    static List<String> restaurantCart = new ArrayList<>();

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== FOOD APP =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                System.out.print("Enter Name: ");
                user = sc.nextLine();

                System.out.print("Enter Mobile: ");
                sc.nextLine();

                System.out.println("Registered Successfully ✅");
            }

            else if (ch == 2) {

                System.out.print("Enter Name: ");
                user = sc.nextLine();

                System.out.print("Enter Mobile: ");
                sc.nextLine();

                System.out.println("Login Successful ✅");

                System.out.println("Are you mess member?");
                System.out.println("1. Yes");
                System.out.println("2. No");
                System.out.print("Enter your choice: ");
                int m = sc.nextInt();

                if (m == 1) isMember = true;

                mainMenu();
            }

            else break;
        }
    }

    // ================= MAIN MENU =================
    static void mainMenu() {

        while (true) {

            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Restaurant Menu");
            System.out.println("2. Mess Menu");
            if (isMember) System.out.println("3. View Chart");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();

            if (ch == 1) restaurantMenu();
            else if (ch == 2) messMenu(); // 👈 untouched
            else if (ch == 3 && isMember) viewChart();
            else break;
        }
    }

    // ================= RESTAURANT =================
    static void restaurantMenu() {

        System.out.println("\n1. Veg");
        System.out.println("2. Non-Veg");
        System.out.print("Enter your choice: ");
        int type = sc.nextInt();

        int price = 0, qty;
        String itemName = "";

        if (type == 1) {

            System.out.println("\n1. Vaishali");
            System.out.println("2. Wadeshwar");
            System.out.println("3. Paneer");
            System.out.println("4. Cakes");
            System.out.println("5. Sweets");

            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();

            if (ch == 1) {
                System.out.println("1. Idli ₹50");
                System.out.println("2. Dosa ₹80");
                int v = sc.nextInt();
                System.out.print("Enter quantity: ");
                qty = sc.nextInt();
                price = (v == 1 ? 50 : 80) * qty;
                itemName = "Vaishali Item";
            }

            else if (ch == 2) {
                System.out.println("1. Upma ₹60");
                System.out.println("2. Poha ₹50");
                int w = sc.nextInt();
                System.out.print("Enter quantity: ");
                qty = sc.nextInt();
                price = (w == 1 ? 60 : 50) * qty;
                itemName = "Wadeshwar Item";
            }

            else if (ch == 3) {
                System.out.println("1. Paneer Butter ₹200(ashoka pimpri)");
                System.out.println("2. Paneer Tikka ₹180( garden resto)");
                System.out.println("3. Paneer Masala ₹190(indrayni)");
                int p = sc.nextInt();
                System.out.print("Enter quantity: ");
                qty = sc.nextInt();
                int[] pr = {200,180,190};
                price = pr[p-1] * qty;
                itemName = "Paneer";
            }

            else if (ch == 4) {
                System.out.println("1. Chocolate Cake ₹400(cake zone)");
                System.out.println("2. Black Forest ₹350(cake story)");
                System.out.println("3. Butterscotch ₹380( cake basket)");
                int c = sc.nextInt();
                System.out.print("Enter quantity: ");
                qty = sc.nextInt();
                int[] pr = {400,350,380};
                price = pr[c-1] * qty;
                itemName = "Cake";
            }

            else {
                System.out.println("1. Rasmalai ₹120(pradeep sweets)");
                System.out.println("2. Gulab Jamun ₹100(bikaner sweets)");
                System.out.println("3. Kaju Katli ₹800( pradeep sweets)");
                int s = sc.nextInt();
                System.out.print("Enter quantity: ");
                qty = sc.nextInt();
                int[] pr = {120,100,800};
                price = pr[s-1] * qty;
                itemName = "Sweet";
            }
        }

        else {
            System.out.println("\n1. Chicken Biryani ₹250");
            System.out.println("2. Mutton Biryani ₹350");

            int x = sc.nextInt();
            System.out.print("Enter quantity: ");
            qty = sc.nextInt();

            price = (x == 1 ? 250 : 350) * qty;
            itemName = "NonVeg Item";
        }

        // 🔥 ADD TO CART
        restaurantTotal += price;
        restaurantCart.add(itemName + " ₹" + price);

        System.out.println("Added to cart = ₹" + price);
        System.out.println("Restaurant Total = ₹" + restaurantTotal);

        restaurantNextStep();
    }

    static void restaurantNextStep() {

        System.out.println("\n1. Add More Items");
        System.out.println("2. Checkout");

        System.out.print("Enter your choice: ");
        int ch = sc.nextInt();

        if (ch == 1) {
            restaurantMenu();
        } else {
            restaurantCheckout();
        }
    }

    static void restaurantCheckout() {

        System.out.println("\n===== RESTAURANT BILL =====");

        for (String item : restaurantCart) {
            System.out.println(item);
        }

        int finalTotal = restaurantTotal + 50;

        System.out.println("----------------------");
        System.out.println("Food Total = ₹" + restaurantTotal);
        System.out.println("Delivery Charge = ₹50");
        System.out.println("Final Total = ₹" + finalTotal);

        System.out.println("\n1. Pay Now");
        sc.nextInt();

        System.out.println("\n✅ Order placed successfully!");
        System.out.println("📦 Delivered in 30 minutes");

        restaurantCart.clear();
        restaurantTotal = 0;
    }

    // ================= MESS (UNCHANGED) =================
   static void messMenu() {

    System.out.println("\n===== MESS MENU =====");
    System.out.println("1. Thali ₹120");
    System.out.println("2. Dal Rice ₹60");
    System.out.println("3. Bhaji Chapati");

    System.out.print("Enter your choice: ");
    int ch = sc.nextInt();

    int price = 0;

    // ================= THALI =================
    if (ch == 1) {

        System.out.println("\nSelect Bhaji:");
        System.out.println("1. Bhendi ₹50");
        System.out.println("2. Methi ₹50");
        System.out.println("3. Potato ₹40");
        System.out.println("4. Tomato ₹40");
        System.out.print("Enter your choice: ");
        sc.nextInt();

        System.out.println("\nSelect Roti:");
        System.out.println("1. Wheat ₹8");
        System.out.println("2. Jowar ₹12");
        System.out.println("3. Bajri ₹12");
        System.out.print("Enter your choice: ");
        sc.nextInt();

        System.out.print("Enter number of rotis (max 5): ");
        int qty = sc.nextInt();

        if (qty > 5) qty = 5;

        System.out.println("\nSelect Sweet:");
        System.out.println("1. Rasmalai");
        System.out.println("2. Gulab Jamun");
        System.out.print("Enter your choice: ");
        sc.nextInt();

        price = 120;
    }

    // ================= DAL RICE =================
    else if (ch == 2) {

        System.out.print("Enter quantity: ");
        int q = sc.nextInt();

        price = 60 * q;
    }

    // ================= BHAJI CHAPATI =================
    else {

        System.out.println("\nSelect Bhaji:");
        System.out.println("1. Bhendi ₹50");
        System.out.println("2. Methi ₹50");
        System.out.println("3. Potato ₹40");
        System.out.println("4. Tomato ₹40");
        System.out.print("Enter your choice: ");
        int b = sc.nextInt();

        int bhajiPrice = (b == 1 || b == 2) ? 50 : 40;

        System.out.println("\nSelect Roti:");
        System.out.println("1. Wheat ₹8");
        System.out.println("2. Jowar ₹12");
        System.out.println("3. Bajri ₹12");
        System.out.print("Enter your choice: ");
        int r = sc.nextInt();

        int rotiPrice = (r == 1) ? 8 : 12;

        System.out.print("Enter number of rotis (max 5): ");
        int qty = sc.nextInt();

        if (qty > 5) qty = 5;

        price = bhajiPrice + (rotiPrice * qty);
    }

    // ================= MEMBER LOGIC =================
    if (isMember) {

        System.out.print("\nEnter Day (1-5): ");
        int d = sc.nextInt();

        System.out.println("1. Morning");
        System.out.println("2. Night");
        System.out.print("Enter your choice: ");
        int t = sc.nextInt();

        chart[d - 1][t - 1] += price;

        System.out.println("✅ Added to Mess Chart ₹" + price);
    }

    // ================= NON-MEMBER FLOW =================
    else {

        System.out.println("\n1. Take Away");
        System.out.println("2. Home Delivery (+₹50)");
        System.out.print("Enter your choice: ");
        int mode = sc.nextInt();

        if (mode == 2) {

            int finalBill = price + 50;

            System.out.println("\n===== BILL =====");
            System.out.println("Food Price = ₹" + price);
            System.out.println("Delivery Charge = ₹50");
            System.out.println("Total = ₹" + finalBill);

            System.out.println("\n1. Pay Now");
            sc.nextInt();

            System.out.println("✅ Payment Done");
            System.out.println("📦 Delivered in 30 minutes");

        } else {

            System.out.println("\nSelect Slot:");
            System.out.println("1. 1 PM");
            System.out.println("2. 2 PM");
            System.out.println("3. 3 PM");
            System.out.println("4. 4 PM");

            sc.nextInt();

            System.out.println("✅ Order Ready");
            System.out.println("Visit at selected time");
        }
    }
}
    // ================= CHART =================
    static void viewChart() {

    System.out.println("\n===== 📊 5 DAYS MESS CHART =====");

    int grandTotal = 0;

    for (int i = 0; i < 5; i++) {

        int morning = chart[i][0];
        int night = chart[i][1];
        int dayTotal = morning + night;

        grandTotal += dayTotal;

        System.out.println(
                "Day " + (i + 1) +
                " | Morning ₹" + morning +
                " | Night ₹" + night +
                " | Total ₹" + dayTotal
        );
    }

    System.out.println("--------------------------");
    System.out.println("5 Days Total = ₹" + grandTotal);
}
}