package com.umc.product.shoong.exception;

import com.umc.product.global.response.code.BaseCode;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum ShoongErrorCode implements BaseCode {

    INVALID_GENERATION_PERIOD(HttpStatus.BAD_REQUEST, "ORGANIZATION-0001", "기수 시작일은 종료일보다 이전이어야 합니다."),
    GENERATION_NOT_FOUND(HttpStatus.NOT_FOUND, "ORGANIZATION-0002", "기수를 찾을 수 없습니다."),
    SCHOOL_NOT_FOUND(HttpStatus.NOT_FOUND, "ORGANIZATION-0003", "학교를 찾을 수 없습니다."),
    CHAPTER_NOT_FOUND(HttpStatus.NOT_FOUND, "ORGANIZATION-0004", "지부를 찾을 수 없습니다."),
    STUDY_GROUP_NOT_FOUND(HttpStatus.NOT_FOUND, "ORGANIZATION-0005", "스터디그룹을 찾을 수 없습니다."),
    CENTRAL_OFFICE_NOT_FOUND(HttpStatus.NOT_FOUND, "ORGANIZATION-0006", "중앙운영사무국을 찾을 수 없습니다."),
    DIRECTORATE_NOT_FOUND(HttpStatus.NOT_FOUND, "ORGANIZATION-0007", "총괄단을 찾을 수 없습니다."),
    STUDY_SCHEDULE_NOT_FOUND(HttpStatus.NOT_FOUND, "ORGANIZATION-0008", "스터디 일정을 찾을 수 없습니다."),
    ;

    private final HttpStatus httpStatus;
    private final String code;
    private final String message;
}
