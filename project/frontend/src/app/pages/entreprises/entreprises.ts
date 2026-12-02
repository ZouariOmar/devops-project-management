import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { EntrepriseService } from '../../services/entreprise.service';
import { Entreprise } from '../../models/entreprise.model';
import { CrudPage } from '../crud-page';

@Component({
  selector: 'app-entreprises',
  imports: [FormsModule],
  templateUrl: './entreprises.html',
  styleUrl: './entreprises.css'
})
export class EntreprisesComponent extends CrudPage<Entreprise> {
  readonly entreprises = this.items;

  constructor() {
    super(
      inject(EntrepriseService),
      () => ({ nom: '', adresse: '' }),
      'Supprimer cette entreprise ?',
    );
  }
}
