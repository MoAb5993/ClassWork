import org.example.step.UserStep;
import org.testng.annotations.Test;

public class PetTest {
    UserStep userStep = new UserStep();

     @Test
     public void test(){
         userStep.CreateTest();
     }

     @Test
     public void response(){
         userStep.ResponseTest();
     }

     @Test
     public void update(){
         userStep.UpdateTest();
     }

     @Test
     public void findById(){
         userStep.FindById();
     }

     @Test
     public void findByStatus(){
        userStep.FindByStatus();
     }

     @Test
     public void updateByForm(){
         userStep.UpdateWithForm();
     }

     @Test
     public void deletePet(){
         userStep.DeletePet();
     }

//    @Test
//    public void OrderForPet(){
//        OrderForPetModel orderForPetModel = new OrderForPetModel();
//        orderForPetModel.setId(5645);
//        orderForPetModel.setPetId(5645);
//        orderForPetModel.setPetId(2)
//        orderForPetModel.setShipDate(2025-11-14T19:45:14.437Z);
//        orderForPetModel.setStatus("Placed");
//        orderForPetModel.setComplete(true);
//
//        OrderForPetModel Order = given()
//                .when()
//                .contentType(ContentType.JSON)
//                .body(orderForPetModel)
//                .post("https://petstore.swagger.io/v2/store/order")
//                .then()
//                .statusCode(200).extract().response().as(OrderForPetModel.class);
//    }
}
