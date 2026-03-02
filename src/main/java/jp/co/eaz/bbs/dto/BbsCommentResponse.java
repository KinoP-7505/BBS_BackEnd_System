package jp.co.eaz.bbs.dto;

import java.util.List;

import jp.co.eaz.bbs.model.BbsCommentDetail;
import lombok.Data;

@Data
public class BbsCommentResponse {
    public List<BbsCommentDetail> bbsComentList;
    public Long commentCount;
}
