class BranchOneDemo {
    static void printSteps() {
        int limit = 3;
        for (int step = 0; step <= limit; step++) {
            System.out.println("Branch one step " + step);
        }
    }

    static String owner() {
        return "branch-1";
    }

    static String note() {
        return "branch one ready for rebase";
    }
}
