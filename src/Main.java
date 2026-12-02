void main() {
    int dailyRate = 400;
    int days = 18;
    int revenue = dailyRate * days;
    System.out.println("Revenue: " + revenue + " €");

    if (dailyRate == 500) {
        System.out.println("The daily rate is exactly at the threshold.");
    } else {
        System.out.println("The daily rate is below the threshold.");
    }

    for(int i = 1; i <= days; i++) {
        System.out.println("Day " + i + ": Revenue so far: " + (dailyRate * i) + " €");
    }
}