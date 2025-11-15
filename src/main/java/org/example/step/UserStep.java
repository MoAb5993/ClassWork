package org.example.step;
import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import org.example.model.pet.*;
import org.testng.Assert;
import io.qameta.allure.testng.AllureTestNg;
import org.testng.annotations.Listeners;

import java.util.List;

import static io.restassured.RestAssured.given;


public class UserStep {

    @Step("Создание Животинки")
    public void CreateTest(){
        CreatePetRequestModel requestModel = new CreatePetRequestModel();
        requestModel.setId(5645);
        requestModel.setName("Dementiy");
        requestModel.setStatus("available");
        requestModel.setPhotoUrls(List.of("dsadasdasd"));

        CategoryModel categoryModel = new CategoryModel();
        categoryModel.setId(1);
        categoryModel.setName("Bobik");

        requestModel.setCategory(categoryModel);

        TagModel tagModel = new TagModel();
        tagModel.setId(1);
        tagModel.setName("corgi");

        requestModel.setTags(List.of(tagModel));


        CreatePetRequestModel responseModel = given()
                .when()
                .contentType(ContentType.JSON)
                .body(requestModel)
                .post("https://petstore.swagger.io/v2/pet")
                .then()
                .statusCode(200).extract().response().as(CreatePetRequestModel.class);

        Assert.assertEquals(responseModel.getId(), requestModel.getId());
    }

    @Step("Апдейт, вроде")
    public void ResponseTest(){
        CreatePetResponceModel findModel = new CreatePetResponceModel();
        findModel.setId(2);
        findModel.setName("Henrich");
        findModel.setStatus("available");
        findModel.setPhotoUrls(List.of("aboba"));

        CategoryModel ctgModel = new CategoryModel();
        ctgModel.setId(1);
        ctgModel.setName("herok");

        findModel.setCategory(ctgModel);

        TagModel tgModel = new TagModel();
        tgModel.setId(1);
        tgModel.setName("CheshireCat");

        findModel.setTags(List.of(tgModel));

        CreatePetResponceModel reqstModel = given()
                .when()
                .contentType(ContentType.JSON)
                .body(findModel)
                .log().all()
                .get("https://petstore.swagger.io/v2/pet/2")
                .then()
                .statusCode(200).extract().response().as(CreatePetResponceModel.class);
    }

    @Step("Уже точно апдейт")
    public void UpdateTest(){
        PetUpdateModel updateModel = new PetUpdateModel();
        updateModel.setId(2);
        updateModel.setName("Negr");
        updateModel.setStatus("available");
        updateModel.setPhotoUrls(List.of("egfh"));

        CategoryModel ctgUpModel = new CategoryModel();
        ctgUpModel.setId(1);
        ctgUpModel.setName("bober");

        updateModel.setCategory(ctgUpModel);


        TagModel tgUpdateModel = new TagModel();
        tgUpdateModel.setId(1);
        tgUpdateModel.setName("chertolet");

        updateModel.setTags(List.of(tgUpdateModel));

        PetUpdateModel newPetModel = given()
                .when()
                .contentType(ContentType.JSON)
                .body(updateModel)
                .log().all()
                .put("https://petstore.swagger.io/v2/pet")
                .then()
                .statusCode(200).extract().response().as(PetUpdateModel.class);
    }

    @Step("Поиск по ID")
    public void FindById(){
        UpdatePetWithIdModel upWithId = new UpdatePetWithIdModel();
        upWithId.setId(5645);
        upWithId.setName("Dementiy");
        upWithId.setStatus("available");
        upWithId.setPhotoUrls(List.of("dsadasdasd"));

        CategoryModel categoryModel = new CategoryModel();
        categoryModel.setId(1);
        categoryModel.setName("Bobik");

        upWithId.setCategory(categoryModel);

        TagModel tagModel = new TagModel();
        tagModel.setId(1);
        tagModel.setName("corgi");

        upWithId.setTags(List.of(tagModel));

        UpdatePetWithIdModel updatePetWithIdModel = given()
                .when()
                .contentType(ContentType.JSON)
                .body(upWithId)
                .log().all()
                .get("https://petstore.swagger.io/v2/pet/5645")
                .then()
                .statusCode(200).extract().response().as(UpdatePetWithIdModel.class);
    }

    @Step("Поиск животных по статусу")
    public void FindByStatus(){
        String findById = given()
                .queryParam("status", "sold")
                .when()
                .get("https://petstore.swagger.io/v2/pet/findByStatus?status=sold")
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .body()
                .asString();
    }

    @Step("Апдейт по форме")
    public void UpdateWithForm(){
        String UpdateForm = given()
                .queryParam("petId", 5645)
                .queryParam("name", "afonya")
                .queryParam("status", "sold")
                .when()
                .post("https://petstore.swagger.io/v2/pet/5645")
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .body()
                .asString();
    }

    @Step("Удаление питомца")
    public void DeletePet(){
        String findById = given()
                .queryParam("petId", 5645)
                .when()
                .delete("https://petstore.swagger.io/v2/pet/5645")
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .body()
                .asString();
    }

}
