using MauiApp2.ViewModel;

namespace MauiApp2.View;

public partial class TodoDetailsPage : ContentPage
{
    public TodoDetailsPage(TodoDetailsViewModel viewModel) 
    {
        InitializeComponent();
        BindingContext = viewModel;
    }
}