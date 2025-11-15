package org.example.model.pet;

import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreatePetRequestModel {

    private Integer id;
    private CategoryModel category;
    private String name;
    private List<String> photoUrls;
    private List<TagModel> tags;
    private String status;

}
