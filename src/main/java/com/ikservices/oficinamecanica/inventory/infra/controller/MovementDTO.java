package com.ikservices.oficinamecanica.inventory.infra.controller;

import java.time.LocalDate;

import com.ikservices.oficinamecanica.inventory.domain.InventoryMovement;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = {
		"workshopId",
		"inventoryId"
})
public class MovementDTO {
	private Long workshopId;
	private Long inventoryId;
	private LocalDate movementDate;
	private Integer movementType;
	private String documentNumber;
	private Integer supplierId;
	private Integer partId;
	private Integer quantity;
	private Integer source;
	
	public MovementDTO(InventoryMovement movement) {
		this.workshopId = movement.getId().getWorkshopId();
		this.inventoryId = movement.getId().getInventoryId();
		this.movementDate = movement.getMovementDate();
		this.movementType = movement.getMovementType().ordinal();
		this.documentNumber = movement.getDocumentNumber();
		this.supplierId = movement.getSupplierId();
		this.partId = movement.getPartId();
		this.quantity = movement.getQuantity();
		this.source = movement.getSourceEnum().ordinal();
	}
}
