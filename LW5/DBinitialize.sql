SET client_encoding = 'UTF8';

DROP TABLE IF EXISTS bid, task, category, app_user CASCADE;

CREATE TABLE app_user (
    user_id    INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    login      VARCHAR(30)  NOT NULL UNIQUE,
    password   BYTEA        NOT NULL,
    full_name  VARCHAR(100) NOT NULL,
    phone      VARCHAR(20)  NOT NULL,
    role       VARCHAR(20)  NOT NULL DEFAULT 'CUSTOMER'
        CHECK (role IN ('CUSTOMER', 'EXECUTOR', 'CUSTOMER_EXECUTOR', 'ADMIN')),
    created_at TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE category (
    category_id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name        VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE task (
    task_id            INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    customer_id        INT            NOT NULL REFERENCES app_user (user_id),
    category_id        INT            NOT NULL REFERENCES category (category_id),
    title              VARCHAR(255)   NOT NULL,
    description        TEXT           NOT NULL,
    budget             NUMERIC(10, 2) NOT NULL CHECK (budget > 0),
    deadline           DATE           NOT NULL,
    location           VARCHAR(255),
    status             VARCHAR(20)    NOT NULL DEFAULT 'PENDING_MODERATION'
        CHECK (status IN ('DRAFT', 'PENDING_MODERATION', 'PUBLISHED', 'IN_PROGRESS', 'COMPLETED', 'CANCELLED')),
    moderation_comment TEXT,
    created_at         TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE bid (
    bid_id         INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    task_id        INT            NOT NULL REFERENCES task (task_id) ON DELETE CASCADE,
    executor_id    INT            NOT NULL REFERENCES app_user (user_id),
    proposed_price NUMERIC(10, 2) NOT NULL CHECK (proposed_price > 0),
    deadline       DATE           NOT NULL,
    proposal_text  TEXT           NOT NULL,
    status         VARCHAR(20)    NOT NULL DEFAULT 'PENDING'
        CHECK (status IN ('PENDING', 'ACCEPTED', 'REJECTED', 'CANCELLED')),
    created_at     TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    UNIQUE (task_id, executor_id)
);

CREATE INDEX idx_task_status_category ON task (status, category_id);
CREATE INDEX idx_bid_task ON bid (task_id);


INSERT INTO app_user (login, password, full_name, phone, role) VALUES
    ('admin',  '\x4e5f9875997344f957121abc1d91ce4c0729acb19995cabcbb608acd478d4241df935191f49db796f76ae5c14a7aa28a', 'Администратор',  '+375290000000', 'ADMIN'),             -- 1
    ('anna',   '\x4e5f9875997344f957121abc1d91ce4c0729acb19995cabcbb608acd478d4241df935191f49db796f76ae5c14a7aa28a', 'Анна Ковалёва',  '+375291111111', 'CUSTOMER'),          -- 2
    ('oleg',   '\x4e5f9875997344f957121abc1d91ce4c0729acb19995cabcbb608acd478d4241df935191f49db796f76ae5c14a7aa28a', 'Олег Петров',    '+375292222222', 'CUSTOMER_EXECUTOR'), -- 3
    ('sergey', '\x4e5f9875997344f957121abc1d91ce4c0729acb19995cabcbb608acd478d4241df935191f49db796f76ae5c14a7aa28a', 'Сергей Иванов',  '+375293333333', 'EXECUTOR'),          -- 4
    ('andrey', '\x4e5f9875997344f957121abc1d91ce4c0729acb19995cabcbb608acd478d4241df935191f49db796f76ae5c14a7aa28a', 'Андрей Сидоров', '+375294444444', 'EXECUTOR');          -- 5

INSERT INTO category (name) VALUES
    ('Ремонт и отделка'), ('Сборка мебели'), ('Уборка'), ('Сантехника'), ('Репетиторство'), ('Курьерские услуги');

INSERT INTO task (customer_id, category_id, title, description, budget, deadline, location, status, moderation_comment) VALUES
    (2, 1, 'Покрасить стены в комнате', 'Комната 18 м², краска есть, нужно подготовить стены и покрасить в два слоя',
        250.00, CURRENT_DATE + 14, 'Минск, ул. Сурганова 5', 'PUBLISHED', NULL),                              -- 1
    (2, 2, 'Собрать шкаф-купе', 'Шкаф IKEA PAX 2 м, все детали на месте',
        80.00, CURRENT_DATE + 7, 'Минск, пр. Независимости 40', 'PUBLISHED', NULL),                             -- 2
    (3, 4, 'Заменить смеситель на кухне', 'Смеситель куплен, старый нужно демонтировать',
        40.00, CURRENT_DATE + 3, 'Минск, ул. Гикало 9', 'PENDING_MODERATION', NULL),                            -- 3
    (3, 5, 'Репетитор по математике', 'Подготовка к ЦТ, два занятия в неделю',
        30.00, CURRENT_DATE + 30, 'Гомель', 'PUBLISHED', NULL),                                                -- 4
    (2, 3, 'Генеральная уборка квартиры', 'Двухкомнатная квартира после ремонта',
        150.00, CURRENT_DATE + 10, 'Минск, ул. Кальварийская 21', 'IN_PROGRESS', NULL),                         -- 5
    (2, 6, 'Доставить документы', 'Забрать пакет документов и отвезти в офис',
        15.00, CURRENT_DATE + 2, 'Минск', 'DRAFT', 'Укажите адреса отправления и доставки');                    -- 6

INSERT INTO bid (task_id, executor_id, proposed_price, deadline, proposal_text, status) VALUES
    (1, 4, 240.00, CURRENT_DATE + 5, 'Покрашу за 3 дня, опыт 8 лет, свои инструменты', 'PENDING'),
    (1, 3, 220.00, CURRENT_DATE + 7, 'Сделаю аккуратно, могу начать в выходные', 'PENDING'),
    (1, 5, 300.00, CURRENT_DATE + 4, 'Быстро и качественно', 'PENDING'),
    (2, 5, 70.00,  CURRENT_DATE + 2, 'Собираю PAX регулярно, займёт 3 часа', 'PENDING'),
    (5, 4, 140.00, CURRENT_DATE + 3, 'Уберу за один день своими средствами', 'ACCEPTED'),
    (5, 5, 160.00, CURRENT_DATE + 2, 'Работаем вдвоём', 'REJECTED');
