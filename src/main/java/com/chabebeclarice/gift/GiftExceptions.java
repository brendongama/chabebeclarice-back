package com.chabebeclarice.gift;

class GiftNotFoundException extends RuntimeException {
    GiftNotFoundException(Long id) { super("Presente nao encontrado: " + id); }
}

class GiftAlreadyReservedException extends RuntimeException {
    GiftAlreadyReservedException() { super("Este presente ja foi escolhido."); }
}