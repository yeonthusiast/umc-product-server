package com.umc.product.shoong.exception;

import com.umc.product.global.exception.BusinessException;
import com.umc.product.global.exception.constant.Domain;

public class ShoongDomainException extends BusinessException {

    public ShoongDomainException(ShoongErrorCode errorCode) {
        super(Domain.ORGANIZATION, errorCode);
    }

    public ShoongDomainException(ShoongErrorCode errorCode, String message) {
        super(Domain.ORGANIZATION, errorCode, message);
    }
}
