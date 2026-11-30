class Cashier {
    private Map<Integer, Integer> pMap = new HashMap<>();
    int count = 0;  
    int n, discount;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        for(int i = 0; i < products.length; i++) {
            pMap.put(products[i], prices[i]);
        }

        this.n = n;
        this.discount = discount;
    }
    
    public double getBill(int[] product, int[] amount) {
        count++;
        double bill = 0.0;

        for(int i = 0; i < product.length; i++) {
            bill += (pMap.get(product[i]) * amount[i] * 1.0);
        }

        if(count % n == 0) {
            bill = bill * ((100 - discount) / 100.0);
        }

        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */