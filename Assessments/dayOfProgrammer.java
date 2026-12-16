class Result {

    /*
     * Complete the 'dayOfProgrammer' function below.
     *
     * The function is expected to return a STRING.
     * The function accepts INTEGER year as parameter.
     */

    public static String dayOfProgrammer(int year) {
    if (year == 1918) {
        return "26.09.1918";
    }
    
    boolean isLeap;
    if (year < 1918) {
        // Julian calendar leap year rule
        isLeap = (year % 4 == 0);
    } else {
        // Gregorian calendar leap year rule
        isLeap = (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
    }
    
    if (isLeap) {
        return "12.09." + year;
    } else {
        return "13.09." + year;
    }
}

}
