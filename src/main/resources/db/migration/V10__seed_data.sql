-- halls (sali.csv)
INSERT INTO halls (name, size, utilizable_size) VALUES
    ('C309', 24, 24),
    ('C2',   20, 20),
    ('C112', 20, 20);

-- supervisors (supraveghetori.csv)
INSERT INTO supervisors (first_name, last_name) VALUES
    ('Marius',           'Supraveghetorul'),
    ('Ion',              'Eminescu'),
    ('Liviu',            'Bordeanu'),
    ('Carmen',           'Danilescu'),
    ('Marian',           'Potop'),
    ('Cosmin',           'Tutuianu'),
    ('Catalin',          'Boca'),
    ('Adrian Costantin', 'Riza');

-- candidates (candidati.csv)
-- TODO: CNPs are all placeholders (193012) in the source CSV — replace with real unique values before running
INSERT INTO candidates (cnp, first_name, last_name, high_school) VALUES
    (1930120001, 'Sergiu Adrian',    'Volocaru',  'Racovita'),
    (1930120002, 'Bogdan',           'Apetrei',   'LMK'),
    (1930120003, 'Mircea',           'Ababei',     'Rugina'),
    (1930120004, 'Alex',             'Zahari',     'Racovita'),
    (1930120005, 'Ionela',           'Ciobanu',    'LMK'),
    (1930120006, 'Maria',            'Popovici',   'Rugina'),
    (1930120007, 'Mara',             'Cretu',      'Racovita'),
    (1930120008, 'Catalina Andreea', 'Grosu',      'LMK'),
    (1930120009, 'Loredana Elena',   'Volocaru',   'Rugina'),
    (1930120010, 'Elena',            'Apetrei',    'Racovita'),
    (1930120011, 'Laura',            'Ababei',     'LMK'),
    (1930120012, 'Mihai',            'Zahari',     'Rugina'),
    (1930120013, 'Robert',           'Ciobanu',    'Racovita'),
    (1930120014, 'Sergiu Adrian',    'Popovici',   'LMK'),
    (1930120015, 'Bogdan',           'Cretu',      'Rugina'),
    (1930120016, 'Mircea',           'Grosu',      'Racovita'),
    (1930120017, 'Alex',             'Volocaru',   'LMK'),
    (1930120018, 'Ionela',           'Apetrei',    'Rugina'),
    (1930120019, 'Maria',            'Ababei',     'Racovita'),
    (1930120020, 'Mara',             'Zahari',     'LMK'),
    (1930120021, 'Catalina Andreea', 'Ciobanu',    'Rugina'),
    (1930120022, 'Loredana Elena',   'Popovici',   'Racovita'),
    (1930120023, 'Elena',            'Cretu',      'LMK'),
    (1930120024, 'Costin',           'Grosu',      'Rugina'),
    (1930120025, 'Mihai',            'Volocaru',   'Racovita'),
    (1930120026, 'Robert',           'Vrabie',     'LMK'),
    (1930120027, 'George',           'Ababei',     'Rugina'),
    (1930120028, 'Bogdan',           'Zahari',     'Racovita'),
    (1930120029, 'Mircea',           'Ciobanu',    'LMK');
