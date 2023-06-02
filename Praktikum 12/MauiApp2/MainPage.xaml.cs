using MauiApp2.ViewModel;

namespace MauiApp2;
public partial class MainPage : ContentPage
{
	int count = 0;

	public MainPage(TodosViewModel viewModel)
	{
		InitializeComponent();
		BindingContext = viewModel;
	}

	private void OnCounterClicked(object sender, EventArgs e)
	{
	}
}

