package com.ikservices.oficinamecanica.commons.exception;

import com.ikservices.oficinamecanica.commons.constants.IKConstants;
import com.ikservices.oficinamecanica.commons.response.IKMessage;
import com.ikservices.oficinamecanica.commons.response.IKMessageType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class IKException extends RuntimeException{
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private IKMessage ikMessage;

    public IKException(String message) {
        super(message);
        this.ikMessage = new IKMessage(IKConstants.DEFAULT_ERROR_CODE, IKMessageType.ERROR.getCode(), message);
    }

    public IKException(String message, Throwable cause) {
        super(message, cause);
        this.ikMessage = new IKMessage(IKConstants.DEFAULT_ERROR_CODE, IKMessageType.ERROR.getCode(), message);
    }

    public IKException(IKMessage ikMessage) {
        super(ikMessage.getMessage());
        this.ikMessage = ikMessage;
    }

    public IKException(IKMessage ikMessage,  Throwable cause) {
        super(ikMessage.getMessage(), cause);
        this.ikMessage = ikMessage;
    }

    public static IKException build(String code, IKMessageType type, String message) {
        return new IKException(new IKMessage(code, type.getCode(), message));
    }
}
