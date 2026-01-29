insert into dish (id, name, dish_type)
values (1, 'Salaide fraîche', 'STARTER'),
       (2, 'Poulet grillé', 'MAIN'),
       (3, 'Riz aux légumes', 'MAIN'),
       (4, 'Gâteau au chocolat ', 'DESSERT'),
       (5, 'Salade de fruits', 'DESSERT');


insert into ingredient (id, name, category)
values (1, 'Laitue', 'VEGETABLE'),
       (2, 'Tomate', 'VEGETABLE'),
       (3, 'Poulet', 'ANIMAL'),
       (4, 'Chocolat ', 'OTHER'),
       (5, 'Beurre', 'DAIRY');



update dish
set price = 2000.0
where id = 1;

update dish
set price = 6000.0
where id = 2;


-- Update nextval sequences for Dish and Ingredient tables
SELECT setval('dish_id_seq', (SELECT MAX(id) FROM dish));
SELECT setval('ingredient_id_seq', (SELECT MAX(id) FROM ingredient));
