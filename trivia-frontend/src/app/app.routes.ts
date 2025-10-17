import { Routes } from '@angular/router';
import { Trivia } from './components/trivia/trivia';

export const routes: Routes = [
    { path: '', redirectTo: 'quiz', pathMatch: 'full' },
    { path: 'quiz', component: Trivia }
];
