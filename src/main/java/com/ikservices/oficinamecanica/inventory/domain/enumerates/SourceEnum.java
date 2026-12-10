package com.ikservices.oficinamecanica.inventory.domain.enumerates;

public enum SourceEnum {
	WORK_ORDER,
	PURCHASE,
	RETURN,
	ADJUSTMENT,
	SYSTEM;
	
	public static SourceEnum findByIndex(int index) {
		
		for(SourceEnum value : SourceEnum.values()) {
			if(value.ordinal() == index) {
				return value;
			}
		}
		
		return null;
	}
}
