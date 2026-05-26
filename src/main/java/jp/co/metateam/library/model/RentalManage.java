package jp.co.metateam.library.model;
 
import java.time.LocalDateTime;
import java.time.LocalDate;
 
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
 
/**
 * 貸出登録
 */
@Entity
@Table(name = "rental_manage")
public class RentalManage {
 
    @Id
    @Column(name = "id", nullable = false, unique = true)
    private Long id;
 
    @Column(name = "employee_id", nullable = false, unique = true)
    private String employeeId;
 
    @Column(name = "expected_rental_on")
    private LocalDate expectedRentalOn;
 
    @Column(name = "expected_return_on")
    private LocalDate expectedReturnOn;
 
    @Column(name = "stockId", nullable = false)
    private String stockId;
 
    @Column(name = "status", nullable = false)
    private Integer status;
 
    @Column(name = "rentaledAt")
    private LocalDate rentaledAt;
 
    @Column(name = "returnedAt")
    private LocalDate returnedAt;
 
    @Column(name = "canceledAt")
    private LocalDateTime canceledAt;
 
    @Column(name = "createdAt")
    private LocalDateTime createdAt;
 
    @Column(name = "updatedAt")
    private LocalDateTime updatedAt;
 
    /** Getters */
 
    public String getEmployeeId() {
        return employeeId;
    }
 
    public LocalDate getExpectedRentalOn() {
        return expectedRentalOn;
    }
 
    public LocalDate getExpectedReturnOn() {
        return expectedReturnOn;
    }
 
    public String getStockId() {
        return stockId;
    }
 
    public Integer getRentalStatus() {
        return status;
    }
    public LocalDate getRentaledAt() {
        return rentaledAt;
    }
 
    public LocalDate getReturnedAt() {
        return returnedAt;
    }
 
    public LocalDateTime getCanceledAt() {
        return canceledAt;
    }
 
    public LocalDateTime GetCreatedAt() {
        return createdAt;
    }
 
    public LocalDateTime GetUpdatedAt() {
        return updatedAt;
    }
 
    /** Setters */
 
    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }
 
    public void setExpectedRentalOn(LocalDate expected_rental_on) {
        this.expectedRentalOn = expected_rental_on;
    }
 
    public void setExpectedReturnOn(LocalDate expected_return_on) {
        this.expectedReturnOn = expected_return_on;
    }
 
    public void setStockId(String stockId) {
        this.stockId = stockId;
    }
 
    public void setStatus(Integer status) {
        this.status = status;
    }
 
    public void setRentaledAt(LocalDate rentaledAt) {
        this.rentaledAt = rentaledAt;
    }
 
    public void setReturnedAt(LocalDate returnedAt) {
        this.returnedAt = returnedAt;
    }
 
    public void setCanceledAt(LocalDateTime canceledAt) {
        this.canceledAt = canceledAt;
    }
   
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }  
 
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
 