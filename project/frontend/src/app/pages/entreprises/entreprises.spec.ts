import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { EntreprisesComponent } from './entreprises';

describe('EntreprisesComponent', () => {
  const item = { id: 1, nom: 'Esprit', adresse: 'Tunis' };
  let fixture: ComponentFixture<EntreprisesComponent>;
  let component: EntreprisesComponent;
  let http: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    fixture = TestBed.createComponent(EntreprisesComponent);
    component = fixture.componentInstance;
    http = TestBed.inject(HttpTestingController);
    fixture.detectChanges();
    http.expectOne('/api/entreprise/all').flush([item]);
    fixture.detectChanges();
  });

  afterEach(() => {
    http.verify();
    vi.restoreAllMocks();
  });

  it('lists the loaded records', () => {
    expect(component.entreprises()).toEqual([item]);
    expect(fixture.nativeElement.querySelectorAll('tbody tr').length).toBe(1);
  });

  it('opens an empty form and closes it', () => {
    component.openAdd();
    fixture.detectChanges();
    expect(fixture.nativeElement.querySelector('.form-card')).not.toBeNull();
    expect(component.editMode()).toBe(false);

    component.cancel();
    expect(component.showForm()).toBe(false);
  });

  it('adds a record, then reloads', () => {
    component.openAdd();
    component.update('nom', 'new');
    component.save();

    const request = http.expectOne('/api/entreprise/add');
    expect(request.request.body.nom).toBe('new');
    request.flush(item);
    http.expectOne('/api/entreprise/all').flush([]);
    expect(component.showForm()).toBe(false);
  });

  it('updates an edited record', () => {
    component.edit(item);
    fixture.detectChanges();
    component.save();

    const request = http.expectOne('/api/entreprise/update');
    expect(request.request.method).toBe('PUT');
    request.flush(item);
    http.expectOne('/api/entreprise/all').flush([]);
  });

  it('deletes only after confirmation', () => {
    const confirm = vi.spyOn(window, 'confirm').mockReturnValue(false);
    component.delete(1);
    expect(http.match('/api/entreprise/delete/1').length).toBe(0);

    confirm.mockReturnValue(true);
    component.delete(1);
    const request = http.expectOne('/api/entreprise/delete/1');
    expect(request.request.method).toBe('DELETE');
    request.flush(null);
    http.expectOne('/api/entreprise/all').flush([]);
  });
});
