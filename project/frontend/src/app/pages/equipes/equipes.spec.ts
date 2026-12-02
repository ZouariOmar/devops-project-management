import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { EquipesComponent } from './equipes';

describe('EquipesComponent', () => {
  const item = { id: 1, nom: 'Ops', specialite: 'DevOps', entreprise: { id: 2, nom: 'Esprit' } };
  let fixture: ComponentFixture<EquipesComponent>;
  let component: EquipesComponent;
  let http: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    fixture = TestBed.createComponent(EquipesComponent);
    component = fixture.componentInstance;
    http = TestBed.inject(HttpTestingController);
    fixture.detectChanges();
    http.expectOne('/api/equipe/all').flush([item]);
    http.expectOne('/api/entreprise/all').flush([]);
    fixture.detectChanges();
  });

  afterEach(() => {
    http.verify();
    vi.restoreAllMocks();
  });

  it('lists the loaded records', () => {
    expect(component.equipes()).toEqual([item]);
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

    const request = http.expectOne('/api/equipe/add');
    expect(request.request.body.nom).toBe('new');
    request.flush(item);
    http.expectOne('/api/equipe/all').flush([]);
    expect(component.showForm()).toBe(false);
  });

  it('updates an edited record', () => {
    component.edit(item);
    fixture.detectChanges();
    component.save();

    const request = http.expectOne('/api/equipe/update');
    expect(request.request.method).toBe('PUT');
    request.flush(item);
    http.expectOne('/api/equipe/all').flush([]);
  });

  it('deletes only after confirmation', () => {
    const confirm = vi.spyOn(window, 'confirm').mockReturnValue(false);
    component.delete(1);
    expect(http.match('/api/equipe/delete/1').length).toBe(0);

    confirm.mockReturnValue(true);
    component.delete(1);
    const request = http.expectOne('/api/equipe/delete/1');
    expect(request.request.method).toBe('DELETE');
    request.flush(null);
    http.expectOne('/api/equipe/all').flush([]);
  });

  it('sends the selected entreprise with the payload', () => {
    component.openAdd();
    component.selectedEntrepriseId.set(2);
    component.save();

    const request = http.expectOne('/api/equipe/add');
    expect(request.request.body.entreprise).toEqual({ id: 2 });
    request.flush(item);
    http.expectOne('/api/equipe/all').flush([]);
  });

  it('restores the selected entreprise when editing', () => {
    component.edit(item);
    expect(component.selectedEntrepriseId()).toBe(2);
  });
});
