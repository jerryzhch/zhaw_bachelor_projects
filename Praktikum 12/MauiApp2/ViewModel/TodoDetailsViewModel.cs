using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using CommunityToolkit.Mvvm.ComponentModel;
using MauiApp2.Model;
using MauiApp2.ViewModel;

namespace MauiApp2.ViewModel
{ 
    [QueryProperty(nameof(Todo), "Todo")]
    public partial class TodoDetailsViewModel : BaseViewModel 
    { 
        [ObservableProperty]
        Todo todo; 
        public TodoDetailsViewModel() { } 
    } 
}