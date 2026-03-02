package jp.co.eaz.bbs.model;

import java.time.OffsetDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * BBSコメント（詳細）
 * コメントにユーザ名を結合
 */
@Data
// コンストラクター自動作成は、なし/全部2つ登録
@NoArgsConstructor // 引数なしコンストラクター
@AllArgsConstructor // フルコンストラクター
public class BbsCommentDetail {
    public Long id;
    public String userid;
    public String username;
    public String content;
    public OffsetDateTime createdAt;
    public OffsetDateTime updatedAt;
    public OffsetDateTime deletedAt;
}
