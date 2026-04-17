



CREATE TABLE IF NOT EXISTS AutoClicker (
    id SERIAL PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    cost INT NOT NULL,
    cps INT NOT NULL,
    title VARCHAR(150) NOT NULL
);


INSERT INTO AutoClicker (name, cost, cps, title) VALUES
('Cursor', 10, 1, 'Basic auto clicker'),
('Grandma', 100, 5, 'Bakes cookies for you'),
('Factory', 1000, 20, 'Mass production');


CREATE TABLE IF NOT EXISTS Upgrade (
    id SERIAL PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    cost INT NOT NULL,
    title VARCHAR(150) NOT NULL,
    cpsMulti DOUBLE PRECISION DEFAULT 1.0,
    clickMulti DOUBLE PRECISION DEFAULT 1.0
);


INSERT INTO Upgrade (name, cost, title, cpsMulti, clickMulti) VALUES
('Stronger Clicks', 50, 'Double click power', 1.0, 2.0),
('Efficient Machines', 200, 'Double auto production', 2.0, 1.0),
('Overclocking', 1000, 'Boost everything', 2.0, 2.0);