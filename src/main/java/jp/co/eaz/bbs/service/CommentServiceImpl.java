package jp.co.eaz.bbs.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jp.co.eaz.bbs.entity.BbsComment;
import jp.co.eaz.bbs.entity.BbsUser;
import jp.co.eaz.bbs.model.BbsCommentDetail;
import jp.co.eaz.bbs.repository.BbsCommentRepository;
import jp.co.eaz.bbs.repository.BbsUserRepository;

/**
 * 掲示板コメントサービス
 */
@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private BbsCommentRepository bbsCommentRepository;

    @Autowired
    private BbsUserRepository bbsUserRepository;

    @Override
    public List<BbsCommentDetail> getBbsCommentList() {

        // bbsコメントリスト取得
        // モックメソッドから取得
//        List<BbsComment> list = CommentRepositoryMock.mockGetBbsCommentList();
        var list = new ArrayList<BbsCommentDetail>();

        List<BbsComment> bbsCommentList = bbsCommentRepository.findAll();

        List<BbsUser> bbsUserList = bbsUserRepository.findAll();

        // bbsUserリストから、キー：userId、値：userNameのMAPを作成
        var userMap = bbsUserList.stream().collect(Collectors.toMap(
                BbsUser::getUserid,
                BbsUser::getUsername));

        for (BbsComment co : bbsCommentList) {
            // ユーザ名を取得
            var userName = userMap.get(co.getUserid());
            
            var bbsCommentDetail = new BbsCommentDetail(
                    co.getId(), co.userid, userName, co.getContent(), co.getCreatedAt(), co.getUpdatedAt(),
                    co.getDeletedAt());
            list.add(bbsCommentDetail);
        }

        return list;
    }

}
