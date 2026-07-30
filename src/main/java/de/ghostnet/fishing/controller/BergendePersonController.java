package de.ghostnet.fishing.controller;

import de.ghostnet.fishing.dto.BergungForm;
import de.ghostnet.fishing.model.BergendePerson;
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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Controller für User Story 2: Eine bergende Person trägt sich für die
 * Bergung eines bestimmten Geisternetzes ein.
 */
@Controller
@RequestMapping("/netze/{id}/bergen")
public class BergendePersonController {

    private final GeisternetzService geisternetzService;
    private final PersonService personService;

    public BergendePersonController(GeisternetzService geisternetzService, PersonService personService) {
        this.geisternetzService = geisternetzService;
        this.personService = personService;
    }

    @GetMapping
    public String formular(@PathVariable Long id, Model model) {
        model.addAttribute("netz", geisternetzService.findeById(id));
        if (!model.containsAttribute("form")) {
            model.addAttribute("form", new BergungForm());
        }
        return "bergung-eintragen";
    }

    @PostMapping
    public String eintragen(@PathVariable Long id,
                            @Valid @ModelAttribute("form") BergungForm form,
                            BindingResult binding,
                            Model model,
                            RedirectAttributes redirect) {

        if (binding.hasErrors()) {
            model.addAttribute("netz", geisternetzService.findeById(id));
            return "bergung-eintragen";
        }

        try {
            BergendePerson berger = personService.erstelleBergendePerson(
                    form.getName(), form.getTelefonnummer());
            geisternetzService.trageBergungEin(id, berger);
            redirect.addFlashAttribute("erfolg",
                    "Du bist jetzt für die Bergung dieses Geisternetzes eingetragen.");
        } catch (RuntimeException e) {
            redirect.addFlashAttribute("fehler", e.getMessage());
        }
        return "redirect:/netze";
    }
}
