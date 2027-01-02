package org.example.workoutlog.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table("m_body_part")
public class BodyPart {

    @Id
    private Long bodyPartId;

    private String bodyPartName;

    private Integer displayOrder;

    private Boolean enabled;
}