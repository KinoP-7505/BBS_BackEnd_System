package jp.co.eaz.bbs.service;

import java.util.List;

import jp.co.eaz.bbs.model.BbsComment;

public interface CommentService {
    
    /**
     * Commentリスト取得
     */
    public List<BbsComment> getBbsCommentList();

}
