package model;

// كلاس المؤتمر، بيورث من Event وبيزود عدد الأيام ورسوم الوجبة في اليوم
public class Conference extends Event {
    private int days;
    private double mealFeePerDay;

    // بنبعت البيانات الأساسية للأب ونظبط الأيام ورسوم الوجبات
    public Conference(String eventCode, String title, double basePrice, int days, double mealFeePerDay) {
        super(eventCode, title, basePrice);
        setDays(days);
        setMealFeePerDay(mealFeePerDay);
    }

    // رجّع عدد الأيام
    public int getDays() {
        return days;
    }

    // تعديل عدد الأيام مع التأكد إنه أكبر من صفر
    public void setDays(int days) {
        if (days <= 0) {
            throw new IllegalArgumentException("Days must be positive.");
        }
        this.days = days;
    }

    // رجّع رسوم الوجبة لليوم الواحد
    public double getMealFeePerDay() {
        return mealFeePerDay;
    }

    // تعديل رسوم الوجبة مع منع السالب
    public void setMealFeePerDay(double mealFeePerDay) {
        if (mealFeePerDay < 0) {
            throw new IllegalArgumentException("Meal fee per day cannot be negative.");
        }
        this.mealFeePerDay = mealFeePerDay;
    }

    // حساب سعر التذكرة: الأساسي + (الأيام * رسوم الوجبة) ولو طلع سالب نخليه صفر
    @Override
    public double calculateTicketPrice() {
        double total = getBasePrice() + (days * mealFeePerDay);
        return total < 0 ? 0.0 : total;
    }
}
