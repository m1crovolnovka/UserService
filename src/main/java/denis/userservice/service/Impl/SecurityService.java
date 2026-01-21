package denis.userservice.service.Impl;

import denis.userservice.dto.response.PaymentCardResponseDto;
import denis.userservice.service.PaymentCardService;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service("ss")
public class SecurityService {
    private final PaymentCardService cardService;

    public SecurityService(PaymentCardService cardService) {
        this.cardService = cardService;
    }

    public boolean isCardOwner(UUID cardId, String principalId) {
        PaymentCardResponseDto card = cardService.getById(cardId);
        return card.userId().toString().equals(principalId);
    }
}
