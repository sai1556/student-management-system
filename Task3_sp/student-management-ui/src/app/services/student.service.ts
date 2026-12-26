import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { tap } from 'rxjs';
import { Student } from '../models/student';

@Injectable({ providedIn: 'root' })
export class StudentService {
  private url = 'http://localhost:8080/api/students';
  private students: Student[] = [];

  constructor(private http: HttpClient) {
    this.reload();
  }

  reload(): void {
    this.http.get<Student[]>(this.url).subscribe(data => this.students = data);
  }

  getAll(): Student[] {
    return this.students;
  }

  add(student: Omit<Student, 'id'>) {
    return this.http.post<Student>(this.url, student).pipe(tap(() => this.reload()));
  }

  update(student: Student) {
    return this.http.put<Student>(`${this.url}/${student.id}`, student).pipe(tap(() => this.reload()));
  }

  delete(id: number): void {
    this.http.delete(`${this.url}/${id}`).subscribe({
      next: () => this.reload(),
      error: () => alert('Delete failed.')
    });
  }

  search(term: string): Student[] {
    const text = term.trim().toLowerCase();
    return this.students.filter(s =>
      [s.fullName, s.email, s.course].some(v => v.toLowerCase().includes(text))
    );
  }
}