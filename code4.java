class OutOfStockException extends Exception {
    OutOfStockException(String msg) {
        super(msg);
    }
}

class Shop {
    int stock = 5;
    void buy(int qty) throws OutOfStockException {
        if (qty > stock)
            throw new OutOfStockException("Not enough stock");
        else
            System.out.println("Purchase successful");
    }

    public static void main(String[] args) {
        Shop s = new Shop();
        try {
            s.buy(10);
        } catch (OutOfStockException e) {
            System.out.println(e.getMessage());
        }
    }
}
