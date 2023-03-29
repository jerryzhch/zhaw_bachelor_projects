import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, of } from 'rxjs';
import { environment } from 'src/environments/environment';
import { TodoItemControllerService, TodoItemListsDTO } from '../openapi-gen';

@Injectable({
  providedIn: 'root',
})
export class TodoService {
  private todos = ['Kochen', 'Einkaufen', 'Wohnung reinigen'];
  private baseUrl: string;
  constructor(private http: HttpClient) {
    this.baseUrl = environment.API_BASE_PATH;
  }
  getListIDs(): Observable<TodoItemListsDTO> {
    return this.http.get(this.baseUrl + '/api/v1/listids');
  }
  getTodos(): string[] {
    return this.todos;
  }
  getObservableTodos(): Observable<string[]> {
    return of(this.todos);
  }
}
