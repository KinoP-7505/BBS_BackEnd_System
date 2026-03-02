package jp.co.eaz.bbs.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jp.co.eaz.bbs.dto.BbsCommentResponse;
import jp.co.eaz.bbs.model.BbsCommentDetail;
import jp.co.eaz.bbs.service.CommentService;


@RestController
@RequestMapping("/api") 
@CrossOrigin(origins = "http://localhost:5173") // CORS設定（フロントから呼出し許可）
public class BbsController {
    
    // コメントサービス
    @Autowired
    CommentService commentService;
    
    /**
     * 掲示板コメントリスト取得
     * @return
     */
    @GetMapping("/getCommentList")
    public ResponseEntity<BbsCommentResponse> getCommentList() {
        
            BbsCommentResponse res = new BbsCommentResponse();
            
            List<BbsCommentDetail> list = commentService.getBbsCommentList();
            res.setBbsComentList(list);
            res.setCommentCount((long)list.size());
            
            
            return ResponseEntity.status(HttpStatus.OK).body(res);
        }
    
}
