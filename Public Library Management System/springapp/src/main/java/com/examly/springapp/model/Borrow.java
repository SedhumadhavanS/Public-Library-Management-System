package com.examly.springapp.model;

import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Borrow {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long borrowId;
    @ManyToOne
    private Book book;
    @ManyToOne
    private Member member;
    private Date borrowDate;
    private Date returnDate;
    public Borrow(){}
    public Borrow(Book book,Member member,Date borrowDate,Date returnDate){
        this.book=book;
        this.member=member;
        this.borrowDate=borrowDate;
        this.returnDate=returnDate;
    }
    public long getBorrowId(){
        return borrowId;
    }
    public void setBorrowId(long borrowId){
        this.borrowId=borrowId;
    }
    public Book getBook(){
        return book;
    }
    public void setBook(Book book){
        this.book=book;
    }
    public Member getMember(){
        return member;
    }
    public void setMember(Member member){
        this.member=member;
    }
    public Date getBorrowDate(){
        return borrowDate;
    }
    public void setBorrowDate(Date borrowDate){
        this.borrowDate=borrowDate;
    }
    public Date getReturnDate(){
        return returnDate;
    }
    public void setReturndate(Date returnDate){
        this.returnDate=returnDate;
    }

}
