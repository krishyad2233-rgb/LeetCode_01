class Cashier {
    int n;
    int discount;
    int count;
    HashMap<Integer, Integer> map;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.count = 0;
        map = new HashMap<>();
        for (int i = 0; i < products.length; i++) {
            map.put(products[i], prices[i]);
        }
    }
    public double getBill(int[] product, int[] amount) {
        double bill = 0;
        for (int i = 0; i < product.length; i++) {
            bill += (double) map.get(product[i]) * amount[i];
        }
        count++;
        if (count % n == 0) {
            bill = bill * (100 - discount) / 100.0;
        }
        return bill;
    }
}