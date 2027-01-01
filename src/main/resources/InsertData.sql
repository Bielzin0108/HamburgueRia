-- Cardápio inicial. Só é inserido quando a tabela está vazia.
INSERT INTO PRODUCT (NAME, PRICE, TYPE, URL, DESCRIPTION)
SELECT * FROM (VALUES
    ('Bacon Burger', 32.90, 'BURGERS', 'img/bacon_burger.jpg', 'Hambúrguer bovino, bacon crocante, queijo e molho da casa.'),
    ('Carne e Queijo', 27.90, 'BURGERS', 'img/CarneEQueijo.jpg', 'O clássico: hambúrguer bovino e queijo derretido no pão macio.'),
    ('Cheddar', 29.90, 'BURGERS', 'img/Cheddar.jpg', 'Hambúrguer bovino coberto com cheddar cremoso.'),
    ('Cheeseburger', 26.90, 'BURGERS', 'img/cheeseburger.jpg', 'Hambúrguer bovino, queijo, alface e tomate.'),
    ('Costela', 36.90, 'BURGERS', 'img/Costela.jpg', 'Hambúrguer de costela com queijo e cebola caramelizada.'),
    ('Veggie Burger', 28.90, 'BURGERS', 'img/veggie_burger.jpg', 'Hambúrguer vegetal com salada fresca.'),
    ('Água', 5.00, 'BEBIDAS', 'img/Agua.jpg', 'Água mineral 500 ml.'),
    ('Refrigerante', 7.50, 'BEBIDAS', 'img/Refrigerantes.jpg', 'Lata 350 ml.'),
    ('Suco', 10.90, 'BEBIDAS', 'img/Sucos.jpg', 'Suco natural 400 ml.'),
    ('Chopp', 12.90, 'BEBIDAS', 'img/Chopp.jpg', 'Chopp gelado 300 ml. Venda proibida para menores de 18 anos.'),
    ('Heineken', 14.90, 'BEBIDAS', 'img/Heineken.jpg', 'Long neck 330 ml. Venda proibida para menores de 18 anos.'),
    ('Brownie', 15.90, 'SOBREMESAS', 'img/Brownie.jpg', 'Brownie de chocolate com casquinha crocante.'),
    ('Milkshake', 18.90, 'SOBREMESAS', 'img/Milkshakes.jpg', 'Milkshake cremoso 400 ml.'),
    ('Batatas Fritas', 16.90, 'PORCOES', 'img/batatas_fritas.jpg', 'Porção de batatas fritas crocantes.'),
    ('Fritas com Queijo', 22.90, 'PORCOES', 'img/FritasComQueijo.jpg', 'Batatas fritas cobertas com queijo derretido.'),
    ('Onion Rings', 19.90, 'PORCOES', 'img/onion_rings.jpg', 'Anéis de cebola empanados.'),
    ('Palito de Muçarela', 24.90, 'PORCOES', 'img/PalitoMucarela.jpg', 'Palitos de muçarela empanados.')
) AS CARDAPIO(NAME, PRICE, TYPE, URL, DESCRIPTION)
WHERE NOT EXISTS (SELECT 1 FROM PRODUCT);
