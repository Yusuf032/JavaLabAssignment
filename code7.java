class Box<T> {
    T value;
    void set(T value) {
        this.value = value;
    }
    T get() {
        return value;
    }

    public static void main(String[] args) {
        Box<String> b1 = new Box<>();
        b1.set("Hello,This is my Lab Assignment");
        System.out.println(b1.get());

        Box<Integer> b2 = new Box<>();
        b2.set(5);
        System.out.println(b2.get());
    }
}
