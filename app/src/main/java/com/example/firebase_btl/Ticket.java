package com.example.firebase_btl;

public class Ticket {
    private String userId;
    private String movieId;
    private String movieTitle;
    private long bookingTime;
    private long showTime; // Thời gian chiếu (timestamp)

    public Ticket() {}

    public Ticket(String userId, String movieId, String movieTitle, long bookingTime, long showTime) {
        this.userId = userId;
        this.movieId = movieId;
        this.movieTitle = movieTitle;
        this.bookingTime = bookingTime;
        this.showTime = showTime;
    }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    public String getMovieId() { return movieId; }
    public void setMovieId(String movieId) { this.movieId = movieId; }
    public String getMovieTitle() { return movieTitle; }
    public void setMovieTitle(String movieTitle) { this.movieTitle = movieTitle; }
    public long getBookingTime() { return bookingTime; }
    public void setBookingTime(long bookingTime) { this.bookingTime = bookingTime; }
    public long getShowTime() { return showTime; }
    public void setShowTime(long showTime) { this.showTime = showTime; }
}