-- ============================================================
-- FIFA World Cup 2026 — Ticket Website
-- Database Schema MySQL
-- Jalankan file ini sekali di MySQL sebelum menjalankan app
-- ============================================================

-- 1. Buat database
-- ============================================================
CREATE DATABASE IF NOT EXISTS worldcup_tickets
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE worldcup_tickets;


-- 2. Tabel orders
--    Menyimpan setiap transaksi pembelian tiket
-- ============================================================
CREATE TABLE IF NOT EXISTS orders (
    order_id        VARCHAR(20)         NOT NULL        COMMENT 'Kode unik pesanan, contoh: WC2026-AB12CD34',
    full_name       VARCHAR(100)        NOT NULL        COMMENT 'Nama lengkap pembeli',
    email           VARCHAR(100)        NOT NULL        COMMENT 'Email pembeli',
    phone           VARCHAR(20)         NOT NULL        COMMENT 'Nomor telepon pembeli',
    id_number       VARCHAR(50)         NOT NULL        COMMENT 'Nomor paspor atau KTP pembeli',
    match_id        BIGINT              NOT NULL        COMMENT 'ID pertandingan (referensi data statis di Java)',
    category_id     BIGINT              NOT NULL        COMMENT 'ID kategori tiket',
    match_title     VARCHAR(150)                        COMMENT 'Judul pertandingan, contoh: Brazil vs Argentina',
    category_name   VARCHAR(50)                         COMMENT 'Nama kategori, contoh: Category 1',
    quantity        INT                 NOT NULL DEFAULT 1      COMMENT 'Jumlah tiket yang dibeli',
    total_price     DECIMAL(12, 2)      NOT NULL        COMMENT 'Total harga dalam USD',
    status          VARCHAR(20)         NOT NULL DEFAULT 'CONFIRMED'
                                                        COMMENT 'Status: CONFIRMED, CANCELLED, REFUNDED',
    created_at      DATETIME            NOT NULL DEFAULT CURRENT_TIMESTAMP
                                                        COMMENT 'Waktu transaksi dibuat',
    updated_at      DATETIME            NOT NULL DEFAULT CURRENT_TIMESTAMP
                                                ON UPDATE CURRENT_TIMESTAMP
                                                        COMMENT 'Waktu terakhir diperbarui',

    PRIMARY KEY (order_id),

    -- Index untuk query yang sering dipakai
    INDEX idx_email         (email),
    INDEX idx_match_id      (match_id),
    INDEX idx_category_id   (category_id),
    INDEX idx_status        (status),
    INDEX idx_created_at    (created_at)

) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci
  COMMENT = 'Tabel transaksi pembelian tiket FIFA World Cup 2026';


-- ============================================================
-- Contoh query berguna setelah data masuk
-- ============================================================

-- Lihat semua pesanan terbaru
-- SELECT * FROM orders ORDER BY created_at DESC;

-- Hitung total pendapatan
-- SELECT SUM(total_price) AS total_revenue FROM orders WHERE status = 'CONFIRMED';

-- Pesanan per pertandingan
-- SELECT match_title, COUNT(*) AS jumlah_order, SUM(quantity) AS total_tiket
-- FROM orders
-- GROUP BY match_id, match_title
-- ORDER BY total_tiket DESC;

-- Cari pesanan berdasarkan email
-- SELECT * FROM orders WHERE email = 'user@example.com';
