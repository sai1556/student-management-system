import { Component } from '@angular/core';
import { StudentService } from '../../services/student.service';

@Component({
  selector: 'app-dashboard',
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.css']
})
export class DashboardComponent {
  constructor(private studentService: StudentService) {}

  get total(): number {
    return this.studentService.getAll().length;
  }

  get courseStats() {
    const counts = new Map<string, { name: string; count: number }>();
    for (const s of this.studentService.getAll()) {
      const key = s.course.trim().toLowerCase();
      const item = counts.get(key) || { name: s.course.trim(), count: 0 };
      item.count++;
      counts.set(key, item);
    }
    return Array.from(counts.values()).map(c => ({
      ...c,
      percent: Math.round((c.count / this.total) * 100)
    }));
  }
}