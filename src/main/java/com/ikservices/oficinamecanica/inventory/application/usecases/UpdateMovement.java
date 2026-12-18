package com.ikservices.oficinamecanica.inventory.application.usecases;

import java.time.LocalDate;

import com.ikservices.oficinamecanica.commons.exception.IKException;
import com.ikservices.oficinamecanica.inventory.application.gateways.MovementRepository;
import com.ikservices.oficinamecanica.inventory.domain.InventoryMovement;
import com.ikservices.oficinamecanica.inventory.domain.enumerates.SourceEnum;

public class UpdateMovement {
	private final MovementRepository repository;
	
	public UpdateMovement(MovementRepository repository) {
		this.repository = repository;
	}
	
	public InventoryMovement execute(InventoryMovement movement) {
		//Só altera source adjustment
		if(!movement.getSourceEnum().equals(SourceEnum.ADJUSTMENT)) {
			throw new IKException("Só podem ser alterados movimentos de ajuste");
		}
		//Só altera depois do finalbalance
		if(movement.getMovementDate().isBefore(repository.getLastFinalBalanceDateByPart(movement.getPartId(), movement.getId().getWorkshopId()))) {
			throw new IKException("Só podem ser alterados movimentos feitos após o último balanço");
		}
				
		return repository.updateMovement(movement);
	}
}
