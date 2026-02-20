package jp.co.eaz.bbs.entity;

import java.time.OffsetDateTime;

import lombok.Data;

@Data
public class Comment {
    public Long id;
    public String userid;
    public String content;
    public OffsetDateTime created_at;
    public OffsetDateTime updated_at;
    public OffsetDateTime deleted_at;
}
