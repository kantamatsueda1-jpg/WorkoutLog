package org.example.workoutlog.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table("m_exercise")
public class Exercise {

    @Id
    private Long exerciseId;

    private Long bodyPartId;

    private String exerciseName;

    private Integer displayOrder;

    private Boolean enabled;
}