import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Question } from '../models/question';
import { Answer } from '../models/answer';

@Injectable({
  providedIn: 'root'
})
export class TriviaService {
  private baseUrl = 'http://localhost:8080';

  constructor(private http: HttpClient) {}

  getQuestions(): Observable<Question[]> {
    return this.http.get<Question[]>(`${this.baseUrl}/questions`);
  }

  submitAnswers(answers:Answer[]): Observable<Answer[]> {
    return this.http.post<Answer[]>(`${this.baseUrl}/checkanswers`, answers);
  }
}
