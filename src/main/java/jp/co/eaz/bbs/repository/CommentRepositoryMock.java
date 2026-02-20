package jp.co.eaz.bbs.repository;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.eaz.bbs.model.BbsComment;

/**
 * テストコメントデータを受け取るモッククラス
 */
public class CommentRepositoryMock {
    
    // モックメソッド（static）
    public static List<BbsComment> mockGetBbsCommentList() {
        
        List<BbsComment> list = new ArrayList<BbsComment>();
        
        //設定データ（固定値）
        String [][] matrix = {
                {"user001" , "コメント1-1"},
                {"user001" , "コメント1-2"},
                {"user001" , "コメント1-3"},
                {"user002" , "コメント2-1"},
                {"user002" , "コメント2-2"},
        };
        Map<String, String> map = new HashMap<String, String>();
        map.put("user001", "ユーザ１");
        map.put("user002", "ユーザ２");
        
        Long id = (long) 0; //(int)0をLong型にキャストして設定
        for (String[] row: matrix) {
            BbsComment data = new BbsComment();
            // idを設定（設定前にインクリメント）
            data.setId(++id);
            // ユーザを設定
            data.setUserid(row[0]);
            // ユーザ名を設定
            String name = map.get(row[0]);
            data.setUsername(name);
            // コメントを設定
            data.setContent(row[1]);
            // 作成日を設定
            data.setCreated_at(OffsetDateTime.now());
            // listに設定
            list.add(data);
        }
        
        return list;
    }

}
