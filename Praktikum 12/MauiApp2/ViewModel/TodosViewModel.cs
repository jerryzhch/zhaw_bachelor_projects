using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

using MauiApp2.Services;
using CommunityToolkit.Mvvm.Input;
using MauiApp2.Model;
using System.Collections.ObjectModel;
using System.Diagnostics;
using MauiApp2.View;

namespace MauiApp2.ViewModel
{
    public partial class TodosViewModel : BaseViewModel
    {
        public ObservableCollection<Todo> Todos { get; } = new
        ObservableCollection<Todo>();
        TodoService todoService;
        public TodosViewModel(TodoService todoService)
        {
            Title = "Todos";
            this.todoService = todoService;
        }

        [RelayCommand]
        async Task GetTodosAsync()
        {
            if (IsBusy)
            {
                return;
            }
            try
            {
                IsBusy = true;
                var todos = await todoService.GetTodos();
                if (Todos.Count != 0)
                {
                    Todos.Clear();
                }
                foreach (var todo in todos)
                {
                    Todos.Add(todo);
                }
            }
            catch (Exception ex)
            {
                Debug.WriteLine($"Unable to get todos: {ex.Message}");
                await Shell.Current.DisplayAlert("Error!", ex.Message, "OK");
            }
            finally
            {
                IsBusy = false;
            }
        }

        [RelayCommand] 
        async Task GoToDetails(Todo todo) {
            if (todo == null) { return; } 
            await Shell.Current.GoToAsync(nameof(TodoDetailsPage), true, new Dictionary<string, object> { { "Todo", todo } });
        }
    }
}
