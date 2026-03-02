package jp.co.eaz.bbs.entity;

import java.time.OffsetDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "bbs_comment")
public class BbsComment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id; // PK

    public String userid;
    public String content;
    public OffsetDateTime createdAt;
    public OffsetDateTime updatedAt;
    public OffsetDateTime deletedAt;
}
