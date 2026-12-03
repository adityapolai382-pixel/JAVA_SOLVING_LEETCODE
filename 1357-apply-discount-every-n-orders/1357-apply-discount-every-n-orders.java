
class Cashier {

    int n;
    int discount;
    int count;
    int[] price;

    public Cashier(int n, int discount, int[] products, int[] prices) {

        this.n = n;
        this.discount = discount;
        this.count = 0;

        price = new int[201];

        for (int i = 0; i < products.length; i++) {
            price[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {

        count++;

        double bill = 0;

        for (int i = 0; i < product.length; i++) {
            bill += price[product[i]] * amount[i];
        }

        if (count % n == 0) {
            bill = bill * (100 - discount) / 100.0;
        }

        return bill;
    }
}
