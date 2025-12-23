package com.academic_service.domain.entity;

import com.academic_service.domain.entity.enums.ResourceType;
import io.hypersistence.utils.hibernate.type.json.JsonType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Type;

import java.util.Map;


@Entity
@Table(name = "resource_ref", schema = "academic")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResourceRef {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Column(name = "display_name", nullable = false, length = 255)
    private String displayName;

    @Column(name = "url", nullable = false, length = 255)
    private String url;

    @Type(JsonType.class)
    @Column(name = "metadata",columnDefinition = "jsonb")
    private Map<String, Object> metadata;

    @Enumerated(EnumType.STRING)
    @Column(name = "resource_type", nullable = false)
    private ResourceType resourceType;
}
