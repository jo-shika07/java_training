class ReverseUtility {
    public static int reverseNumber(int num, int reversed) {
        if (num == 0) {
            return reversed;
        }
        int digit = num % 10;
        return reverseNumber(num / 10, reversed * 10 + digit);
    }
    public static void main(String[] args) {
        int original = 12345;
        int result = reverseNumber(original, 0);     
        System.out.println("Original: " + original);
        System.out.println("Reversed: " + result);
    }
}