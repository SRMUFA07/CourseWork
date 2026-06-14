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
-- Структура таблицы `app_user`
--

CREATE TABLE `app_user` (
  `id_user` bigint(20) NOT NULL,
  `login` varchar(100) NOT NULL,
  `password` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Дамп данных таблицы `app_user`
--

INSERT INTO `app_user` (`id_user`, `login`, `password`) VALUES
(1, 'admin', 'Admin#2026'),
(2, 'client_ivanov', 'Ivanov#2026'),
(3, 'client_petrov', 'Petrov#2026'),
(4, 'client_sidorov', 'Sidorov#2026'),
(5, 'client_alpha', 'Alpha#2026'),
(6, 'client_beta', 'Beta#2026');

-- --------------------------------------------------------

--
-- Структура таблицы `bank_deposit`
--

CREATE TABLE `bank_deposit` (
  `id_deposit` bigint(20) NOT NULL,
  `name` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Дамп данных таблицы `bank_deposit`
--

INSERT INTO `bank_deposit` (`id_deposit`, `name`) VALUES
(1, 'Надежный'),
(2, 'Стабильный доход'),
(3, 'Максимальный процент'),
(4, 'Классический'),
(5, 'Инвестиционный');

-- --------------------------------------------------------

--
-- Структура таблицы `client`
--

CREATE TABLE `client` (
  `id_client` bigint(20) NOT NULL,
  `id_user` bigint(20) NOT NULL,
  `name` varchar(255) NOT NULL,
  `ownership_type` varchar(100) NOT NULL,
  `address` varchar(255) NOT NULL,
  `phone` varchar(30) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Дамп данных таблицы `client`
--

INSERT INTO `client` (`id_client`, `id_user`, `name`, `ownership_type`, `address`, `phone`) VALUES
(1, 2, 'ООО Альфа Инвест', 'ООО', 'г. Москва, ул. Ленина, д. 10', '+79990000001'),
(2, 3, 'АО Север Капитал', 'АО', 'г. Санкт-Петербург, Невский пр., д. 25', '+79990000002'),
(3, 4, 'ИП Иванов И.И.', 'ИП', 'г. Казань, ул. Баумана, д. 7', '+79990000003'),
(4, 5, 'ООО Финанс Групп', 'ООО', 'г. Екатеринбург, ул. Мира, д. 15', '+79990000004'),
(5, 6, 'ЗАО Восток Инвест', 'ЗАО', 'г. Новосибирск, Красный пр., д. 50', '+79990000005');

-- --------------------------------------------------------

--
-- Структура таблицы `portfolio`
--

CREATE TABLE `portfolio` (
  `id_portfolio` bigint(20) NOT NULL,
  `id_client` bigint(20) NOT NULL,
  `formation_date` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Дамп данных таблицы `portfolio`
--

INSERT INTO `portfolio` (`id_portfolio`, `id_client`, `formation_date`) VALUES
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
) ;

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
) ;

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
-- Структура таблицы `quote`
--

CREATE TABLE `quote` (
  `id_quote` bigint(20) NOT NULL,
  `price` decimal(15,4) NOT NULL,
  `quote_date` date NOT NULL,
  `quote_time` time NOT NULL
) ;

--
-- Дамп данных таблицы `quote`
--

INSERT INTO `quote` (`id_quote`, `price`, `quote_date`, `quote_time`) VALUES
(1, 165.5000, '2025-03-10', '10:00:00'),
(2, 280.7500, '2025-03-10', '10:05:00'),
(3, 7200.0000, '2025-03-10', '10:10:00'),
(4, 95.2500, '2025-03-10', '10:15:00'),
(5, 4100.3000, '2025-03-10', '10:20:00');

-- --------------------------------------------------------

--
-- Структура таблицы `role`
--

CREATE TABLE `role` (
  `id_role` bigint(20) NOT NULL,
  `name` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Дамп данных таблицы `role`
--

INSERT INTO `role` (`id_role`, `name`) VALUES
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
-- Структура таблицы `security`
--

CREATE TABLE `security` (
  `id_security` bigint(20) NOT NULL,
  `name` varchar(255) NOT NULL,
  `type` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Дамп данных таблицы `security`
--

INSERT INTO `security` (`id_security`, `name`, `type`) VALUES
(1, 'Газпром', 'Акция'),
(2, 'Сбербанк', 'Акция'),
(3, 'Лукойл', 'Акция'),
(4, 'ОФЗ 26244', 'Облигация'),
(5, 'Яндекс', 'Акция');

--
-- Индексы сохранённых таблиц
--

--
-- Индексы таблицы `app_user`
--
ALTER TABLE `app_user`
  ADD PRIMARY KEY (`id_user`),
  ADD UNIQUE KEY `login` (`login`);

--
-- Индексы таблицы `bank_deposit`
--
ALTER TABLE `bank_deposit`
  ADD PRIMARY KEY (`id_deposit`);

--
-- Индексы таблицы `client`
--
ALTER TABLE `client`
  ADD PRIMARY KEY (`id_client`),
  ADD UNIQUE KEY `id_user` (`id_user`),
  ADD UNIQUE KEY `phone` (`phone`),
  ADD UNIQUE KEY `uq_client_name_address` (`name`,`address`);

--
-- Индексы таблицы `portfolio`
--
ALTER TABLE `portfolio`
  ADD PRIMARY KEY (`id_portfolio`),
  ADD KEY `fk_portfolio_client` (`id_client`);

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
-- Индексы таблицы `quote`
--
ALTER TABLE `quote`
  ADD PRIMARY KEY (`id_quote`);

--
-- Индексы таблицы `role`
--
ALTER TABLE `role`
  ADD PRIMARY KEY (`id_role`),
  ADD UNIQUE KEY `name` (`name`);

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
-- Индексы таблицы `security`
--
ALTER TABLE `security`
  ADD PRIMARY KEY (`id_security`);

--
-- AUTO_INCREMENT для сохранённых таблиц
--

--
-- AUTO_INCREMENT для таблицы `app_user`
--
ALTER TABLE `app_user`
  MODIFY `id_user` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT для таблицы `bank_deposit`
--
ALTER TABLE `bank_deposit`
  MODIFY `id_deposit` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT для таблицы `client`
--
ALTER TABLE `client`
  MODIFY `id_client` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT для таблицы `portfolio`
--
ALTER TABLE `portfolio`
  MODIFY `id_portfolio` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT для таблицы `quote`
--
ALTER TABLE `quote`
  MODIFY `id_quote` bigint(20) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT для таблицы `role`
--
ALTER TABLE `role`
  MODIFY `id_role` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT для таблицы `securities_quotes`
--
ALTER TABLE `securities_quotes`
  MODIFY `id_security_quote` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT для таблицы `security`
--
ALTER TABLE `security`
  MODIFY `id_security` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- Ограничения внешнего ключа сохраненных таблиц
--

--
-- Ограничения внешнего ключа таблицы `client`
--
ALTER TABLE `client`
  ADD CONSTRAINT `fk_client_user` FOREIGN KEY (`id_user`) REFERENCES `app_user` (`id_user`) ON UPDATE CASCADE;

--
-- Ограничения внешнего ключа таблицы `portfolio`
--
ALTER TABLE `portfolio`
  ADD CONSTRAINT `fk_portfolio_client` FOREIGN KEY (`id_client`) REFERENCES `client` (`id_client`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Ограничения внешнего ключа таблицы `portfolios_bank_deposits`
--
ALTER TABLE `portfolios_bank_deposits`
  ADD CONSTRAINT `fk_portfolios_bank_deposits_deposit` FOREIGN KEY (`id_deposit`) REFERENCES `bank_deposit` (`id_deposit`) ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_portfolios_bank_deposits_portfolio` FOREIGN KEY (`id_portfolio`) REFERENCES `portfolio` (`id_portfolio`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Ограничения внешнего ключа таблицы `portfolios_securities_quotes`
--
ALTER TABLE `portfolios_securities_quotes`
  ADD CONSTRAINT `fk_portfolios_securities_quotes_portfolio` FOREIGN KEY (`id_portfolio`) REFERENCES `portfolio` (`id_portfolio`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_portfolios_securities_quotes_security_quote` FOREIGN KEY (`id_security_quote`) REFERENCES `securities_quotes` (`id_security_quote`) ON UPDATE CASCADE;

--
-- Ограничения внешнего ключа таблицы `roles_users`
--
ALTER TABLE `roles_users`
  ADD CONSTRAINT `fk_roles_users_role` FOREIGN KEY (`id_role`) REFERENCES `role` (`id_role`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_roles_users_user` FOREIGN KEY (`id_user`) REFERENCES `app_user` (`id_user`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Ограничения внешнего ключа таблицы `securities_quotes`
--
ALTER TABLE `securities_quotes`
  ADD CONSTRAINT `fk_securities_quotes_quote` FOREIGN KEY (`id_quote`) REFERENCES `quote` (`id_quote`) ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_securities_quotes_security` FOREIGN KEY (`id_security`) REFERENCES `security` (`id_security`) ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
