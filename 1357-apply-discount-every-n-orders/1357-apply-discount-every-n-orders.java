class Cashier {
    int c=0;
    Map<Integer,Integer> m;
    int dis=0;
    int nv=0;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        nv=n;
        dis=discount;
        m=new HashMap<>();
        for(int i=0;i<products.length;i++){
            m.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        c++;
        double bill=0;
        for(int i=0;i<product.length;i++){
            bill+=m.get(product[i])*amount[i];
        }
        if(c%nv==0){
            bill=bill*(100-dis)/100.0;
        }
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */