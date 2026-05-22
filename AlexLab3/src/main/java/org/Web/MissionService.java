package org.Web;

import org.Base.*;
import org.Entity.*;
import org.Output.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.stream.Collectors;

@Service
public class MissionService {
    private final MissionRepository repository;

    public MissionService(MissionRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public MissionEntity saveMission(Mission model) {
        MissionEntity entity = new MissionEntity();
        entity.setMissionId(model.getMissionId());
        entity.setDate(model.getDate());
        entity.setLocation(model.getLocation());
        entity.setOutcome(model.getOutcome());

        entity.setExtraFields(model.getExtraFields());

        if (model.getCurse() != null) {
            CurseEntity ce = new CurseEntity();
            ce.setName(model.getCurse().getName());
            ce.setThreatLevel(model.getCurse().getThreatLevel());
            entity.setCurse(ce);
        }

        if (model.getSorcerers() != null) {
            for (Sorcerer s : model.getSorcerers()) {
                SorcererEntity se = new SorcererEntity();
                se.setName(s.getName());
                se.setRank(s.getRank());
                entity.addSorcerer(se);
            }
        }

        if (model.getTechniques() != null) {
            for (Technique t : model.getTechniques()) {
                TechniqueEntity te = new TechniqueEntity();
                te.setName(t.getName());
                te.setType(t.getType());
                te.setOwner(t.getOwner());
                te.setDamage((int) t.getDamage());
                te.setMission(entity);
                entity.getTechniques().add(te);
            }
        }

        return repository.save(entity);
    }

    public String buildReport(Long id) {
        MissionEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Миссия не найдена в архиве!"));

        Mission model = mapToModel(entity);
        Summary summary = new DetailedSummary(new SummaryBase(model), model);

        return summary.getOutput();
    }

    private Mission mapToModel(MissionEntity entity) {
        Mission model = new Mission();
        model.setMissionId(entity.getMissionId());
        model.setDate(entity.getDate());
        model.setLocation(entity.getLocation());
        model.setOutcome(entity.getOutcome());

        if (entity.getCurse() != null) {
            Curse c = new Curse();
            c.setName(entity.getCurse().getName());
            c.setThreatLevel(entity.getCurse().getThreatLevel());
            model.setCurse(c);
        }

        model.setSorcerers(entity.getSorcerers().stream().map(se -> {
            Sorcerer s = new Sorcerer();
            s.setName(se.getName());
            s.setRank(se.getRank());
            return s;
        }).collect(Collectors.toList()));

        if (entity.getTechniques() != null) {
            model.setTechniques(entity.getTechniques().stream().map(te -> {
                Technique t = new Technique();
                t.setName(te.getName());
                t.setType(te.getType());
                t.setOwner(te.getOwner());
                t.setDamage(te.getDamage());
                return t;
            }).collect(Collectors.toList()));
        }

        if (entity.getExtraFields() != null) {
            entity.getExtraFields().forEach(model::addExtraField);
        }

        return model;
    }
}