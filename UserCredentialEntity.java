package com.softsafe.sast.platform.domain.user.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.softsafe.sast.platform.domain.model.enums.CredentialTypeEnum;
import com.softsafe.sast.platform.domain.model.enums.CredentialUsageEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Map;

/**
 * 用户凭证表实体类
 * 对应表名：user_credential
 * 用于存储用户的认证凭证（如 OAuth Token、Installation ID、PAT）
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName(value = "user_credential", autoResultMap = true)
public class UserCredentialEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键 ID
     * 对应 SQL: id bigserial primary key
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 用户信息表 ID
     * 关联 user_info.id
     * 对应 SQL: user_info_id bigint not null
     */
    private Long userInfoId;

    /**
     * 凭证类型 (OAUTH_TOKEN, INSTALLATION_ID, PAT)
     * 对应 SQL: type varchar(50) not null
     */
    @TableField("type")
    private CredentialTypeEnum type;


    private CredentialUsageEnum userType;

    /**
     * 认证凭证值 (存 AccessToken 或 InstallId)
     * 对应 SQL: credential varchar(1024) not null
     */
    private String credential;



    private Long repoSourceConfigId;

    /**
     * 辅助信息 (RefreshToken, ExpiresAt 等 json)
     * 对应 SQL: meta_info jsonb
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private Map<String, Object> metaInfo;


}
