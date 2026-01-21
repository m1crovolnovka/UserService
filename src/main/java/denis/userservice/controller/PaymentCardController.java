package denis.userservice.controller;

import denis.userservice.dto.request.PaymentCardRequestDto;
import denis.userservice.dto.response.PaymentCardResponseDto;
import denis.userservice.service.PaymentCardService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/cards")
@RequiredArgsConstructor
public class PaymentCardController {

    private final PaymentCardService cardService;

    @PostMapping
    public ResponseEntity<PaymentCardResponseDto> create(@Valid @RequestBody PaymentCardRequestDto dto) {
        return new ResponseEntity<>(cardService.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN') or @ss.isCardOwner(#id, authentication.name)")
    public ResponseEntity<PaymentCardResponseDto> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(cardService.getById(id));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Page<PaymentCardResponseDto>> getAll(@RequestParam(required = false) String cardNumber,
                                                               @RequestParam(required = false) String holderName,
                                                               Pageable pageable) {
        return ResponseEntity.ok(cardService.getAll(cardNumber,holderName, pageable));
    }

    @GetMapping("/user-cards/{userId}")
    @PreAuthorize("hasAuthority('ADMIN') or authentication.name == #userId.toString()")
    public ResponseEntity<List<PaymentCardResponseDto>> getCardsByUserId(@PathVariable UUID userId) {
        return ResponseEntity.ok(cardService.getByUserId(userId));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN') or @ss.isCardOwner(#id, authentication.name)")
    public ResponseEntity<PaymentCardResponseDto> update(
            @PathVariable UUID id,
            @Valid @RequestBody PaymentCardRequestDto dto
    ) {
        return ResponseEntity.ok(cardService.update(id, dto));
    }

    @PatchMapping("/{id}/activate")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Void> activate(@PathVariable UUID id) {
        cardService.activate(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/deactivate")
    @PreAuthorize("hasAuthority('ADMIN') or @ss.isCardOwner(#id, authentication.name)")
    public ResponseEntity<Void> deactivate(@PathVariable UUID id) {
        cardService.deactivate(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN') or @ss.isCardOwner(#id, authentication.name)")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        cardService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
