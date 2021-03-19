USE FlughafenDB;
GO

BULK INSERT dbo.Flughafen_Geo 
    FROM 'C:\dev\DNET2\DT4\dat\flughafen_geo.dat' 
   WITH (DATAFILETYPE='widenative'); 
GO
PRINT 'Imported Flughafen_Geo'

BULK INSERT dbo.Flug
    FROM 'C:\dev\DNET2\DT4\dat\flug.dat' 
   WITH (DATAFILETYPE='widenative'); 
GO
PRINT 'Imported Flug'

BULK INSERT dbo.Flughafen 
    FROM 'C:\dev\DNET2\DT4\dat\flughafen.dat' 
   WITH (DATAFILETYPE='widenative'); 
GO
PRINT 'Imported Flughafen'

BULK INSERT dbo.Fluglinie
    FROM 'C:\dev\DNET2\DT4\dat\fluglinie.dat' 
   WITH (DATAFILETYPE='widenative'); 
GO
PRINT 'Imported Fluglinie'

BULK INSERT dbo.Flugplan 
    FROM 'C:\dev\DNET2\DT4\dat\flugplan.dat' 
   WITH (DATAFILETYPE='widenative'); 
GO
PRINT 'Imported Flugplan'

BULK INSERT dbo.Flugzeug 
    FROM 'C:\dev\DNET2\DT4\dat\flugzeug.dat' 
   WITH (DATAFILETYPE='widenative'); 
GO
PRINT 'Imported Flugzeug'

BULK INSERT dbo.Flugzeug_Typ
    FROM 'C:\dev\DNET2\DT4\dat\flugzeug_typ.dat' 
   WITH (DATAFILETYPE='widenative'); 
GO
PRINT 'Imported Flugzeug_Typ'

BULK INSERT dbo.Mitarbeiter 
    FROM 'C:\dev\DNET2\DT4\dat\mitarbeiter.dat' 
   WITH (DATAFILETYPE='widenative'); 
GO
PRINT 'Imported Flughafen_Mitarbeiter'

BULK INSERT dbo.Passagier
    FROM 'C:\dev\DNET2\DT4\dat\passagier.dat' 
   WITH (DATAFILETYPE='widenative'); 
GO
PRINT 'Imported Passagier'

BULK INSERT dbo.Passagierdetails
    FROM 'C:\dev\DNET2\DT4\dat\passagierdetails.dat' 
   WITH (DATAFILETYPE='widenative'); 
GO
PRINT 'Imported Passagierdetails'

BULK INSERT dbo.Wetterdaten
    FROM 'C:\dev\DNET2\DT4\dat\wetterdaten.dat' 
   WITH (DATAFILETYPE='widenative'); 
GO
PRINT 'Imported Wetterdaten'

BULK INSERT dbo.Buchung
    FROM 'C:\dev\DNET2\DT4\dat\buchung.dat' 
   WITH (DATAFILETYPE='widenative'); 
GO
PRINT 'Imported Buchung'