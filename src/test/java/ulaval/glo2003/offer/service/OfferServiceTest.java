package ulaval.glo2003.offer.service;

import static org.mockito.Mockito.*;

import java.time.LocalDateTime;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.offer.domain.Offer;
import ulaval.glo2003.offer.domain.OfferFactory;
import ulaval.glo2003.offer.domain.OfferRepository;
import ulaval.glo2003.offer.domain.SelectedStatus;
import ulaval.glo2003.product.domain.CreateOfferDto;

@ExtendWith(MockitoExtension.class)
class OfferServiceTest {

  private OfferService offerService;
  private String message;
  private Amount amount;
  private UUID productId;
  private String buyerUserName;

  @Mock
  private OfferRepository offerRepositoryMock;

  @Mock
  private OfferFactory offerFactoryMock;

  @BeforeEach
  void setUp() {
    offerService = new OfferService(offerRepositoryMock, offerFactoryMock);

    message = "Test message";
    amount = new Amount(500);
    productId = UUID.randomUUID();
    buyerUserName = "John Doe";
  }

  @Test
  void givenCreateOfferDto_whenCreateOffer_expectOfferIsSaved() {
    LocalDateTime aDate = LocalDateTime.now();
    SelectedStatus aStatus = SelectedStatus.NOTSELECTED;

    CreateOfferDto createOfferDto = new CreateOfferDto(
      message,
      amount,
      productId,
      buyerUserName
    );
    Offer offer = new Offer(message, amount, productId, buyerUserName, aStatus, aDate);
    when(offerFactoryMock.CreateOffer(createOfferDto)).thenReturn(offer);

    offerService.createOffer(createOfferDto);

    verify(offerRepositoryMock, times(1)).save(offer);
  }
}
