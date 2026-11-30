package services;

import entities.Patient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repositories.PatientRepository;

import java.util.List;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    public Patient getPatientById(int id) {
        return patientRepository.findById(id).orElse(null);
    }

    public Patient creer(Patient p) {
        if (patientRepository.findByMail(p.getMail()).isPresent()) {
            throw new IllegalArgumentException("Ce mail est déjà utilisé.");
        }
        p.setId(null);
        return patientRepository.save(p);
    }

    public Patient modifier(Patient p) {
        Patient existant = getPatientById(p.getId());

        existant.setNom(p.getNom());
        existant.setPrenom(p.getPrenom());
        existant.setMail(p.getMail());
        existant.setContact(p.getContact());
        existant.setPoids(p.getPoids());
        existant.setTaille(p.getTaille());
        existant.setGroupeSanguin(p.getGroupeSanguin());
        return patientRepository.save(existant);
    }

    public void supprimer(int id) {
        patientRepository.deleteById(id);
    }

}
