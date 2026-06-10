CREATE DATABASE IF NOT EXISTS quan_ly_thu_vien_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE quan_ly_thu_vien_db;
SET NAMES utf8mb4;

DROP TABLE IF EXISTS borrow_cards;
DROP TABLE IF EXISTS books;
DROP TABLE IF EXISTS students;

CREATE TABLE books (
    id INT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(20) NOT NULL UNIQUE,
    name VARCHAR(150) NOT NULL,
    author VARCHAR(100) NOT NULL,
    description TEXT,
    quantity INT NOT NULL DEFAULT 0,
    CONSTRAINT chk_books_quantity CHECK (quantity >= 0)
);

CREATE TABLE students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(20) NOT NULL UNIQUE,
    full_name VARCHAR(100) NOT NULL,
    class_name VARCHAR(30) NOT NULL
);

CREATE TABLE borrow_cards (
    id INT AUTO_INCREMENT PRIMARY KEY,
    borrow_code VARCHAR(20) NOT NULL UNIQUE,
    book_id INT NOT NULL,
    student_id INT NOT NULL,
    borrowing BOOLEAN NOT NULL DEFAULT TRUE,
    borrow_date DATE NOT NULL,
    return_date DATE NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_borrow_book FOREIGN KEY (book_id) REFERENCES books(id),
    CONSTRAINT fk_borrow_student FOREIGN KEY (student_id) REFERENCES students(id),
    CONSTRAINT chk_borrow_code CHECK (borrow_code REGEXP '^MS-[0-9]+$'),
    CONSTRAINT chk_return_date CHECK (return_date >= borrow_date)
);

CREATE INDEX idx_books_name ON books(name);
CREATE INDEX idx_students_full_name ON students(full_name);
CREATE INDEX idx_borrow_cards_status ON borrow_cards(borrowing);
CREATE INDEX idx_borrow_cards_dates ON borrow_cards(borrow_date, return_date);

INSERT INTO books (code, name, author, description, quantity) VALUES
('B001', 'Dế Mèn Phiêu Lưu Ký', 'Tô Hoài', 'Tác phẩm văn học thiếu nhi kinh điển.', 4),
('B002', 'Tắt Đèn', 'Ngô Tất Tố', 'Tiểu thuyết hiện thực Việt Nam.', 2),
('B003', 'Lão Hạc', 'Nam Cao', 'Truyện ngắn tiêu biểu về người nông dân.', 3),
('B004', 'Những Ngày Thơ Ấu', 'Nguyên Hồng', 'Hồi ký giàu cảm xúc về tuổi thơ.', 0),
('B005', 'Tôi Thấy Hoa Vàng Trên Cỏ Xanh', 'Nguyễn Nhật Ánh', 'Truyện dài trong sáng dành cho học sinh.', 5),
('B006', 'Kính Vạn Hoa', 'Nguyễn Nhật Ánh', 'Bộ truyện học trò gần gũi, hài hước.', 6),
('B007', 'Đất Rừng Phương Nam', 'Đoàn Giỏi', 'Câu chuyện phiêu lưu ở miền Tây Nam Bộ.', 2),
('B008', 'Tuổi Thơ Dữ Dội', 'Phùng Quán', 'Tác phẩm về thiếu niên trong thời chiến.', 3),
('B009', 'Số Đỏ', 'Vũ Trọng Phụng', 'Tiểu thuyết trào phúng nổi tiếng.', 1),
('B010', 'Chí Phèo', 'Nam Cao', 'Truyện ngắn hiện thực phê phán.', 0),
('B011', 'Vợ Nhặt', 'Kim Lân', 'Truyện ngắn về thân phận con người trong nạn đói.', 2),
('B012', 'Rừng Xà Nu', 'Nguyễn Trung Thành', 'Tác phẩm văn học cách mạng.', 4),
('B013', 'Chiếc Lược Ngà', 'Nguyễn Quang Sáng', 'Truyện ngắn cảm động về tình cha con.', 3),
('B014', 'Hai Đứa Trẻ', 'Thạch Lam', 'Truyện ngắn nhẹ nhàng, giàu chất thơ.', 2),
('B015', 'Cánh Đồng Bất Tận', 'Nguyễn Ngọc Tư', 'Tập truyện ngắn hiện đại.', 1);

