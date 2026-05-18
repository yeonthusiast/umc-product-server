package com.umc.product.shoong.application.port.in.query;

import com.umc.product.shoong.application.port.in.query.dto.StudyGroupDetailInfo;
import com.umc.product.shoong.application.port.in.query.dto.StudyGroupSummaryInfo;
import java.util.List;

public interface GetStudyGroupUseCase {

    // 내가 속한 스터디 그룹 조회 (기수당 1개)
    StudyGroupSummaryInfo getMyStudyGroup(Long memberId);

    // (운영진 입장) 내가 관리할 수 있는 스터디 그룹 목록 조회
    List<StudyGroupSummaryInfo> getManageableStudyGroups(Long memberId);

    // 특정 스터디 그룹의 정보 조회
    StudyGroupDetailInfo getDetail(Long studyGroupId);
}
