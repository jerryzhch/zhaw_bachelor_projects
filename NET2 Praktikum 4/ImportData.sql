USE FlughafenDB;
GO

ALTER DATABASE [FlughafenDB] SET RECOVERY SIMPLE;
GO

BULK INSERT dbo.Flughafen_Geo 
    FROM 'C:\...\Praktikum 4\Dat\flughafen_geo.dat' 
   WITH (DATAFILETYPE='widenative', TABLOCK); 
GO
PRINT 'Imported Flughafen_Geo'

BULK INSERT dbo.Flug
    FROM 'C:\...\Praktikum 4\Dat\flug.dat' 
   WITH (DATAFILETYPE='widenative', TABLOCK); 
GO
PRINT 'Imported Flug'

BULK INSERT dbo.Flughafen 
    FROM 'C:\...\Praktikum 4\Dat\flughafen.dat' 
   WITH (DATAFILETYPE='widenative', TABLOCK); 
GO
PRINT 'Imported Flughafen'

BULK INSERT dbo.Fluglinie
    FROM 'C:\...\Praktikum 4\Dat\fluglinie.dat' 
   WITH (DATAFILETYPE='widenative', TABLOCK); 
GO
PRINT 'Imported Fluglinie'

BULK INSERT dbo.Flugplan 
    FROM 'C:\...\Praktikum 4\Dat\flugplan.dat' 
   WITH (DATAFILETYPE='widenative', TABLOCK); 
GO
PRINT 'Imported Flugplan'

BULK INSERT dbo.Flugzeug 
    FROM 'C:\...\Praktikum 4\Dat\flugzeug.dat' 
   WITH (DATAFILETYPE='widenative', TABLOCK); 
GO
PRINT 'Imported Flugzeug'

BULK INSERT dbo.Flugzeug_Typ
    FROM 'C:\...\Praktikum 4\Dat\flugzeug_typ.dat' 
   WITH (DATAFILETYPE='widenative', TABLOCK); 
GO
PRINT 'Imported Flugzeug_Typ'

BULK INSERT dbo.Mitarbeiter 
    FROM 'C:\...\Praktikum 4\Dat\mitarbeiter.dat' 
   WITH (DATAFILETYPE='widenative', TABLOCK); 
GO
PRINT 'Imported Flughafen_Mitarbeiter'

BULK INSERT dbo.Passagier
    FROM 'C:\...\Praktikum 4\Dat\passagier.dat' 
   WITH (DATAFILETYPE='widenative', TABLOCK); 
GO
PRINT 'Imported Passagier'

BULK INSERT dbo.Passagierdetails
    FROM 'C:\...\Praktikum 4\Dat\passagierdetails.dat' 
   WITH (DATAFILETYPE='widenative', TABLOCK); 
GO
PRINT 'Imported Passagierdetails'

BULK INSERT dbo.Wetterdaten
    FROM 'C:\...\Praktikum 4\Dat\wetterdaten.dat' 
   WITH (DATAFILETYPE='widenative', TABLOCK); 
GO
PRINT 'Imported Wetterdaten'

BULK INSERT dbo.Buchung
    FROM 'C:\...\Praktikum 4\Dat\buchung.dat' 
   WITH (DATAFILETYPE='widenative', TABLOCK); 
GO
PRINT 'Imported Buchung'

ALTER DATABASE [FlughafenDB] SET RECOVERY FULL;
GO