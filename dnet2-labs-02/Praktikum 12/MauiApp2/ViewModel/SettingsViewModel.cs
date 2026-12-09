using CommunityToolkit.Mvvm.ComponentModel;
using Microsoft.Maui.Hosting;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace MauiApp2.ViewModel
{
    public partial class SettingsViewModel : BaseViewModel
    {

        private Dictionary<string, ResourceDictionary> defaultThemes = new Dictionary<string, ResourceDictionary>() { { "Light", new MauiApp2.Resources.Themes.Light() }, { "Dark", new MauiApp2.Resources.Themes.Dark() }, { "Earth", new MauiApp2.Resources.Themes.Earth() }, { "Pink", new MauiApp2.Resources.Themes.Pink() } };
        public List<string> Themes { get; set; }
        public SettingsViewModel() 
        {
            Themes = defaultThemes.Select(x => x.Key).ToList();
        }
        public void LoadNewTheme(string themeName) 
        { 
            if (!MainThread.IsMainThread) 
            { 
                MainThread.BeginInvokeOnMainThread(() => LoadNewTheme(themeName)); 
                return; 
            } 
            ResourceDictionary dictionary = defaultThemes[themeName]; 
            if (dictionary != null) 
            { 
                Application.Current.Resources.MergedDictionaries.Clear(); 
                Application.Current.Resources.MergedDictionaries.Add(new MauiApp2.Resources.Styles.ThemeStyles());
                Application.Current.Resources.MergedDictionaries.Add(new MauiApp2.Resources.Themes.BasicTheme()); 
                Application.Current.Resources.MergedDictionaries.Add(dictionary); 
            } 
        }
    }
}
