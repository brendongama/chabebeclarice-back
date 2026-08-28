package com.chabebeclarice.gift;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class GiftDataInitializer implements CommandLineRunner {
    private final GiftRepository repository;
    public GiftDataInitializer(GiftRepository repository) { this.repository = repository; }

    @Override public void run(String... args) {
        if (repository.count() > 0) return;
        List.of(
            gift("Fralda Pampers Premium Care M", "Fraldas macias e respiráveis para acompanhar cada descoberta da Clarice.", "Higiene", "69.90", "photo-1584839404042-8bc8a3f7f0f0", "01"),
            gift("Fralda Pampers G", "Conforto e proteção para os momentos de sono e brincadeira.", "Higiene", "74.90", "photo-1604917018610-6c5c9b30e3c6", "02"),
            gift("Kit Higiene Essencial", "Um conjunto delicado para deixar a rotina de cuidados mais prática.", "Cuidados", "119.90", "photo-1556229010-6c3f2c9ca5f8", "03"),
            gift("Banheira Dobrável", "Banho confortável e seguro com design compacto para o quarto.", "Quarto", "189.90", "photo-1600334129128-685c5582fd35", "04"),
            gift("Body RN Florzinha", "Body de algodão leve com acabamento suave para recém-nascida.", "Roupinhas", "39.90", "photo-1519238263530-99bdd11df2ea", "05"),
            gift("Cueca", "Peça confortável para os primeiros passeios da Clarice.", "Roupinhas", "44.90", "https://down-br.img.susercontent.com/file/br-11134207-820lp-mmgrh55zedq890@resize_w900_nl.webp", "06"),
            gift("Toalha com Capuz", "Toalha felpuda e acolhedora para sair do banho quentinha.", "Banho", "59.90", "photo-1604917621956-10dfa7c0c3c8", "07"),
            gift("Babador Impermeável", "Proteção prática para as refeições, com estampa encantadora.", "Alimentação", "29.90", "photo-1596464716127-f2a82984de30", "08"),
            gift("Manta Tricot Rosa", "Uma manta macia para envolver a pequena nos dias frescos.", "Quarto", "99.90", "photo-1544126592-807ade215a0b", "09"),
            gift("Kit Escova e Pente", "Cerdas delicadas para os primeiros cuidados com o cabelo.", "Cuidados", "34.90", "photo-1583947215259-38e31be8751f", "10"),
            gift("Chupeta Avent", "Chupeta ortodôntica confortável, pensada para recém-nascidos.", "Alimentação", "42.90", "photo-1555252333-9f8e92e65df9", "11"),
            gift("Mamadeira Avent 260ml", "Mamadeira anticólica para uma alimentação tranquila.", "Alimentação", "79.90", "photo-1563203369-26f2e4a5ccf7", "12"),
            gift("Termômetro Digital", "Leitura rápida e precisa para cuidar da saúde da bebê.", "Cuidados", "49.90", "photo-1584362917165-526a968579e8", "13"),
            gift("Lenço Umedecido", "Toque suave e limpeza delicada para todos os momentos.", "Higiene", "26.90", "photo-1584308666744-24d5c474f2ae", "14"),
            gift("Shampoo Johnson's", "Fórmula suave para um banho gostoso e cheio de carinho.", "Banho", "22.90", "photo-1608571423902-eed4a5ad8108", "15"),
            gift("Sabonete Líquido Bebê", "Limpeza delicada com perfume suave e agradável.", "Banho", "24.90", "photo-1607006483225-1c1e0d6c1f3a", "16"),
            gift("Naninha Coelhinha", "Companhia macia para acalmar e embalar os sonhos.", "Quarto", "54.90", "photo-1559454403-b8fb88521f11", "17"),
            gift("Carrinho de Bebê", "Passeios confortáveis com segurança e estilo desde o primeiro dia.", "Passeio", "699.90", "photo-1596461404969-9ae70f2830c1", "18"),
            gift("Cadeira de Alimentação", "Espaço seguro para as primeiras refeições em família.", "Alimentação", "329.90", "photo-1596464716127-f2a82984de30", "19"),
            gift("Bolsa Maternidade", "Organização elegante para levar tudo que a Clarice precisa.", "Passeio", "219.90", "photo-1553062407-98eeb64c6a62", "20")
        ).forEach(repository::save);
    }

    private Gift gift(String name, String description, String category, String price, String image, String number) {
        String imageUrl = image.startsWith("http") ? image : "https://images.unsplash.com/" + image + "?auto=format&fit=crop&w=800&q=85";
        return new Gift(name, description, category, new BigDecimal(price), imageUrl, "https://shopee.com.br/presente-Clarice-" + number);
    }
}