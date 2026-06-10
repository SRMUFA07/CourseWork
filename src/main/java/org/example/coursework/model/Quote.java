package org.example.coursework.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public class Quote {
    private long idQuote;
    private BigDecimal price;
    private LocalDate quoteDate;
    private LocalTime quoteTime;

    public Quote() {
    }

    public Quote(long idQuote, BigDecimal price, LocalDate quoteDate, LocalTime quoteTime) {
        this.idQuote = idQuote;
        this.price = price;
        this.quoteDate = quoteDate;
        this.quoteTime = quoteTime;
    }

    public long getIdQuote() {
        return idQuote;
    }

    public void setIdQuote(long idQuote) {
        this.idQuote = idQuote;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public LocalDate getQuoteDate() {
        return quoteDate;
    }

    public void setQuoteDate(LocalDate quoteDate) {
        this.quoteDate = quoteDate;
    }

    public LocalTime getQuoteTime() {
        return quoteTime;
    }

    public void setQuoteTime(LocalTime quoteTime) {
        this.quoteTime = quoteTime;
    }
}
