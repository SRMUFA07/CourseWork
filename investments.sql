-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Хост: localhost
-- Время создания: Июн 09 2026 г., 17:21
-- Версия сервера: 10.4.28-MariaDB
-- Версия PHP: 8.2.4

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- База данных: `investments`
--

-- --------------------------------------------------------

--
-- Структура таблицы `users`
--

CREATE TABLE `users` (
  `id_user` bigint(20) NOT NULL,
  `login` varchar(100) NOT NULL,
  `password_hash` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Дамп данных таблицы `users`
--

INSERT INTO `users` (`id_user`, `login`, `password_hash`) VALUES
(1, 'admin', 'pbkdf2_sha256$120000$e2aRYCv89iIXCWu1On3bCA==$/UAkVVakbkybp19rIhLc4+BzhQtN/bhqnzAXIhiuq1s='),
(2, 'client_ivanov', 'pbkdf2_sha256$120000$Vf86bDAo63PSvaF6rRyaug==$A2Jqg5tbM/QJHXGkKJVI35q6oVFpBaIr8YlPZdpvGtc='),
(3, 'client_petrov', 'pbkdf2_sha256$120000$bssSWiI5R8y8yrCQqKjVOQ==$M23x4Qr3Oqv3gMKh/EPo9eNf+w9bVHlW6Z24nazerJM='),
(4, 'client_sidorov', 'pbkdf2_sha256$120000$2N5vRFFyX4EDDsBdS4yt2w==$+YAV4mubvzUDJgmnDvT4IE/tnSmOCsnK5km1RgzoIBI='),
(5, 'client_alpha', 'pbkdf2_sha256$120000$UVSOYP22o+gkrZAcHhoxnA==$2gknBrPa1YOS44muih3HHq/BQ0/3KCaSwnT9zhvNKWE='),
(6, 'client_beta', 'pbkdf2_sha256$120000$MZfh2yecDp2yT8AxJ32lqQ==$f/9U2hDAbXKKgaOy8xd9/f+GFpElmBq9YX2SlEJkB30=');

-- --------------------------------------------------------

--
-- Структура таблицы `bank_deposits`
--

CREATE TABLE `bank_deposits` (
  `id_deposit` bigint(20) NOT NULL,
  `name` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Дамп данных таблицы `bank_deposits`
--

INSERT INTO `bank_deposits` (`id_deposit`, `name`) VALUES
(1, 'Надежный'),
(2, 'Стабильный доход'),
(3, 'Максимальный процент'),
(4, 'Классический'),
(5, 'Инвестиционный');

-- --------------------------------------------------------

--
-- Структура таблицы `clients`
--

CREATE TABLE `clients` (
  `id_client` bigint(20) NOT NULL,
  `id_user` bigint(20) NOT NULL,
  `name` varchar(255) NOT NULL,
  `ownership_type` varchar(100) NOT NULL,
  `address` varchar(255) NOT NULL,
  `phone` varchar(30) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Дамп данных таблицы `clients`
--

INSERT INTO `clients` (`id_client`, `id_user`, `name`, `ownership_type`, `address`, `phone`) VALUES
(1, 2, 'ООО Альфа Инвест', 'ООО', 'г. Москва, ул. Ленина, д. 10', '+79990000001'),
(2, 3, 'АО Север Капитал', 'АО', 'г. Санкт-Петербург, Невский пр., д. 25', '+79990000002'),
(3, 4, 'ИП Иванов И.И.', 'ИП', 'г. Казань, ул. Баумана, д. 7', '+79990000003'),
(4, 5, 'ООО Финанс Групп', 'ООО', 'г. Екатеринбург, ул. Мира, д. 15', '+79990000004'),
(5, 6, 'ЗАО Восток Инвест', 'ЗАО', 'г. Новосибирск, Красный пр., д. 50', '+79990000005');

-- --------------------------------------------------------

--
-- Структура таблицы `portfolios`
--

CREATE TABLE `portfolios` (
  `id_portfolio` bigint(20) NOT NULL,
  `id_client` bigint(20) NOT NULL,
  `formation_date` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Дамп данных таблицы `portfolios`
--

INSERT INTO `portfolios` (`id_portfolio`, `id_client`, `formation_date`) VALUES
(1, 1, '2025-01-10'),
(2, 2, '2025-01-15'),
(3, 3, '2025-02-01'),
(4, 4, '2025-02-20'),
(5, 5, '2025-03-05');

-- --------------------------------------------------------

--
-- Структура таблицы `portfolios_bank_deposits`
--

CREATE TABLE `portfolios_bank_deposits` (
  `id_portfolio` bigint(20) NOT NULL,
  `id_deposit` bigint(20) NOT NULL,
  `term_months` int(11) NOT NULL,
  `interest_rate` decimal(5,2) NOT NULL,
  `amount` decimal(15,2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Дамп данных таблицы `portfolios_bank_deposits`
--

INSERT INTO `portfolios_bank_deposits` (`id_portfolio`, `id_deposit`, `term_months`, `interest_rate`, `amount`) VALUES
(1, 1, 12, 8.50, 100000.00),
(2, 2, 24, 9.20, 250000.00),
(3, 3, 6, 7.80, 150000.00),
(4, 4, 18, 8.90, 300000.00),
(5, 5, 36, 10.00, 500000.00);

-- --------------------------------------------------------

--
-- Структура таблицы `portfolios_securities_quotes`
--

CREATE TABLE `portfolios_securities_quotes` (
  `id_portfolio` bigint(20) NOT NULL,
  `id_security_quote` bigint(20) NOT NULL,
  `quantity` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Дамп данных таблицы `portfolios_securities_quotes`
--

INSERT INTO `portfolios_securities_quotes` (`id_portfolio`, `id_security_quote`, `quantity`) VALUES
(1, 1, 100),
(2, 2, 80),
(3, 3, 10),
(4, 4, 200),
(5, 5, 15);

-- --------------------------------------------------------

--
-- Структура таблицы `quotes`
--

CREATE TABLE `quotes` (
  `id_quote` bigint(20) NOT NULL,
  `price` decimal(15,4) NOT NULL,
  `quote_date` date NOT NULL,
  `quote_time` time NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Дамп данных таблицы `quotes`
--

INSERT INTO `quotes` (`id_quote`, `price`, `quote_date`, `quote_time`) VALUES
(1, 165.5000, '2025-03-10', '10:00:00'),
(2, 280.7500, '2025-03-10', '10:05:00'),
(3, 7200.0000, '2025-03-10', '10:10:00'),
(4, 95.2500, '2025-03-10', '10:15:00'),
(5, 4100.3000, '2025-03-10', '10:20:00');

-- --------------------------------------------------------

--
-- Структура таблицы `roles`
--

CREATE TABLE `roles` (
  `id_role` bigint(20) NOT NULL,
  `name` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Дамп данных таблицы `roles`
--

INSERT INTO `roles` (`id_role`, `name`) VALUES
(1, 'ADMIN'),
(2, 'CLIENT');

-- --------------------------------------------------------

--
-- Структура таблицы `roles_users`
--

CREATE TABLE `roles_users` (
  `id_role` bigint(20) NOT NULL,
  `id_user` bigint(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Дамп данных таблицы `roles_users`
--

INSERT INTO `roles_users` (`id_role`, `id_user`) VALUES
(1, 1),
(2, 2),
(2, 3),
(2, 4),
(2, 5),
(2, 6);

-- --------------------------------------------------------

--
-- Структура таблицы `securities_quotes`
--

CREATE TABLE `securities_quotes` (
  `id_security_quote` bigint(20) NOT NULL,
  `id_quote` bigint(20) NOT NULL,
  `id_security` bigint(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Дамп данных таблицы `securities_quotes`
--

INSERT INTO `securities_quotes` (`id_security_quote`, `id_quote`, `id_security`) VALUES
(1, 1, 1),
(2, 2, 2),
(3, 3, 3),
(4, 4, 4),
(5, 5, 5);

-- --------------------------------------------------------

--
-- Структура таблицы `securities`
--

CREATE TABLE `securities` (
  `id_security` bigint(20) NOT NULL,
  `name` varchar(255) NOT NULL,
  `type` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Дамп данных таблицы `securities`
--

INSERT INTO `securities` (`id_security`, `name`, `type`) VALUES
(1, 'Газпром', 'Акция'),
(2, 'Сбербанк', 'Акция'),
(3, 'Лукойл', 'Акция'),
(4, 'ОФЗ 26244', 'Облигация'),
(5, 'Яндекс', 'Акция');

--
-- Индексы сохранённых таблиц
--

--
-- Индексы таблицы `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id_user`),
  ADD UNIQUE KEY `uq_users_login` (`login`);

--
-- Индексы таблицы `bank_deposits`
--
ALTER TABLE `bank_deposits`
  ADD PRIMARY KEY (`id_deposit`),
  ADD UNIQUE KEY `uq_bank_deposits_name` (`name`);

--
-- Индексы таблицы `clients`
--
ALTER TABLE `clients`
  ADD PRIMARY KEY (`id_client`),
  ADD UNIQUE KEY `uq_clients_user` (`id_user`),
  ADD UNIQUE KEY `uq_clients_phone` (`phone`),
  ADD UNIQUE KEY `uq_clients_name_address` (`name`,`address`);

--
-- Индексы таблицы `portfolios`
--
ALTER TABLE `portfolios`
  ADD PRIMARY KEY (`id_portfolio`),
  ADD KEY `idx_portfolios_client` (`id_client`);

--
-- Индексы таблицы `portfolios_bank_deposits`
--
ALTER TABLE `portfolios_bank_deposits`
  ADD PRIMARY KEY (`id_portfolio`,`id_deposit`),
  ADD KEY `fk_portfolios_bank_deposits_deposit` (`id_deposit`);

--
-- Индексы таблицы `portfolios_securities_quotes`
--
ALTER TABLE `portfolios_securities_quotes`
  ADD PRIMARY KEY (`id_portfolio`,`id_security_quote`),
  ADD KEY `fk_portfolios_securities_quotes_security_quote` (`id_security_quote`);

--
-- Индексы таблицы `quotes`
--
ALTER TABLE `quotes`
  ADD PRIMARY KEY (`id_quote`);

--
-- Индексы таблицы `roles`
--
ALTER TABLE `roles`
  ADD PRIMARY KEY (`id_role`),
  ADD UNIQUE KEY `uq_roles_name` (`name`);

--
-- Индексы таблицы `roles_users`
--
ALTER TABLE `roles_users`
  ADD PRIMARY KEY (`id_role`,`id_user`),
  ADD KEY `fk_roles_users_user` (`id_user`);

--
-- Индексы таблицы `securities_quotes`
--
ALTER TABLE `securities_quotes`
  ADD PRIMARY KEY (`id_security_quote`),
  ADD UNIQUE KEY `uq_securities_quotes_quote_security` (`id_quote`,`id_security`),
  ADD KEY `fk_securities_quotes_security` (`id_security`);

--
-- Индексы таблицы `securities`
--
ALTER TABLE `securities`
  ADD PRIMARY KEY (`id_security`),
  ADD UNIQUE KEY `uq_securities_name_type` (`name`,`type`);

--
-- AUTO_INCREMENT для сохранённых таблиц
--

--
-- AUTO_INCREMENT для таблицы `users`
--
ALTER TABLE `users`
  MODIFY `id_user` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT для таблицы `bank_deposits`
--
ALTER TABLE `bank_deposits`
  MODIFY `id_deposit` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT для таблицы `clients`
--
ALTER TABLE `clients`
  MODIFY `id_client` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT для таблицы `portfolios`
--
ALTER TABLE `portfolios`
  MODIFY `id_portfolio` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT для таблицы `quotes`
--
ALTER TABLE `quotes`
  MODIFY `id_quote` bigint(20) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT для таблицы `roles`
--
ALTER TABLE `roles`
  MODIFY `id_role` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT для таблицы `securities_quotes`
--
ALTER TABLE `securities_quotes`
  MODIFY `id_security_quote` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT для таблицы `securities`
--
ALTER TABLE `securities`
  MODIFY `id_security` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- Ограничения целостности сохраненных таблиц
--

--
-- Ограничения целостности таблицы `users`
--
ALTER TABLE `users`
  ADD CONSTRAINT `chk_users_login_not_blank` CHECK (char_length(trim(`login`)) > 0),
  ADD CONSTRAINT `chk_users_password_hash_format` CHECK (`password_hash` REGEXP '^pbkdf2_sha256\\$[0-9]+\\$[^\\$]+\\$[^\\$]+$');

--
-- Ограничения целостности таблицы `bank_deposits`
--
ALTER TABLE `bank_deposits`
  ADD CONSTRAINT `chk_bank_deposits_name_not_blank` CHECK (char_length(trim(`name`)) > 0);

--
-- Ограничения целостности таблицы `clients`
--
ALTER TABLE `clients`
  ADD CONSTRAINT `chk_clients_name_not_blank` CHECK (char_length(trim(`name`)) > 0),
  ADD CONSTRAINT `chk_clients_ownership_type_not_blank` CHECK (char_length(trim(`ownership_type`)) > 0),
  ADD CONSTRAINT `chk_clients_address_not_blank` CHECK (char_length(trim(`address`)) > 0),
  ADD CONSTRAINT `chk_clients_phone_format` CHECK (`phone` REGEXP '^\\+?[0-9]{10,15}$');

--
-- Ограничения целостности таблицы `portfolios_bank_deposits`
--
ALTER TABLE `portfolios_bank_deposits`
  ADD CONSTRAINT `chk_portfolios_bank_deposits_term_months` CHECK (`term_months` > 0),
  ADD CONSTRAINT `chk_portfolios_bank_deposits_interest_rate` CHECK (`interest_rate` >= 0 AND `interest_rate` <= 100),
  ADD CONSTRAINT `chk_portfolios_bank_deposits_amount` CHECK (`amount` > 0);

--
-- Ограничения целостности таблицы `portfolios_securities_quotes`
--
ALTER TABLE `portfolios_securities_quotes`
  ADD CONSTRAINT `chk_portfolios_securities_quotes_quantity` CHECK (`quantity` > 0);

--
-- Ограничения целостности таблицы `quotes`
--
ALTER TABLE `quotes`
  ADD CONSTRAINT `chk_quotes_price` CHECK (`price` > 0);

--
-- Ограничения целостности таблицы `roles`
--
ALTER TABLE `roles`
  ADD CONSTRAINT `chk_roles_name_not_blank` CHECK (char_length(trim(`name`)) > 0);

--
-- Ограничения целостности таблицы `securities`
--
ALTER TABLE `securities`
  ADD CONSTRAINT `chk_securities_name_not_blank` CHECK (char_length(trim(`name`)) > 0),
  ADD CONSTRAINT `chk_securities_type_not_blank` CHECK (char_length(trim(`type`)) > 0);

--
-- Ограничения внешнего ключа сохраненных таблиц
--

--
-- Ограничения внешнего ключа таблицы `clients`
--
ALTER TABLE `clients`
  ADD CONSTRAINT `fk_clients_user` FOREIGN KEY (`id_user`) REFERENCES `users` (`id_user`) ON UPDATE CASCADE;

--
-- Ограничения внешнего ключа таблицы `portfolios`
--
ALTER TABLE `portfolios`
  ADD CONSTRAINT `fk_portfolios_client` FOREIGN KEY (`id_client`) REFERENCES `clients` (`id_client`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Ограничения внешнего ключа таблицы `portfolios_bank_deposits`
--
ALTER TABLE `portfolios_bank_deposits`
  ADD CONSTRAINT `fk_portfolios_bank_deposits_deposit` FOREIGN KEY (`id_deposit`) REFERENCES `bank_deposits` (`id_deposit`) ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_portfolios_bank_deposits_portfolio` FOREIGN KEY (`id_portfolio`) REFERENCES `portfolios` (`id_portfolio`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Ограничения внешнего ключа таблицы `portfolios_securities_quotes`
--
ALTER TABLE `portfolios_securities_quotes`
  ADD CONSTRAINT `fk_portfolios_securities_quotes_portfolio` FOREIGN KEY (`id_portfolio`) REFERENCES `portfolios` (`id_portfolio`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_portfolios_securities_quotes_security_quote` FOREIGN KEY (`id_security_quote`) REFERENCES `securities_quotes` (`id_security_quote`) ON UPDATE CASCADE;

--
-- Ограничения внешнего ключа таблицы `roles_users`
--
ALTER TABLE `roles_users`
  ADD CONSTRAINT `fk_roles_users_role` FOREIGN KEY (`id_role`) REFERENCES `roles` (`id_role`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_roles_users_user` FOREIGN KEY (`id_user`) REFERENCES `users` (`id_user`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Ограничения внешнего ключа таблицы `securities_quotes`
--
ALTER TABLE `securities_quotes`
  ADD CONSTRAINT `fk_securities_quotes_quote` FOREIGN KEY (`id_quote`) REFERENCES `quotes` (`id_quote`) ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_securities_quotes_security` FOREIGN KEY (`id_security`) REFERENCES `securities` (`id_security`) ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
