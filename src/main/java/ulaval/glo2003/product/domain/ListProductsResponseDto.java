package ulaval.glo2003.product.domain;

import java.util.ArrayList;
import java.util.List;

public class ListProductsResponseDto {

  public List<GetProductResponseDto> products;

  public ListProductsResponseDto() {
    products = new ArrayList<>();
  }
}
