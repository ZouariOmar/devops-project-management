import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ProjetsDetaillesComponent } from './projets-detailles';

describe('ProjetsDetaillesComponent', () => {
  const item = { id: 1, description: 'CI', technologie: 'Jenkins', coutProvisoire: 10, dateDebut: '2026-12-02', projet: { id: 3 } };
  let fixture: ComponentFixture<ProjetsDetaillesComponent>;
  let component: ProjetsDetaillesComponent;
  let http: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    fixture = TestBed.createComponent(ProjetsDetaillesComponent);
    component = fixture.componentInstance;
    http = TestBed.inject(HttpTestingController);
    fixture.detectChanges();
    http.expectOne('/api/projet-detaille/all').flush([item]);
    http.expectOne('/api/projet/all').flush([]);
    fixture.detectChanges();
  });

  afterEach(() => {
    http.verify();
    vi.restoreAllMocks();
  });

  it('lists the loaded records', () => {
    expect(component.projetsDetailles()).toEqual([item]);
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
    component.update('description', 'new');
    component.save();

    const request = http.expectOne('/api/projet-detaille/add');
    expect(request.request.body.description).toBe('new');
    request.flush(item);
    http.expectOne('/api/projet-detaille/all').flush([]);
    expect(component.showForm()).toBe(false);
  });

  it('updates an edited record', () => {
    component.edit(item);
    fixture.detectChanges();
    component.save();

    const request = http.expectOne('/api/projet-detaille/update');
    expect(request.request.method).toBe('PUT');
    request.flush(item);
    http.expectOne('/api/projet-detaille/all').flush([]);
  });

  it('deletes only after confirmation', () => {
    const confirm = vi.spyOn(window, 'confirm').mockReturnValue(false);
    component.delete(1);
    expect(http.match('/api/projet-detaille/delete/1').length).toBe(0);

    confirm.mockReturnValue(true);
    component.delete(1);
    const request = http.expectOne('/api/projet-detaille/delete/1');
    expect(request.request.method).toBe('DELETE');
    request.flush(null);
    http.expectOne('/api/projet-detaille/all').flush([]);
  });

  it('sends the selected projet with the payload', () => {
    component.openAdd();
    component.selectedProjetId.set(3);
    component.save();

    const request = http.expectOne('/api/projet-detaille/add');
    expect(request.request.body.projet).toEqual({ id: 3 });
    request.flush(item);
    http.expectOne('/api/projet-detaille/all').flush([]);
  });

  it('restores the selected projet when editing', () => {
    component.edit(item);
    expect(component.selectedProjetId()).toBe(3);
  });
});
