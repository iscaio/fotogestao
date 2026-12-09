INSERT INTO item (grupo, nome, ordem) VALUES
    ('PRE_CASAMENTO', '10 FOTOS', 1),
    ('PRE_CASAMENTO', '20 FOTOS', 2),
    ('PRE_CASAMENTO', '30 FOTOS', 3),
    ('PRE_CASAMENTO', '40 FOTOS', 4),
    ('PRE_CASAMENTO', '70 FOTOS', 5),
    ('PRE_CASAMENTO', 'ILIMITADAS', 6),

    ('ALBUM', '25X25', 1),
    ('ALBUM', '30X30', 2),
    ('ALBUM', '30X40', 3),
    ('ALBUM', '25X35', 4),
    ('ALBUM', '35X35', 5),
    ('ALBUM', '40X40', 6),
    ('ALBUM', 'POSTER 60X90', 7),

    ('ACABAMENTO', 'CAPA E CAIXA EM COURO', 1),
    ('ACABAMENTO', 'CAPA E CAIXA EM TECIDO', 2),
    ('ACABAMENTO', 'GRAVAÇÃO', 3),
    ('ACABAMENTO', 'CAIXINHA P/ FOTOS', 4),

    ('EXTRAS', '2 MINI ÁLBUM PAIS', 1),
    ('EXTRAS', '1 MINI ÁLBUM', 2),
    ('EXTRAS', 'MAKING OF NOIVO/A', 3),
    ('EXTRAS', '3º CÂMERA', 4),
    ('EXTRAS', '4º CÂMERA', 5),

    ('FOTOS_CASAMENTO', '70 FOTOS', 1),
    ('FOTOS_CASAMENTO', '90 FOTOS', 2),
    ('FOTOS_CASAMENTO', '100 FOTOS', 3),
    ('FOTOS_CASAMENTO', '160 FOTOS', 4),
    ('FOTOS_CASAMENTO', '250 FOTOS', 5),
    ('FOTOS_CASAMENTO', '450 FOTOS', 6),
    ('FOTOS_CASAMENTO', '60 FOTOS IMPRESSAS (10X15)', 7);

INSERT INTO pacote (nome, descricao, tipo_evento, valor, total_fotos_album) VALUES
    ('Casamento Básico',         'Cobertura digital + pré-wedding',        'CASAMENTO',       3200.00, 'Sem álbum impresso'),
    ('Casamento Completo',       'Álbum 30x30 couro + poster + 450 fotos', 'CASAMENTO',       4800.00, '70 fotos (máx. 100)'),
    ('Casamento Civil',          'Cobertura da cerimônia civil',           'CASAMENTO_CIVIL', 1500.00, 'Sem álbum impresso'),
    ('Casamento Civil Completo', 'Civil + álbum 25x25 tecido',             'CASAMENTO_CIVIL', 2400.00, '30 fotos (máx. 50)'),
    ('Ensaio de Casal',          'Ensaio externo com 30 fotos tratadas',   'ENSAIO',           900.00, 'Sem álbum impresso');

INSERT INTO pacote_item (pacote_id, item_id)
SELECT p.id, i.id
FROM (VALUES
    ('Casamento Básico',         'PRE_CASAMENTO',   '20 FOTOS'),
    ('Casamento Básico',         'FOTOS_CASAMENTO', '250 FOTOS'),

    ('Casamento Completo',       'PRE_CASAMENTO',   '30 FOTOS'),
    ('Casamento Completo',       'ALBUM',           '30X30'),
    ('Casamento Completo',       'ALBUM',           'POSTER 60X90'),
    ('Casamento Completo',       'ACABAMENTO',      'CAPA E CAIXA EM COURO'),
    ('Casamento Completo',       'ACABAMENTO',      'GRAVAÇÃO'),
    ('Casamento Completo',       'EXTRAS',          'MAKING OF NOIVO/A'),
    ('Casamento Completo',       'FOTOS_CASAMENTO', '450 FOTOS'),

    ('Casamento Civil',          'FOTOS_CASAMENTO', '100 FOTOS'),

    ('Casamento Civil Completo', 'ALBUM',           '25X25'),
    ('Casamento Civil Completo', 'ACABAMENTO',      'CAPA E CAIXA EM TECIDO'),
    ('Casamento Civil Completo', 'FOTOS_CASAMENTO', '160 FOTOS'),

    ('Ensaio de Casal',          'PRE_CASAMENTO',   '30 FOTOS')
) AS v (pacote, grupo, item)
JOIN pacote p ON p.nome = v.pacote
JOIN item i ON i.grupo = v.grupo AND i.nome = v.item;