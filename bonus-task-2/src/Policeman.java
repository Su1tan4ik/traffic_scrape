public  class check {
    public static boolean isPowerOfTwo(int x) {
        if (x <= 0) {
            return false;
        }
        while (x % 2 == 0) {
            x = x / 2;
        }
        return x == 1;
    }
}
