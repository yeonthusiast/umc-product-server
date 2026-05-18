package com.umc.product.shoong.application.port.in.query;

import com.umc.product.shoong.application.port.in.query.dto.SchoolDetailInfo;
import com.umc.product.shoong.application.port.in.query.dto.SchoolSummaryInfo;
import java.util.List;

public interface GetSchoolUseCase {

    // 특정 지부에 소속된 학교 목록 조회
    List<SchoolSummaryInfo> getAllByChapterId(Long chapterId);

    // 특정 학교에 대한 정보 조회 (어떤 기수에 속했었는지 포함)
    SchoolDetailInfo getDetail(Long schoolId);
}
