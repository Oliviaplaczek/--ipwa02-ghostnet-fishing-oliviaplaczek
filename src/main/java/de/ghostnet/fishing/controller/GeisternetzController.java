package de.ghostnet.fishing.controller;

import de.ghostnet.fishing.dto.MapMarker;
import de.ghostnet.fishing.dto.NetzMeldenForm;
import de.ghostnet.fishing.model.GroesseTyp;
import de.ghostnet.fishing.model.MeldendePerson;
import de.ghostnet.fishing.service.GeisternetzService;
import de.ghostnet.fishing.service.PersonService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Controller für Startseite/Karte, Netzliste, Melden und Abschließen einer Bergung.
 */
@Controller
public class GeisternetzController {

    private final GeisternetzService geisternetzService;
    private final PersonService personService;

    public GeisternetzController(GeisternetzService geisternetzService, PersonService personService) {
        this.geisternetzService = geisternetzService;
        this.personService = personService;
    }

    /** Startseite mit Weltkarte (User Story 5 – COULD). */
    @GetMapping("/")
    public String index(Model model) {
        List<MapMarker> markers = geisternetzService.findeNetzeFuerKarte().stream()
                .map(MapMarker::vonGeisternetz)
                .toList();
        model.addAttribute("markers", markers);
        model.addAttribute("anzahlOffen", markers.size());
        return "index";
    }

    /** User Story 3: Liste der noch zu bergenden Netze. */
    @GetMapping("/netze")
    public String liste(Model model) {
        model.addAttribute("netze", geisternetzService.findeOffeneNetze());
        return "netze-liste";
    }

    /** User Story 1: Formular zum Melden anzeigen. */
    @GetMapping("/melden")
    public String meldenFormular(Model model) {
        if (!model.containsAttribute("form")) {
            model.addAttribute("form", new NetzMeldenForm());
        }
        model.addAttribute("groessen", GroesseTyp.values());
        return "netz-melden";
    }

    /** User Story 1: Meldung verarbeiten. */
    @PostMapping("/melden")
    public String melden(@Valid @ModelAttribute("form") NetzMeldenForm form,
                         BindingResult binding,
                         Model model,
                         RedirectAttributes redirect) {

        // Bedingte Pflichtprüfung: ein Name ist nur bei nicht-anonymer Meldung erforderlich.
        if (!form.isAnonym() && (form.getName() == null || form.getName().isBlank())) {
            binding.rejectValue("name", "NotBlank",
                    "Bei einer nicht-anonymen Meldung ist ein Name erforderlich.");
        }

        if (binding.hasErrors()) {
            model.addAttribute("groessen", GroesseTyp.values());
            return "netz-melden";
        }

        MeldendePerson melder = personService.erstelleMeldendePerson(
                form.getName(), form.getTelefonnummer(), form.isAnonym());
        geisternetzService.meldeGeisternetz(
                form.getLatitude(), form.getLongitude(), form.getGroesse(), melder);

        redirect.addFlashAttribute("erfolg", "Geisternetz erfolgreich gemeldet. Danke für deinen Beitrag!");
        return "redirect:/netze";
    }

    /** User Story 4: Bestätigungsseite vor dem Abschließen der Bergung. */
    @GetMapping("/netze/{id}/abschliessen")
    public String abschliessenFormular(@PathVariable Long id, Model model) {
        model.addAttribute("netz", geisternetzService.findeById(id));
        return "bergung-abschliessen";
    }

    /** User Story 4: Netz als geborgen markieren. */
    @PostMapping("/netze/{id}/geborgen")
    public String alsGeborgenMarkieren(@PathVariable Long id, RedirectAttributes redirect) {
        try {
            geisternetzService.markiereAlsGeborgen(id);
            redirect.addFlashAttribute("erfolg", "Geisternetz wurde als geborgen markiert.");
        } catch (RuntimeException e) {
            redirect.addFlashAttribute("fehler", e.getMessage());
        }
        return "redirect:/netze";
    }
}
