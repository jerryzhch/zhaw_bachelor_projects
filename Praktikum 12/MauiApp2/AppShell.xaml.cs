using MauiApp2.View;

namespace MauiApp2;

public partial class AppShell : Shell
{
	public AppShell()
	{
		InitializeComponent();
        Routing.RegisterRoute(nameof(TodoDetailsPage), typeof(TodoDetailsPage));
    }
}
