namespace MauiApp2;

public partial class App : Application
{
	public App()
	{
		InitializeComponent();
        Resources.MergedDictionaries.Add(new MauiApp2.Resources.Styles.ThemeStyles());
        MainPage = new AppShell();
	}
}
