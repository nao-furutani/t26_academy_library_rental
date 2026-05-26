package jp.co.metateam.library.service;

import java.util.List;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jp.co.metateam.library.model.RentalManage;
import jp.co.metateam.library.model.RentalManageDto;
import jp.co.metateam.library.repository.RentalManageRepository;
import lombok.extern.log4j.Log4j2;
@Log4j2
@Service
public class RentalManageService {

    private final RentalManageRepository rentalManageRepository;

    @Autowired
    public RentalManageService(RentalManageRepository rentalManageRepository) {
        this.rentalManageRepository = rentalManageRepository;
    }

    public List<RentalManage> findAll() {
        return this.rentalManageRepository.findAll();
    }

    public Optional<RentalManage> findById(Long id) {
        return this.rentalManageRepository.findById(id);
    }

    public List<RentalManageDto> findAvailableWithStockCount() {
        List<RentalManage> rentals = this.rentalManageRepository.findAll();
        List<RentalManageDto> rentalManageDtoList = new ArrayList<>();
        for (RentalManage rentalManage : rentals) {
            RentalManageDto rentalManageDto = new RentalManageDto();
            rentalManageDto.setEmployeeId(rentalManage.getEmployeeId());
            rentalManageDto.setExpectedRentalOn(rentalManage.getExpectedRentalOn());
            rentalManageDto.setExpectedReturnOn(rentalManage.getExpectedReturnOn());
            rentalManageDto.setStatus(rentalManage.getRentalStatus());
            rentalManageDtoList.add(rentalManageDto);
        }
        return rentalManageDtoList;
    }

    @Transactional
    public void save(RentalManageDto rentalManageDto) {
        try {
            LocalDate rentalDate = rentalManageDto.getExpectedRentalOn();
            LocalDate returnDate = rentalManageDto.getExpectedReturnOn();
            LocalDate today = LocalDate.now();
            Integer status = rentalManageDto.getStatus();

            // 1. ステータスチェック
            if (status == 2 || status == 3) {
                throw new IllegalArgumentException("貸出ステータスは「貸出待ち」もしくは「貸出中」を選択してください");
            }

            // 2. 日付とステータスの整合性チェック
            if (rentalDate.isBefore(today)) {
                if (status != 1) {
                    throw new IllegalArgumentException("過去日付では「貸出中」を選択してください");
                }
            } else if (rentalDate.isAfter(today)) {
                if (status != 0) {
                    throw new IllegalArgumentException("未来日付では「貸出待ち」を選択してください");
                }
            } else {
                if (status != 0 && status != 1) {
                    throw new IllegalArgumentException("本日日付では「貸出待ち」または「貸出中」を選択してください");
                }
            }

            // 3. 返却予定日チェック
            if (returnDate.isBefore(rentalDate)) {
                throw new IllegalArgumentException("返却予定日は貸出予定日より後の日付を入力してください");
            }

            // 4. 保存
            RentalManage rental = new RentalManage();
            rental.setEmployeeId(rentalManageDto.getEmployeeId());
            rental.setExpectedRentalOn(rentalDate);
            rental.setExpectedReturnOn(returnDate);
            rental.setStatus(status);
            rental.setStockId(rentalManageDto.getStockId());
            this.rentalManageRepository.save(rental);

        } catch (Exception e) {
            throw e;
        }
    }

    @Transactional
    public void update(Long id, RentalManageDto rentalDto) throws Exception {
        try {
            RentalManage updateTarget = this.rentalManageRepository.findById(id).orElse(null);
            if (updateTarget == null) {
                throw new Exception("Rental record not found.");
            }
            updateTarget.setEmployeeId(rentalDto.getEmployeeId());
            updateTarget.setExpectedRentalOn(rentalDto.getExpectedRentalOn());
            updateTarget.setExpectedReturnOn(rentalDto.getExpectedReturnOn());
            updateTarget.setStatus(rentalDto.getStatus());
            this.rentalManageRepository.save(updateTarget);
        } catch (Exception e) {
            throw e;
        }
    }
}