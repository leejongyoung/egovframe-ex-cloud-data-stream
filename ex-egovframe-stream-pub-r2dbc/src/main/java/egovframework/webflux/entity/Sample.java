package egovframework.webflux.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table
public class Sample {

    @Id
    private Integer id;
    private String sampleId;
    private String name;
    private String description;
    private String useYn;
    private String regUser;

}
