class Atoz {
    public static void main(String args[]) {

        char ch = args[0].charAt(0);

        for(char c = ch; c <= 'Z'; c++) {
            System.out.print(c + " ");
        }
    }
}
