package tn.esprit.autolocfin.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.autolocfin.Entities.Vehicule;
import tn.esprit.autolocfin.Entities.statutReservation;
import tn.esprit.autolocfin.repositories.VehiculeRepository;

import java.util.Formatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService{

    private final VehiculeRepository rrep;

    @Override
    public Vehicule ajouterVehicule(Vehicule Vehicule) {
        return rrep.save(Vehicule);
    }

    @Override
    public void supprimerVehicule(Long idVehicule) {
        rrep.deleteById(idVehicule);
    }

    @Override
    public Vehicule modifierVehicule(Vehicule Vehicule) {
        return rrep.save(Vehicule);
    }

    @Override
    public List<Vehicule> afficherListe() {
        return rrep.findAll();
    }

    @Override
    public Vehicule VehiculeparId(Long idVehicule) {
        return rrep.findById(idVehicule).orElse(null);
    }

    @Override
    public List<Vehicule> ajouterListe(List<Vehicule> Vehicules) {
        return rrep.saveAll(Vehicules);
    }

    @Override
    public List<String> modelesVehiculesReservationsTerminees() {
        return rrep.findModelesByStatut(statutReservation.TERMINEE);
    }

    @Scheduled(fixedRate = 18000)
    public void afficherModelesReservationsTerminees() {
        List<String> modeles = modelesVehiculesReservationsTerminees();
        Formatter system = null;
        System.out.println("liste des modeles"+modeles);
    }
}