INSERT INTO students (code, full_name, class_name) VALUES
('HS001', 'Nguyễn Văn A', '10A1'),
('HS002', 'Trần Thị Bích Ngọc', '10A1'),
('HS003', 'Lê Hoàng Nam', '10A2'),
('HS004', 'Phạm Tuấn Kiệt', '10A2'),
('HS005', 'Võ Minh Anh', '11B1'),
('HS006', 'Đặng Gia Hân', '11B1'),
('HS007', 'Bùi Quang Huy', '11B2'),
('HS008', 'Ngô Thanh Trúc', '11B2'),
('HS009', 'Hoàng Đức Mạnh', '12C1'),
('HS010', 'Phan Khánh Linh', '12C1'),
('HS011', 'Đỗ Nhật Minh', '12C2'),
('HS012', 'Mai Phương Thảo', '12C2'),
('HS013', 'Nguyễn Hải Đăng', '9A1'),
('HS014', 'Trịnh Bảo Châu', '9A2'),
('HS015', 'Lý Quốc Bảo', '9A3');

INSERT INTO borrow_cards (borrow_code, book_id, student_id, borrowing, borrow_date, return_date) VALUES
('MS-0001', (SELECT id FROM books WHERE code = 'B001'), (SELECT id FROM students WHERE code = 'HS001'), TRUE, '2026-06-01', '2026-06-15'),
('MS-0002', (SELECT id FROM books WHERE code = 'B002'), (SELECT id FROM students WHERE code = 'HS002'), TRUE, '2026-06-01', '2026-06-14'),
('MS-0003', (SELECT id FROM books WHERE code = 'B003'), (SELECT id FROM students WHERE code = 'HS003'), TRUE, '2026-06-02', '2026-06-16'),
('MS-0004', (SELECT id FROM books WHERE code = 'B004'), (SELECT id FROM students WHERE code = 'HS004'), TRUE, '2026-06-02', '2026-06-18'),
('MS-0005', (SELECT id FROM books WHERE code = 'B005'), (SELECT id FROM students WHERE code = 'HS005'), TRUE, '2026-06-03', '2026-06-17'),
('MS-0006', (SELECT id FROM books WHERE code = 'B006'), (SELECT id FROM students WHERE code = 'HS006'), TRUE, '2026-06-03', '2026-06-20'),
('MS-0007', (SELECT id FROM books WHERE code = 'B007'), (SELECT id FROM students WHERE code = 'HS007'), TRUE, '2026-06-04', '2026-06-19'),
('MS-0008', (SELECT id FROM books WHERE code = 'B008'), (SELECT id FROM students WHERE code = 'HS008'), TRUE, '2026-06-04', '2026-06-21'),
('MS-0009', (SELECT id FROM books WHERE code = 'B009'), (SELECT id FROM students WHERE code = 'HS009'), TRUE, '2026-06-05', '2026-06-22'),
('MS-0010', (SELECT id FROM books WHERE code = 'B010'), (SELECT id FROM students WHERE code = 'HS010'), TRUE, '2026-06-05', '2026-06-23'),
('MS-0011', (SELECT id FROM books WHERE code = 'B011'), (SELECT id FROM students WHERE code = 'HS011'), TRUE, '2026-06-06', '2026-06-24'),
('MS-0012', (SELECT id FROM books WHERE code = 'B012'), (SELECT id FROM students WHERE code = 'HS012'), TRUE, '2026-06-06', '2026-06-25'),
('MS-0013', (SELECT id FROM books WHERE code = 'B013'), (SELECT id FROM students WHERE code = 'HS013'), TRUE, '2026-06-07', '2026-06-26'),
('MS-0014', (SELECT id FROM books WHERE code = 'B014'), (SELECT id FROM students WHERE code = 'HS014'), TRUE, '2026-06-07', '2026-06-27'),
('MS-0015', (SELECT id FROM books WHERE code = 'B015'), (SELECT id FROM students WHERE code = 'HS015'), TRUE, '2026-06-08', '2026-06-28');
