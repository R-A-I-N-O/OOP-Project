package model;

// كلاس الماتش الرياضي، بيورث من Event وبيزود الفريقين ورسوم الاستاد
public class SportsMatch extends Event {
    private String homeTeam;
    private String awayTeam;
    private double stadiumSurcharge;

    // بنبعت الأساسيات للأب ونظبط الفريقين وزيادة الاستاد
    public SportsMatch(String eventCode, String title, double basePrice,
                       String homeTeam, String awayTeam, double stadiumSurcharge) {
        super(eventCode, title, basePrice);
        setHomeTeam(homeTeam);
        setAwayTeam(awayTeam);
        setStadiumSurcharge(stadiumSurcharge);
    }

    // رجّع اسم صاحب الأرض
    public String getHomeTeam() {
        return homeTeam;
    }

    // تعديل اسم صاحب الأرض مع التأكد إنه مش فاضي
    public void setHomeTeam(String homeTeam) {
        if (homeTeam == null || homeTeam.trim().isEmpty()) {
            throw new IllegalArgumentException("Home team cannot be empty.");
        }
        this.homeTeam = homeTeam;
    }

    // رجّع اسم الفريق الضيف
    public String getAwayTeam() {
        return awayTeam;
    }

    // تعديل اسم الفريق الضيف مع التأكد إنه مش فاضي
    public void setAwayTeam(String awayTeam) {
        if (awayTeam == null || awayTeam.trim().isEmpty()) {
            throw new IllegalArgumentException("Away team cannot be empty.");
        }
        this.awayTeam = awayTeam;
    }

    // رجّع رسوم الاستاد الإضافية
    public double getStadiumSurcharge() {
        return stadiumSurcharge;
    }

    // تعديل رسوم الاستاد مع منع القيم السالبة
    public void setStadiumSurcharge(double stadiumSurcharge) {
        if (stadiumSurcharge < 0) {
            throw new IllegalArgumentException("Stadium surcharge cannot be negative.");
        }
        this.stadiumSurcharge = stadiumSurcharge;
    }

    // حساب سعر التذكرة: الأساسي + رسوم الاستاد، ولو طلع سالب نرجع صفر
    @Override
    public double calculateTicketPrice() {
        double total = getBasePrice() + stadiumSurcharge;
        return total < 0 ? 0.0 : total;
    }
}
