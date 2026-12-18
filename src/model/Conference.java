package model;
2
3 public class Conference extends Event {
4 private int days;
5 private double mealFeePerDay;
6
7 public Conference(String eventCode, String title, double basePrice, int days,
double mealFeePerDay) {
8 super(eventCode, title, basePrice);
9 setDays(days);
10 setMealFeePerDay(mealFeePerDay);
11 }
12
13 public int getDays() {
14 return days;
15 }
16
17 public void setDays(int days) {
18 if (days <= 0) {
19 throw new IllegalArgumentException("Days must be positive.");
20 }
21 this.days = days;
22 }
23
24 public double getMealFeePerDay() {
25 return mealFeePerDay;
26 }
27
28 public void setMealFeePerDay(double mealFeePerDay) {
29 if (mealFeePerDay < 0) {
30 throw new IllegalArgumentException("Meal fee per day cannot be negative.");
31 }
32 this.mealFeePerDay = mealFeePerDay;
33 }
34
35 @Override
36 public double calculateTicketPrice() {
37 double total = getBasePrice() + (days * mealFeePerDay);
38 return total < 0 ? 0.0 : total;
39 }
40
