// based on
// https://devblogs.microsoft.com/dotnet/corewcf-v1-released/
using CoreWCF;
using CoreWCF.Configuration;
using CoreWCF.Description;
using LibraryServiceSolution;

var builder = WebApplication.CreateBuilder(args);
builder.WebHost.ConfigureKestrel((context, options) => {
    options.AllowSynchronousIO = true;
});

// Add WSDL support
builder.Services.AddServiceModelServices().AddServiceModelMetadata();
builder.Services.AddSingleton<IServiceBehavior, UseRequestHeadersForMetadataAddressBehavior>();

var app = builder.Build();
app.UseServiceModel(builder => {
    builder.AddService<LibraryService>((serviceOptions) => { })
    .AddServiceEndpoint<LibraryService, ILibraryService>(new BasicHttpBinding(), "/LibraryService/basichttp")
    .AddServiceEndpoint<LibraryService, ILibraryService>(new WSHttpBinding(SecurityMode.Transport), "/LibraryService/WSHttps");
});
var serviceMetadataBehavior = app.Services.GetRequiredService<ServiceMetadataBehavior>();
serviceMetadataBehavior.HttpGetEnabled = true;
app.Logger.LogInformation("Starting Library Solution ...");
app.Run();