using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

using MauiApp2.Model;
using System.Text.Json;
namespace MauiApp2.Services
{
    public class TodoService
    {
        List<Todo> todoList = new List<Todo>();
        public async Task<List<Todo>> GetTodos()
        {
            if (todoList?.Count > 0)
            {
                return todoList;
            }
            using var stream = await
            FileSystem.OpenAppPackageFileAsync("tododata.json");
            using var reader = new StreamReader(stream);
            var contents = await reader.ReadToEndAsync();
            todoList = JsonSerializer.Deserialize<List<Todo>>(contents);
            return todoList;
        }
    }
}