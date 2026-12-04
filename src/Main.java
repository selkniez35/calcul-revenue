static final int THRESHOLD = 500;

void main() {
    int dailyRate = 400;
    int days = 18;

    String message = compareThreshold(dailyRate);
    System.out.println(message);

    for (int day = 1; day <= days; day++) {

        if (day % 5 == 0) {
            System.out.println("--- End of week ---");
        }
    }

}

int calculateRevenue(int dailyRate, int days) {
    return dailyRate * days;
}

String compareThreshold(int dailyRate) {
    if (dailyRate > THRESHOLD) {
        return "The daily rate is above the threshold.";
    } else if (dailyRate == THRESHOLD) {
        return "The daily rate is exactly at the threshold.";
    } else {
        return "The daily rate is below the threshold.";
    }
}