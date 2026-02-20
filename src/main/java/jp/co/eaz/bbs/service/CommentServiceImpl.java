package jp.co.eaz.bbs.service;

import java.util.List;

import org.springframework.stereotype.Service;

import jp.co.eaz.bbs.model.BbsComment;
import jp.co.eaz.bbs.repository.CommentRepositoryMock;

/**
 * 掲示板コメントサービス
 */
@Service
public class CommentServiceImpl implements CommentService {
    
//    @Autowired
//    private CommentRepositoryMock commentRepository;

    @Override
    public List<BbsComment> getBbsCommentList() {
        
        // bbsコメントリスト取得
        // モックメソッドから取得
        List<BbsComment> list = CommentRepositoryMock.mockGetBbsCommentList();
        
        return list;
    }
    
}
