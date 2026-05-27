package jp.co.metateam.library.model;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Setter;
import lombok.Getter;
@Getter
@Setter
public class RentalManageDto {

    /** 社員番号 */
    @NotBlank(message = "社員番号は必須です")
    @Size(max = 50)
    private String employeeId;

    /** 貸出予定日 */
    @NotNull(message = "貸出予定日は必須項目です")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate expectedRentalOn;

    /** 返却予定日 */
    @NotNull(message = "返却予定日は必須項目です")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate expectedReturnOn;

    /** 在庫管理番号 */
    @NotBlank(message = "在庫管理番号は必須項目です")
    @Size(max = 20)
    private String stockId;

    /** 貸出ステータス */
    @NotNull(message = "貸出ステータスの選択は必須項目です")
    private Integer status;
 
}