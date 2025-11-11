public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    int[] dataPoints;
    dataPoints = new int[100];
    System.out.println("Array Length " + dataPoints.length);
// task 2
    Random rnd = new Random();
    for (int i = 0; i < dataPoints.length; i++) {
        dataPoints[i] = rnd.nextInt(100) + 1;
    }
    for (int i = 0; i < dataPoints.length; i++) {
        if (i > 0) System.out.print(" | ");
        System.out.print(dataPoints[i]);
    }
    long sum = 0;
    for (int value : dataPoints) sum += value;
    double average = 0;
    average = sum / (double) dataPoints.length;
    System.out.printf("%nThe sum of dataPoints is %d and the average is %.2f.%n", sum, average);
    // task 5
    int searchVal1 = SafeInput.getRangedInt(in,"Enter a value to count (1-100): " ,1, 100);
    int foundPos = -1;
    for (int i = 0; i < dataPoints.length; i++) {
        if (dataPoints[i] == searchVal1) {
            foundPos = i;
            break;
        }
    }
    if (foundPos >= 0) {
        System.out.printf("The value %d was found at index %d.%n", searchVal1, foundPos);
    } else {
        System.out.printf("The value %d was not found in the array.%n", searchVal1);
    }
    //task8
    int min = dataPoints[0];
    int max = dataPoints[0];
    for (int v : dataPoints) {
        if (v < min) min = v;
        if (v > max) max = v;
    }
    System.out.printf("Minimum value in dataPoints is %d; maximum is %d.%n", min, max);
    System.out.println("Average of dataPoints is: " + getAverage(dataPoints));
}
public static double getAverage(int[] values) {
    if (values == null || values.length == 0) return Double.NaN;
    long sum = 0;
    for (int i = 0; i < values.length; i++) sum += values[i];
    return sum / (double) values.length;
}