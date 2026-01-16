package services;

import facts.PhysiologicalPattern;
import facts.RiskAssessment;
import facts.SymptomPattern;
import model.Patient;
import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;

import javax.inject.Singleton;
import java.util.ArrayList;
import java.util.List;

@Singleton
public class DroolsService {

    private final KieContainer kieContainer =
            KieServices.Factory.get().getKieClasspathContainer();

    public DroolsResult evaluate(Patient patient) {
        KieSession session = kieContainer.newKieSession("pulmonaryKS");
        try {
            // INPUT facts (tus reglas usan estos)
            session.insert(patient.getRiskFactor());
            session.insert(patient.getSymptom());
            session.insert(patient.getPhysiology());

            session.fireAllRules();

            // OUTPUT facts (tus reglas insertan estos)
            List<RiskAssessment> ra = new ArrayList<>();
            List<SymptomPattern> sp = new ArrayList<>();
            List<PhysiologicalPattern> pp = new ArrayList<>();

            for (Object o : session.getObjects()) {
                if (o instanceof RiskAssessment) ra.add((RiskAssessment) o);
                else if (o instanceof SymptomPattern) sp.add((SymptomPattern) o);
                else if (o instanceof PhysiologicalPattern) pp.add((PhysiologicalPattern) o);
            }

            return new DroolsResult(ra, sp, pp);
        } finally {
            session.dispose();
        }
    }
}
