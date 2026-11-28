package dsa_revision.newpractice;
// https://leetcode.com/problems/apply-discount-every-n-orders/

 class Cashier {
    int n;
    int discount;
    Map<Integer, Integer> ppMap;
    // int[] products;
    // int[] prices;
    int increment;

    // every nth customer we pay the discount 
    // get the products and find the prices and multiply with the amount that's it

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        // this.products = products;
        // this.prices = prices;
        this.increment = 1;
        ppMap = new HashMap<>();
        for (int i = 0; i < products.length; i++) {
            ppMap.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        //increment here every time and check if its fully divided by nth the apply discount;
        double sum = 0;
        for (int i = 0; i < product.length; i++) {
            sum = sum + (ppMap.get(product[i]) * amount[i]);
        }

        System.out.println("Sum " + sum + "increment%n  " + (increment % n));
        if (increment % n == 0) {
            // apply dis
            sum = sum * ((100 - discount) / 100.0);
        }
        System.out.println("Sum " + sum);
        increment++;
        return sum;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */