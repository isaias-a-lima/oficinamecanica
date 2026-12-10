package com.ikservices.oficinamecanica.inventory.application.usecases;

import java.time.LocalDate;

import com.ikservices.oficinamecanica.inventory.application.gateways.MovementRepository;
import com.ikservices.oficinamecanica.inventory.domain.InventoryId;
import com.ikservices.oficinamecanica.inventory.domain.InventoryMovement;
import com.ikservices.oficinamecanica.inventory.domain.enumerates.MovementTypeEnum;
import com.ikservices.oficinamecanica.inventory.domain.enumerates.SourceEnum;

public class GetBalanceByPart {
	private final MovementRepository repository;
	
	public GetBalanceByPart(MovementRepository repository) {
		this.repository = repository;
	}
	
	public Integer execute(Integer partId, Long workshopId) {
		
		LocalDate checkLastFinalBalanceDate = repository.getLastFinalBalanceDateByPart(partId, workshopId);
		
		boolean hasUpdated = false;
		
		if (checkLastFinalBalanceDate == null) {
			
			saveBalancePoint(partId, workshopId, null);
			hasUpdated = true;
		} else {		
		
			int diff = (LocalDate.now().getYear() + LocalDate.now().getMonthValue()) - (checkLastFinalBalanceDate.getYear() + checkLastFinalBalanceDate.getMonthValue());
			
			if (diff >= 2) {
				saveBalancePoint(partId, workshopId, checkLastFinalBalanceDate);				
				hasUpdated = true;
			}
		}
		
		LocalDate lastFinalBalanceDate = hasUpdated ? repository.getLastFinalBalanceDateByPart(partId, workshopId) : checkLastFinalBalanceDate;
		Integer lastFinalBalanceValue = repository.getLastFinalBalanceValueByPart(partId, workshopId, lastFinalBalanceDate);
		Integer movementQuantity = repository.getMovementQuantityByPart(partId, workshopId, lastFinalBalanceDate);
	
		return lastFinalBalanceValue + movementQuantity;
	}

	private void saveBalancePoint(Integer partId, Long workshopId, LocalDate lastFinalBalanceDate) {
		InventoryMovement inventoryMovement = new InventoryMovement();				
		inventoryMovement.setId(new InventoryId(workshopId, repository.getNextId(workshopId)));
		inventoryMovement.setMovementDate(LocalDate.of(LocalDate.now().getYear(), LocalDate.now().getMonthValue(), 1).minusDays(1));
		inventoryMovement.setMovementType(MovementTypeEnum.FINAL_BALANCE);
		inventoryMovement.setDocumentNumber(null);
		inventoryMovement.setPartId(partId);
		inventoryMovement.setQuantity(repository.getMovementQuantityByPart(partId, workshopId, lastFinalBalanceDate));
		inventoryMovement.setSourceEnum(SourceEnum.SYSTEM);
		repository.saveMovement(inventoryMovement);
	}
}
