package jp.co.eaz.bbs.dto;

import java.util.List;

import jp.co.eaz.bbs.model.BbsComment;
import lombok.Data;

@Data
public class BbsCommentResponse {
    public List<BbsComment> bbsComentList;
    public Long commentCount;
}
