import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { TriviaService } from '../../services/trivia.service';
import { Question } from '../../models/question';
import { Answer } from '../../models/answer';

@Component({
  selector: 'app-trivia',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './trivia.html',
  styleUrl: './trivia.css'
})
export class Trivia implements OnInit {
  questions: Question[] = [];
  answers: { [id: string]: string } = {};
  results: Answer[] = [];
  loading = false;
  submitting = false;

  constructor(private triviaService: TriviaService) {}

  ngOnInit(): void {
    this.loadQuestions();
  }

  loadQuestions(): void {
    this.loading = true;
    this.triviaService.getQuestions().subscribe({
      next: (data) => {
        this.questions = data;
        this.loading = false;
      },
      error: (err) => {
        console.error('Error loading questions', err);
        this.loading = false;
      }
    });
  }

  submitAnswers(): void {
    this.submitting = true;
    const answerRequest: Answer[] = Object.entries(this.answers).map(([questionId, selectedAnswer]) => ({
      questionId,
      selectedAnswer,
      question: this.questions.find(q => q.id === questionId)?.text || '',
      correctFlag:false
    }));

    this.triviaService.submitAnswers(answerRequest).subscribe({
      next: (answerResponse) => {
        this.results = answerResponse;
        this.submitting = false;
      },
      error: (err) => {
        console.error('Error submitting answers', err);
        this.submitting = false;
      }
    });
  }

  retry(): void {
    this.results = [];
    this.answers = {};
  }
}
