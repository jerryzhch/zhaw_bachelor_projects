using MauiApp2.ViewModel;
using MauiApp2.Services;
using MauiApp2.View;
using MauiApp2.ViewModel;

namespace MauiApp2;

public static class MauiProgram
{
	public static MauiApp CreateMauiApp()
	{
		var builder = MauiApp.CreateBuilder();
		builder
			.UseMauiApp<App>()
			.ConfigureFonts(fonts =>
			{
				fonts.AddFont("OpenSans-Regular.ttf", "OpenSansRegular");
				fonts.AddFont("OpenSans-Semibold.ttf", "OpenSansSemibold");
			});
        builder.Services.AddSingleton<TodoService>();
        builder.Services.AddSingleton<TodosViewModel>();
        builder.Services.AddSingleton<MainPage>();
        builder.Services.AddTransient<TodoDetailsViewModel>();
		builder.Services.AddTransient<TodoDetailsPage>();
        builder.Services.AddSingleton<SettingsViewModel>();
		builder.Services.AddSingleton<SettingsPage>();

        return builder.Build();
	}
}
