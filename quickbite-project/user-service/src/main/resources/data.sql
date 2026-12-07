INSERT INTO users (full_name, email, wallet_balance) VALUES
    ('Nguyen Van An',  'an.nguyen@quickbite.vn',  500000),
    ('Tran Thi Binh',  'binh.tran@quickbite.vn',  120000),
    ('Le Hoang Cuong', 'cuong.le@quickbite.vn',    30000)
ON CONFLICT (email) DO NOTHING;

-- Session 05 / exercise 04: seed the tables created by Hibernate (idempotent)
INSERT INTO user_wallets (user_id, balance, currency, updated_at)
SELECT id, wallet_balance, 'VND', CURRENT_TIMESTAMP FROM users
ON CONFLICT (user_id) DO NOTHING;

INSERT INTO user_addresses (user_id, label, address_line, city, is_default)
SELECT u.id, 'Nha rieng', '12 Tran Duy Hung, Cau Giay', 'Ha Noi', TRUE
FROM users u
WHERE u.email = 'an.nguyen@quickbite.vn'
  AND NOT EXISTS (SELECT 1 FROM user_addresses a WHERE a.user_id = u.id);