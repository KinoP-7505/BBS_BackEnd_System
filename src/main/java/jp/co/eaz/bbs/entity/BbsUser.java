package jp.co.eaz.bbs.entity;

import java.time.OffsetDateTime;

import lombok.Data;

@Data
public class BbsUser {
    public String userid;
    public String password;
    public String username;
    public OffsetDateTime created_at;
    public OffsetDateTime updated_at;
    public OffsetDateTime deleted_at;
}
