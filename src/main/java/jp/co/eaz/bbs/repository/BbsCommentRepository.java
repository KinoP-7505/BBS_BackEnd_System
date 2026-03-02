package jp.co.eaz.bbs.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import jp.co.eaz.bbs.entity.BbsComment;

/**
 * bbs_commentテーブルリポジトリ
 */
public interface BbsCommentRepository extends JpaRepository<BbsComment, Long> {

}
