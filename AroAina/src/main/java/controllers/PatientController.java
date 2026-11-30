package controllers;

import entities.Patient;
import org.springframework.context.ApplicationContext;
import rev.annotation.controller.Controller;
import rev.annotation.controller.UrlMapping;
import rev.utils.ModelAndView;
import services.PatientService;

@Controller
public class PatientController {

    // Liste des patients, avec la variable "liste" attendue par liste.jsp
    private ModelAndView listeAJour(PatientService service) {
        ModelAndView mv = new ModelAndView("liste");
        mv.addObject("liste", service.getAllPatients());
        return mv;
    }

    // Page d'accueil : http://localhost:8082/AroAinaTeste/
    @UrlMapping(value = "/", method = "GET")
    public ModelAndView accueil(ApplicationContext ctx) {
        return listeAJour(ctx.getBean(PatientService.class));
    }

    @UrlMapping(value = "/patients", method = "GET")
    public ModelAndView getAllPatient(ApplicationContext ctx) {
        return listeAJour(ctx.getBean(PatientService.class));
    }

    @UrlMapping(value = "/patients/voir", method = "GET")
    public ModelAndView voir(int id, ApplicationContext ctx) {
        ModelAndView mv = new ModelAndView("fiche-patient");
        mv.addObject("patient", ctx.getBean(PatientService.class).getPatientById(id));
        return mv;
    }

    // Affiche le formulaire vide
    @UrlMapping(value = "/patients/creer", method = "GET")
    public ModelAndView formulaireCreation() {
        return new ModelAndView("formulaire");
    }

    // Enregistre le nouveau patient
    @UrlMapping(value = "/patients/creer", method = "POST")
    public ModelAndView creer(Patient patient, ApplicationContext ctx) {
        PatientService service = ctx.getBean(PatientService.class);
        service.creer(patient);
        return listeAJour(service);
    }

    // Affiche le formulaire prérempli (bouton "Modifier" de la liste)
    @UrlMapping(value = "/patients/modifier", method = "GET")
    public ModelAndView formulaireModification(int id, ApplicationContext ctx) {
        ModelAndView mv = new ModelAndView("formulaire");
        mv.addObject("patient", ctx.getBean(PatientService.class).getPatientById(id));
        return mv;
    }

    @UrlMapping(value = "/patients/modifier", method = "POST")
    public ModelAndView mettreAJour(Patient patient, ApplicationContext ctx) {
        PatientService service = ctx.getBean(PatientService.class);
        service.modifier(patient);
        return listeAJour(service);
    }

    @UrlMapping(value = "/patients/supprimer", method = "POST")
    public ModelAndView supprimer(int id, ApplicationContext ctx) {
        PatientService service = ctx.getBean(PatientService.class);
        service.supprimer(id);
        return listeAJour(service);
    }
}