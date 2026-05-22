package org.Web;

import org.Entity.TechniqueEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.Entity.MissionEntity;
import org.Base.Mission;
import org.Parsers.MissionParserFactory;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.file.Files;

@Controller
@RequestMapping("/archive")
public class ArchiveController {

    private final MissionService service;
    private final MissionRepository repository;

    public ArchiveController(MissionService service, MissionRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @GetMapping
    public String index(Model model) {
        model.addAttribute("missions", repository.findAll()); // Извлекаем данные из PostgreSQL
        return "index";
    }

    @GetMapping("/upload")
    public String uploadPage() {
        return "upload";
    }

    @PostMapping("/upload")
    public String handleFileUpload(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) return "redirect:/archive/upload?error=empty";

        File tempFile = null;
        try {
            tempFile = File.createTempFile("upload-", file.getOriginalFilename());
            try (FileOutputStream fos = new FileOutputStream(tempFile)) {
                fos.write(file.getBytes());
            }

            Mission missionModel = MissionParserFactory.getParser(tempFile).parse(tempFile);
            service.saveMission(missionModel);

        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/archive/upload?error=failed";
        } finally {
            if (tempFile != null) tempFile.delete();
        }
        return "redirect:/archive";
    }

    @GetMapping("/report/{id}")
    public String report(@PathVariable Long id, Model model) {
        MissionEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Миссия не найдена"));

        model.addAttribute("mission", entity);
        return "report";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        MissionEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Миссия не найдена"));

        model.addAttribute("mission", entity);
        return "edit";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute MissionEntity mission) {
        MissionEntity existing = repository.findById(mission.getId()).orElseThrow();

        existing.setLocation(mission.getLocation());
        existing.setDate(mission.getDate());
        existing.setOutcome(mission.getOutcome());

        for (int i = 0; i < mission.getTechniques().size(); i++) {
            TechniqueEntity updatedTech = mission.getTechniques().get(i);
            TechniqueEntity existingTech = existing.getTechniques().get(i);
            existingTech.setName(updatedTech.getName());
            existingTech.setDamage((int) updatedTech.getDamage());
        }

        repository.save(existing);
        return "redirect:/archive";
    }
}