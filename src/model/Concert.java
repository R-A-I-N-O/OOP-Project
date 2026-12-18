package model;

// كلاس الحفلة، بيورث من Event وبيزود اسم الفنان ورسوم المسرح
public class Concert extends Event {
    private String artist;
    private double stageFee;

    // بنستلم بيانات الحفلة ونبعت الأساسيات للكلاس الأب
    public Concert(String eventCode, String title, double basePrice, String artist, double stageFee) {
        super(eventCode, title, basePrice);
        setArtist(artist);
        setStageFee(stageFee);
    }

    // رجّع اسم الفنان
    public String getArtist() {
        return artist;
    }

    // تعديل اسم المغني مع التأكد إنه مش فاضي
    public void setArtist(String artist) {
        if (artist == null || artist.trim().isEmpty()) {
            throw new IllegalArgumentException("Artist cannot be empty.");
        }
        this.artist = artist;
    }

    // رجّع رسوم المسرح
    public double getStageFee() {
        return stageFee;
    }

    // تعديل رسوم المسرح مع منع القيم السالبة
    public void setStageFee(double stageFee) {
        if (stageFee < 0) {
            throw new IllegalArgumentException("Stage fee cannot be negative.");
        }
        this.stageFee = stageFee;
    }

    // حساب سعر التذكرة ولو طلع بالسالب نرجع صفر
    @Override
    public double calculateTicketPrice() {
        double total = getBasePrice() + stageFee;
        return total < 0 ? 0.0 : total;
    }
}
