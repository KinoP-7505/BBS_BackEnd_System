package jp.co.eaz.bbs.model;

import java.time.OffsetDateTime;

import lombok.Data;

@Data
public class BbsComment {
    public Long id;
    public String userid;
    public String username;
    public String content;
    public OffsetDateTime created_at;
    public OffsetDateTime updated_at;
    public OffsetDateTime deleted_at;
}
