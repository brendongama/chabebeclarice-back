package com.chabebeclarice.gift;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/gifts")
public class GiftController {
    private final GiftRepository repository;

    public GiftController(GiftRepository repository) { this.repository = repository; }

    @GetMapping public List<Gift> list() { return repository.findAll(); }

    @GetMapping("/{id}")
    public Gift find(@PathVariable Long id) { return repository.findById(id).orElseThrow(() -> new GiftNotFoundException(id)); }

    @PostMapping("/{id}/reserve")
    @ResponseStatus(HttpStatus.OK)
    @Transactional
    public Gift reserve(@PathVariable Long id, @Valid @RequestBody ReservationRequest request) {
        Gift gift = repository.findByIdForUpdate(id).orElseThrow(() -> new GiftNotFoundException(id));
        if (gift.isEscolhido()) throw new GiftAlreadyReservedException();
        gift.reserve(request.nomeConvidado());
        return repository.save(gift);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Gift create(@Valid @RequestBody Gift gift) { return repository.save(gift); }

    @PutMapping("/{id}")
    public Gift update(@PathVariable Long id, @Valid @RequestBody Gift input) {
        Gift gift = find(id);
        gift.setNome(input.getNome()); gift.setDescricao(input.getDescricao()); gift.setCategoria(input.getCategoria());
        gift.setPreco(input.getPreco()); gift.setImagem(input.getImagem()); gift.setLinkShopee(input.getLinkShopee());
        return repository.save(gift);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { repository.delete(find(id)); }

    public record ReservationRequest(@NotBlank(message = "nomeConvidado e obrigatorio") String nomeConvidado) {}
}