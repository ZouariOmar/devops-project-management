import { Directive, OnInit, signal } from '@angular/core';
import { Observable } from 'rxjs';

export interface CrudService<T> {
  getAll(): Observable<T[]>;
  add(item: T): Observable<T>;
  update(item: T): Observable<T>;
  delete(id: number): Observable<void>;
}

/** List, form and delete behaviour shared by the pages. */
@Directive()
export abstract class CrudPage<T extends { id?: number }> implements OnInit {
  readonly items = signal<T[]>([]);
  readonly showForm = signal(false);
  readonly editMode = signal(false);
  readonly current;

  protected constructor(
    private readonly crud: CrudService<T>,
    private readonly emptyItem: () => T,
    private readonly deleteMessage: string,
  ) {
    this.current = signal<T>(emptyItem());
  }

  ngOnInit() { this.load(); }

  load() { this.crud.getAll().subscribe(data => this.items.set(data)); }

  openAdd() {
    this.current.set(this.emptyItem());
    this.editMode.set(false);
    this.showForm.set(true);
  }

  edit(item: T) {
    this.current.set({ ...item });
    this.editMode.set(true);
    this.showForm.set(true);
  }

  save() {
    const request = this.editMode()
      ? this.crud.update(this.payload())
      : this.crud.add(this.payload());
    request.subscribe(() => { this.load(); this.cancel(); });
  }

  delete(id: number) {
    if (confirm(this.deleteMessage))
      this.crud.delete(id).subscribe(() => this.load());
  }

  cancel() { this.showForm.set(false); }

  update(field: keyof T, value: string | number) {
    this.current.update(c => ({ ...c, [field]: value }));
  }

  /** What `save` sends; pages with a relation add it here. */
  protected payload(): T { return this.current(); }
}
