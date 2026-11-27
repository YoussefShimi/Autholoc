package tn.esprit.autolocfin.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autolocfin.Entities.Vehicule;
import tn.esprit.autolocfin.Entities.statutReservation;

import java.util.List;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule,Long> {
    @Query("SELECT DISTINCT r.vehicule.modele FROM Reservation r WHERE r.statut = :statut")
    List<String> findModelesByStatut(@Param("statut") statutReservation statut);

}
