USE FlughafenDB;
GO

ALTER DATABASE [FlughafenDB] SET RECOVERY SIMPLE;
GO

BULK INSERT dbo.Flughafen_Geo 
    FROM 'C:\Users\jerry\Documents\GitHub\dnet2-labs-02\NET2 Praktikum 4\dat\flughafen_geo.dat' 
   WITH (DATAFILETYPE='widenative', TABLOCK); 
GO
PRINT 'Imported Flughafen_Geo'

BULK INSERT dbo.Flug
    FROM 'C:\Users\jerry\Documents\GitHub\dnet2-labs-02\NET2 Praktikum 4\dat\flug.dat' 
   WITH (DATAFILETYPE='widenative', TABLOCK); 
GO
PRINT 'Imported Flug'

BULK INSERT dbo.Flughafen 
    FROM 'C:\Users\jerry\Documents\GitHub\dnet2-labs-02\NET2 Praktikum 4\dat\flughafen.dat' 
   WITH (DATAFILETYPE='widenative', TABLOCK); 
GO
PRINT 'Imported Flughafen'

BULK INSERT dbo.Fluglinie
    FROM 'C:\Users\jerry\Documents\GitHub\dnet2-labs-02\NET2 Praktikum 4\dat\fluglinie.dat' 
   WITH (DATAFILETYPE='widenative', TABLOCK); 
GO
PRINT 'Imported Fluglinie'

BULK INSERT dbo.Flugplan 
    FROM 'C:\Users\jerry\Documents\GitHub\dnet2-labs-02\NET2 Praktikum 4\dat\flugplan.dat' 
   WITH (DATAFILETYPE='widenative', TABLOCK); 
GO
PRINT 'Imported Flugplan'

BULK INSERT dbo.Flugzeug 
    FROM 'C:\Users\jerry\Documents\GitHub\dnet2-labs-02\NET2 Praktikum 4\dat\flugzeug.dat' 
   WITH (DATAFILETYPE='widenative', TABLOCK); 
GO
PRINT 'Imported Flugzeug'

BULK INSERT dbo.Flugzeug_Typ
    FROM 'C:\Users\jerry\Documents\GitHub\dnet2-labs-02\NET2 Praktikum 4\dat\flugzeug_typ.dat' 
   WITH (DATAFILETYPE='widenative', TABLOCK); 
GO
PRINT 'Imported Flugzeug_Typ'

BULK INSERT dbo.Mitarbeiter 
    FROM 'C:\Users\jerry\Documents\GitHub\dnet2-labs-02\NET2 Praktikum 4\dat\mitarbeiter.dat' 
   WITH (DATAFILETYPE='widenative', TABLOCK); 
GO
PRINT 'Imported Flughafen_Mitarbeiter'

BULK INSERT dbo.Passagier
    FROM 'C:\Users\jerry\Documents\GitHub\dnet2-labs-02\NET2 Praktikum 4\dat\passagier.dat' 
   WITH (DATAFILETYPE='widenative', TABLOCK); 
GO
PRINT 'Imported Passagier'

BULK INSERT dbo.Passagierdetails
    FROM 'C:\Users\jerry\Documents\GitHub\dnet2-labs-02\NET2 Praktikum 4\dat\passagierdetails.dat' 
   WITH (DATAFILETYPE='widenative', TABLOCK); 
GO
PRINT 'Imported Passagierdetails'

BULK INSERT dbo.Wetterdaten
    FROM 'C:\Users\jerry\Documents\GitHub\dnet2-labs-02\NET2 Praktikum 4\dat\wetterdaten.dat' 
   WITH (DATAFILETYPE='widenative', TABLOCK); 
GO
PRINT 'Imported Wetterdaten'

BULK INSERT dbo.Buchung
    FROM 'C:\Users\jerry\Documents\GitHub\dnet2-labs-02\NET2 Praktikum 4\dat\buchung.dat' 
   WITH (DATAFILETYPE='widenative', TABLOCK); 
GO
PRINT 'Imported Buchung'

ALTER DATABASE [FlughafenDB] SET RECOVERY FULL;
GO