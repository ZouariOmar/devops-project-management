import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';
import { EntrepriseService } from './entreprise.service';
import { EquipeService } from './equipe.service';
import { ProjetDetailleService } from './projet-detaille.service';
import { ProjetService } from './projet.service';

describe('services', () => {
  let http: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    http = TestBed.inject(HttpTestingController);
  });

  afterEach(() => http.verify());

  it('reads a record by id', () => {
    TestBed.inject(EntrepriseService).getById(1).subscribe();
    TestBed.inject(EquipeService).getById(1).subscribe();
    TestBed.inject(ProjetService).getById(1).subscribe();
    TestBed.inject(ProjetDetailleService).getById(1).subscribe();

    for (const path of ['entreprise', 'equipe', 'projet', 'projet-detaille']) {
      expect(http.expectOne(`/api/${path}/get/1`).request.method).toBe('GET');
    }
  });

  it('assigns a team to a company', () => {
    TestBed.inject(EquipeService).assignToEntreprise(1, 2).subscribe();
    expect(http.expectOne('/api/equipe/assign-entreprise/1/2').request.method).toBe('PUT');
  });

  it('assigns details to a project', () => {
    TestBed.inject(ProjetDetailleService).assignToProjet(1, 3).subscribe();
    expect(http.expectOne('/api/projet-detaille/assign-projet/1/3').request.method).toBe('PUT');
  });
});
