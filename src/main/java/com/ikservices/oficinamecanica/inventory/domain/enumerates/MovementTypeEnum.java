package com.ikservices.oficinamecanica.inventory.domain.enumerates;

import com.ikservices.oficinamecanica.commons.exception.IKException;

public enum MovementTypeEnum {
	NONE,
	INPUT,
	OUTPUT,
	FINAL_BALANCE;
	
	public static MovementTypeEnum findByIndex(int index) {
		for(MovementTypeEnum value : MovementTypeEnum.values()) {
			if(value.ordinal() == index) {
				return value;
			}
		}
		
		throw new IKException("Movement type not found: " + index);		
	}
}
