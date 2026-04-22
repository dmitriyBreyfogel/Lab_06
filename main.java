class MainDemo {
    public static void main(String[] args) {
        int limit = 3;
        for (int index = 0; index <= limit; index++) {
            System.out.println("Main item " + index);
        }
    }

    static String owner() {
        return "main";
    }

    static String message() {
        return "main branch ready for rebase";
    }
}
