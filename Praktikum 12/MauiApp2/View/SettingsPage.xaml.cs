using MauiApp2.ViewModel;

namespace MauiApp2.View;

public partial class SettingsPage : ContentPage
{
    public SettingsPage(SettingsViewModel viewModel) 
    { 
        InitializeComponent();
        BindingContext = viewModel;
    }
    private void ThemePicker_SelectedIndexChanged(object sender, EventArgs e) 
    { 
        var picker = (Picker)sender; 
        var selectedItem = (string)picker.SelectedItem; 
        if (selectedItem != null) 
        { 
            (BindingContext as ViewModel.SettingsViewModel).LoadNewTheme(selectedItem); 
        } 
    }
}