package ulaval.glo2003.product.api;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.MissingParameterException;
import ulaval.glo2003.product.domain.*;

import java.util.UUID;


class ProductAssemblerTest {
  private ProductAssembler productAssembler;
  private ProductRequest productRequest;
  private UUID sellerId;

  @BeforeEach
  void setUp() {
    productRequest = new ProductRequest();

    productAssembler = new ProductAssembler();
    sellerId = UUID.randomUUID();
  }

  @Test
  void givenValidInformation_whenToDto_expectProductDto()
    throws InvalidParameterException, MissingParameterException {
    productRequest.title = "Test Product";
    productRequest.description = "This is a test product";
    productRequest.category = "ELECTRONICS";
    productRequest.suggestedPrice = 10.0;

    ProductDto productDto = productAssembler.toDto(
      productRequest,
      sellerId
    );

    assertNotNull(productDto);
    assertEquals(productDto.getTitle(), productRequest.title);
    assertEquals(productDto.getDescription(), productRequest.description);
    assertEquals(productDto.getCategory().toString(), productRequest.category);
    assertEquals(productDto.getSuggestedPrice().getValue(), productRequest.suggestedPrice);
    assertEquals(productDto.getSellerId(), sellerId);
  }

  @Test
  void givenMissingTitle_whenToDto_expectThrowsMissingParameterException() {
    productRequest.description = "This is a test product";
    productRequest.category = "ELECTRONICS";
    productRequest.suggestedPrice = 10.0;

    assertThrows(
      MissingParameterException.class,
      () -> productAssembler.toDto(productRequest, sellerId)
    );
  }

  @Test
  void givenMissingDescription_whenToDto_expectThrowsMissingParameterException() {
    productRequest.title = "Test Product";
    productRequest.category = "ELECTRONICS";
    productRequest.suggestedPrice = 10.0;

    assertThrows(
      MissingParameterException.class,
      () -> productAssembler.toDto(productRequest, sellerId)
    );
  }
  @Test
  void givenMissingCategory_whenToDto_expectThrowsMissingParameterException() {
    productRequest.title = "Test Product";
    productRequest.description = "This is a test product";
    productRequest.suggestedPrice = 10.0;

    assertThrows(
      MissingParameterException.class,
      () -> productAssembler.toDto(productRequest, sellerId)
    );
  }

  @Test
  void givenMissingSuggestedPrice_whenToDto_expectThrowsMissingParameterException() {
    productRequest.title = "Test Product";
    productRequest.description = "This is a test product";
    productRequest.category = "ELECTRONICS";

    assertThrows(
      MissingParameterException.class,
      () -> productAssembler.toDto(productRequest, sellerId)
    );
  }

  @Test
  void givenNullTitle_whenToDto_expectThrowsMissingParameterException() {
    productRequest.title = null;
    productRequest.description = "This is a test product";
    productRequest.category = "ELECTRONICS";
    productRequest.suggestedPrice = 10.0;

    assertThrows(
      MissingParameterException.class,
      () -> productAssembler.toDto(productRequest, sellerId)
    );
  }

  @Test
  void givenNullDescription_whenToDto_expectThrowsMissingParameterException() {
    productRequest.title = "Test Product";
    productRequest.description = null;
    productRequest.category = "ELECTRONICS";
    productRequest.suggestedPrice = 10.0;

    assertThrows(
      MissingParameterException.class,
      () -> productAssembler.toDto(productRequest, sellerId)
    );
  }

  @Test
  void givenNullCategory_whenToDto_expectThrowsMissingParameterException() {
    productRequest.title = "Test Product";
    productRequest.description = "This is a test product";
    productRequest.category = null;
    productRequest.suggestedPrice = 10.0;

    assertThrows(
      MissingParameterException.class,
      () -> productAssembler.toDto(productRequest, sellerId)
    );
  }

  @Test
  void givenNullSuggestedPrice_whenToDto_expectThrowsMissingParameterException() {
    productRequest.title = "Test Product";
    productRequest.description = "This is a test product";
    productRequest.category = "ELECTRONICS";
    productRequest.suggestedPrice = null;

    assertThrows(
      InvalidParameterException.class,
      () -> productAssembler.toDto(productRequest, sellerId)
    );
  }

  @Test
  void givenSuggestedPriceLessThanOne_whenToDto_expectInvalidParameterException() {
    productRequest.title = "Test Product";
    productRequest.description = "This is a test product";
    productRequest.category = "ELECTRONICS";
    productRequest.suggestedPrice = 0.8;

    assertThrows(
      InvalidParameterException.class,
      () -> productAssembler.toDto(productRequest, sellerId)
    );
  }

}