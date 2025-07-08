USE master;
GO

-- Set database thành SINGLE_USER để kill hết connection
ALTER DATABASE WebICD SET SINGLE_USER WITH ROLLBACK IMMEDIATE;
GO


drop database WebICD;

drop table[dbo].[tblHaBaiCT];

drop table [dbo].[tblDMCang];

drop table [dbo].[tblDMHangTau];

drop table [dbo].[tblDMLoaiCont];

drop table [dbo].[tblDMTau];

drop table [dbo].[tblDMSoPhieu_HB];

drop table [dbo].[tblDMRoleAuthorizations];

drop table [dbo].[tblDMLogin];

drop table [dbo].[tblDMHaBai];

drop table [dbo].[tblDMKhachHang];

drop table [dbo].[tblDMRoles];