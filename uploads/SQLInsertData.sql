 INSERT INTO [dbo].[tblDMKhachHang] (
    [MaKH],
    [MST],
    [DiaChi],
    [DienThoai],
    [Email],
    [LienHe],
    [TenCT],
    [TrangThai]
)
VALUES 
(
    '3702670794',
    '3702670794',
    N'Số 26 VSIP II-A, Đường số 32, Khu công nghiệp Việt Nam - Singapore II-A, Tỉnh Bình Dương',
    '0909274859',
    'yen3.nguyen@tcl.com',
    N'Nguyễn Thị Yến',
    N'CÔNG TY TNHH ĐIỆN TỬ THÔNG MINH TCL (VIỆT NAM)',
    1
),
(
    'nqt',
    '4343',
    N'443',
    '4354354343',
    'nqtrung@gmail.com',
    N'dfdsf',
    N'aaaaa',
    1
);


SELECT TOP (1000) [MaCang]
      ,[UNLocode]
      ,[TenCang]
  FROM [WebICD].[dbo].[tblDMCang]


  EXEC sp_addlinkedserver 
    @server = 'connect M64\ICDTNM', 
    @srvproduct = '',
    @provider = 'SQLNCLI',  -- hoặc 'SQLNCLI11', 'SQLNCLI10' tùy phiên bản
    @datasrc = 'M64\ICDTNM'; -- IP hoặc tên máy chủ đích


	EXEC sp_addlinkedsrvlogin 
    @rmtsrvname = 'connect M64\ICDTNM', 
    @useself = 'false', 
    @locallogin = NULL, 
    @rmtuser = 'sa', 
    @rmtpassword = '281275';

	SELECT * FROM sys.servers WHERE is_linked = 1;

	go

INSERT INTO M68.WebICD.dbo.tblDMCang (MaCang, UNLocode, TenCang)
SELECT MaCang, UNLocode, TenCang
FROM [connect M64\ICDTNM].qlc_hotro.dbo.tblDMCang;

go

INSERT INTO [WebICD].[dbo].[tblDMHangTau] (MaHT, TenHT)
SELECT MaHT, TenHT
FROM [connect M64\ICDTNM].[qlc_hotro].[dbo].[tblDMHangTau];
go

INSERT INTO [WebICD].[dbo].[tblDMLoaiCont] (MaSo, ISO, GhiChu, KichThuoc)
SELECT MaSo, ISO, GhiChu, KichThuoc
FROM [connect M64\ICDTNM].[qlc_hotro].[dbo].[tblDMLoaiCont];
go

INSERT INTO [WebICD].[dbo].[tblDMTau] (MaTau, CSign, TenTau)
SELECT MaTau, CSign, TenTau
FROM [connect M64\ICDTNM].[qlc_hotro].[dbo].[tblDMTau];
go


INSERT INTO [WebICD].[dbo].[tblDMKhachHang] 
  (MaKH, MST, DiaChi, DienThoai, Email, LienHe, TenCT, TrangThai)
SELECT MaKH, MST, DiaChi, DienThoai, Email, LienHe, TenCT, TrangThai
FROM [connect M64\ICDTNM].[qlc_hotro].[dbo].[tblDMKhachHang];
go

INSERT INTO [WebICD].[dbo].[tblDMLogin] 
  (id, AccessFailedCount, Email, EmailConfirmed, LockoutEnabled, Nhom, Pass, PhoneNumber, PhoneNumberConfirmed, SecurityStamp, Status, TwoFactorEnabled, UserName, MaKH)
SELECT id, AccessFailedCount, Email, EmailConfirmed, LockoutEnabled, Nhom, Pass, PhoneNumber, PhoneNumberConfirmed, SecurityStamp, Status, TwoFactorEnabled, UserName, MaKH
FROM [connect M64\ICDTNM].[qlc_hotro].[dbo].[tblDMLogin];
go


INSERT INTO [WebICD].[dbo].[tblDMHaBai] ([id], [IPClient], [NgayHT], [TenKH], [TrangThai], [UserID], [MaKH])
SELECT [id], [IPClient], [NgayHT], [TenKH], [TrangThai], [UserID], [MaKH]
FROM [connect M64\ICDTNM].[qlc_hotro].[dbo].[tblHaBai];
go

INSERT INTO [WebICD].[dbo].[tblHaBaiCT]
    (id, SoCont, MGW, Tare, VGM, Booking, Chuyen, DaGetIn, IDNhap, LoaiHang, NgayHa, Seal, CangCT, CangDich, MaHT, LoaiCont, Tau)
SELECT
    id, SoCont, MGW, Tare, VGM, Booking, Chuyen, DaGetIn, IDNhap, LoaiHang, NgayHa, Seal, CangCT, CangDich, MaHT, LoaiCont, Tau
FROM
    [connect M64\ICDTNM].[qlc_hotro].[dbo].[tblHaBaiCT];



