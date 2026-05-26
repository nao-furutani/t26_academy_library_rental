package jp.co.metateam.library.model;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class RentalManageDto {

    @NotEmpty(message = "社員番号は必須です")
    @Size(max = 50)
    private String employeeId;

    @NotNull(message = "貸出予定日は必須です")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate expectedRentalOn;

    @NotNull(message = "返却予定日は必須です")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate expectedReturnOn;

    @NotEmpty(message = "在庫管理番号は必須です")
    @Size(max = 20)
    private String stockId;

    @NotNull(message = "貸出ステータスは必須です")
    private Integer status;

    /** getters */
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

    public Integer getStatus() {
        return status;
    }

    /** Setters */

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public void setExpectedRentalOn(LocalDate expectedRentalOn) {
        this.expectedRentalOn = expectedRentalOn;
    }

    public void setExpectedReturnOn(LocalDate expectedReturnOn) {
        this.expectedReturnOn = expectedReturnOn;
    }

    public void setStockId(String stockId) {
        this.stockId = stockId;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }
}