-- =====================================================================
-- 1. TẠO DATABASE VÀ CHỌN DATABASE
-- =====================================================================
IF DB_ID(N'QUANLISHOPQUANAO') IS NULL
BEGIN
    CREATE DATABASE QUANLISHOPQUANAO;
END
GO

USE QUANLISHOPQUANAO;
GO

-- =====================================================================
-- 2. TẠO CÁC BẢNG CSDL
-- =====================================================================
IF OBJECT_ID('dbo.MucDonHang', 'U') IS NOT NULL DROP TABLE dbo.MucDonHang;
IF OBJECT_ID('dbo.DonHang', 'U') IS NOT NULL DROP TABLE dbo.DonHang;
IF OBJECT_ID('dbo.SanPham', 'U') IS NOT NULL DROP TABLE dbo.SanPham;
IF OBJECT_ID('dbo.TaiKhoan', 'U') IS NOT NULL DROP TABLE dbo.TaiKhoan;
GO

CREATE TABLE dbo.TaiKhoan (
    id INT IDENTITY(1,1) PRIMARY KEY,
    tenDangNhap VARCHAR(50) NOT NULL UNIQUE,
    matKhau VARCHAR(255) NOT NULL,
    hoTen NVARCHAR(100) NOT NULL,
    email VARCHAR(100),
    vaiTro VARCHAR(20) NOT NULL DEFAULT 'USER', -- 'USER' hoặc 'ADMIN'
    trangThai BIT NOT NULL DEFAULT 1
);
GO

CREATE TABLE dbo.SanPham (
    id INT IDENTITY(1,1) PRIMARY KEY,
    maSP VARCHAR(30) NOT NULL UNIQUE,
    tenSP NVARCHAR(150) NOT NULL,
    danhMuc NVARCHAR(50) NOT NULL,
    gia DECIMAL(18,2) NOT NULL CHECK (gia >= 0),
    soLuongTon INT NOT NULL DEFAULT 0 CHECK (soLuongTon >= 0),
    hinhAnh VARCHAR(255),
    moTa NVARCHAR(500)
);
GO

CREATE TABLE dbo.DonHang (
    id INT IDENTITY(1,1) PRIMARY KEY,
    taiKhoanId INT NOT NULL FOREIGN KEY REFERENCES dbo.TaiKhoan(id),
    ngayDat DATETIME NOT NULL DEFAULT GETDATE(),
    tongTien DECIMAL(18,2) NOT NULL CHECK (tongTien >= 0),
    trangThai NVARCHAR(50) NOT NULL DEFAULT N'Chờ xác nhận',
    diaChiGiao NVARCHAR(255) NOT NULL,
    sdtNhan VARCHAR(20) NOT NULL
);
GO

CREATE TABLE dbo.MucDonHang (
    id INT IDENTITY(1,1) PRIMARY KEY,
    donHangId INT NOT NULL FOREIGN KEY REFERENCES dbo.DonHang(id) ON DELETE CASCADE,
    sanPhamId INT NOT NULL FOREIGN KEY REFERENCES dbo.SanPham(id),
    soLuong INT NOT NULL CHECK (soLuong > 0),
    donGia DECIMAL(18,2) NOT NULL CHECK (donGia >= 0)
);
GO

-- =====================================================================
-- 3. DỮ LIỆU MẪU TÀI KHOẢN (MẬT KHẨU THUẦN: 123456)
-- =====================================================================
INSERT INTO dbo.TaiKhoan (tenDangNhap, matKhau, hoTen, email, vaiTro, trangThai)
VALUES
    ('admin', '123456', N'Quản Trị Viên Shop', 'admin@shopquanao.local', 'ADMIN', 1),
    ('khach1', '123456', N'Nguyễn Văn Khách', 'khach1@shopquanao.local', 'USER', 1);
GO

