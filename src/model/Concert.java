package model;
2
3 public class Concert extends Event {
4 private String artist;
5 private double stageFee;
6
7 public Concert(String eventCode, String title, double basePrice, String artist,
double stageFee) {
8 super(eventCode, title, basePrice);
9 setArtist(artist);
10 setStageFee(stageFee);
11 }
12
13 public String getArtist() {
14 return artist;
15 }
16
17 public void setArtist(String artist) {
18 if (artist == null || artist.trim().isEmpty()) {
19 throw new IllegalArgumentException("Artist cannot be empty.");
20 }
21 this.artist = artist;
22 }
23
24 public double getStageFee() {
25 return stageFee;
26 }
27
28 public void setStageFee(double stageFee) {
29 if (stageFee < 0) {
30 throw new IllegalArgumentException("Stage fee cannot be negative.");
31 }
32 this.stageFee = stageFee;
33 }
34
35 @Override
36 public double calculateTicketPrice() {
37 double total = getBasePrice() + stageFee;
38 return total < 0 ? 0.0 : total;
39 }
40 }
