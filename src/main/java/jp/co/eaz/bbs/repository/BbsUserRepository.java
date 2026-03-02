package jp.co.eaz.bbs.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import jp.co.eaz.bbs.entity.BbsUser;

/**
 * ユーザテーブルリポジトリ
 */
public interface BbsUserRepository extends JpaRepository<BbsUser, String> {

}