-- =====================================================================
-- 4. DỮ LIỆU ĐẦY ĐỦ 20 SẢN PHẨM THEO THƯ MỤC IMAGE/
-- =====================================================================
INSERT INTO dbo.SanPham (maSP, tenSP, danhMuc, gia, soLuongTon, hinhAnh, moTa)
VALUES
    ('SP001', N'Áo khoác Bomber nam nữ', N'Ao', 420000, 25, 'boomber.jpg', N'Áo khoác bomber form rộng, vải dày dặn, dễ phối đồ'),
    ('SP002', N'Quần Kaki ống đứng', N'Quan', 310000, 30, 'kaki.jpg', N'Quần kaki đứng form lịch sự, chất vải mềm thoáng mát'),
    ('SP003', N'Giày Sneaker Classic', N'Giay', 650000, 18, 'sneaker_classic.jpg', N'Giày sneaker cổ điển đế êm, phù hợp đi học và đi chơi'),
    ('SP004', N'Quần Jean Denim xanh cổ điển', N'Quan', 380000, 22, 'denim.jpg', N'Quần denim bền màu, đường may chắc chắn, form trẻ trung'),
    ('SP005', N'Quần Cargo túi hộp', N'Quan', 390000, 20, 'cargo.jpg', N'Quần cargo phong cách streetwear nhiều túi tiện lợi'),
    ('SP006', N'Giày Sneaker Basic trắng', N'Giay', 520000, 28, 'sneaker_baisic.jpg', N'Giày sneaker basic tối giản, nhẹ chân, dễ kết hợp trang phục'),
    ('SP007', N'Áo Cardigan dệt kim', N'Ao', 295000, 15, 'cardigan.jpg', N'Áo cardigan len dệt kim mềm mại, giữ ấm nhẹ'),
    ('SP008', N'Túi đeo chéo thời trang', N'PhuKien', 185000, 35, 'tui.jpg', N'Túi đeo chéo nhỏ gọn, chống thấm nhẹ, đựng vừa vật dụng cá nhân'),
    ('SP009', N'Áo Polo thể thao nam', N'Ao', 240000, 40, 'polo.jpg', N'Áo polo co giãn 4 chiều, thấm hút mồ hôi tốt'),
    ('SP010', N'Áo sơ mi Classic tay dài', N'Ao', 275000, 24, 'classic.jpg', N'Áo sơ mi classic ít nhăn, phù hợp đi làm hoặc dự tiệc'),
    ('SP011', N'Áo thun Oversize form rộng', N'Ao', 179000, 50, 'over_size.jpg', N'Áo thun cotton oversize thoáng mát, năng động'),
    ('SP012', N'Áo Hoodie nỉ bông', N'Ao', 360000, 19, 'hoodie.jpg', N'Áo hoodie nỉ bông ấm áp, có mũ trùm tiện lợi'),
    ('SP013', N'Nón lưỡi trai phong cách', N'PhuKien', 120000, 45, 'non.jpg', N'Nón lưỡi trai điều chỉnh size linh hoạt, che nắng tốt'),
    ('SP014', N'Áo khoác suông trẻ trung', N'Ao', 345000, 16, 'suong.jpg', N'Áo khoác dáng suông thoải mái, phù hợp nhiều vóc dáng'),
    ('SP015', N'Áo sơ mi Oxford', N'Ao', 289000, 21, 'oxford.jpg', N'Áo sơ mi vải oxford đứng form, lịch lãm'),
    ('SP016', N'Áo khoác gió chống nắng', N'Ao', 265000, 27, 'khoac.jpg', N'Áo khoác nhẹ gọn gàng, chắn gió và chống nắng hiệu quả'),
    ('SP017', N'Áo Linen thoáng mát', N'Ao', 255000, 23, 'Linen.jpg', N'Áo chất liệu linen tự nhiên, mát mẻ cho thời tiết nóng'),
    ('SP018', N'Áo thun Slim Fit ôm vừa', N'Ao', 169000, 32, 'slim_fit.jpg', N'Áo thun slim fit tôn dáng, chất vải mịn đẹp'),
    ('SP019', N'Balo đi học / đi làm', N'PhuKien', 330000, 17, 'balo.jpg', N'Balo nhiều ngăn, có ngăn chống sốc tiện dụng'),
    ('SP020', N'Phụ kiện thời trang tuyển chọn', N'PhuKien', 150000, 30, 'images (1).jpg', N'Mẫu sản phẩm thời trang bổ sung trong bộ sưu tập');
GO

-- =====================================================================
-- 5. CÁC CÂU LỆNH KIỂM TRA & THAO TÁC SẢN PHẨM THƯỜNG DÙNG
-- =====================================================================
-- Xem toàn bộ sản phẩm
SELECT id, maSP, tenSP, danhMuc, gia, soLuongTon, hinhAnh, moTa
FROM dbo.SanPham
ORDER BY id;

-- Lọc sản phẩm theo danh mục (ví dụ: Ao, Quan, Giay, PhuKien)
SELECT * FROM dbo.SanPham WHERE danhMuc = N'Ao';

-- Tìm kiếm sản phẩm theo từ khóa
SELECT * FROM dbo.SanPham WHERE tenSP LIKE N'%Sneaker%' OR maSP LIKE N'%SP00%';

-- Cập nhật giá và tồn kho một sản phẩm
UPDATE dbo.SanPham
SET gia = 450000, soLuongTon = 30
WHERE maSP = 'SP001';

