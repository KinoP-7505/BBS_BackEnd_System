package jp.co.eaz.bbs.service;

import java.util.List;

import jp.co.eaz.bbs.model.BbsCommentDetail;

public interface CommentService {
    
    /**
     * Commentリスト取得
     */
    public List<BbsCommentDetail> getBbsCommentList();

}
