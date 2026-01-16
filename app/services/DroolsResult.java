package services;

import facts.PhysiologicalPattern;
import facts.RiskAssessment;
import facts.SymptomPattern;

import java.util.List;

public class DroolsResult {

    private final List<RiskAssessment> riskAssessments;
    private final List<SymptomPattern> symptomPatterns;
    private final List<PhysiologicalPattern> physiologicalPatterns;

    public DroolsResult(List<RiskAssessment> ra, List<SymptomPattern> sp, List<PhysiologicalPattern> pp) {
        this.riskAssessments = ra;
        this.symptomPatterns = sp;
        this.physiologicalPatterns = pp;
    }

    public List<RiskAssessment> getRiskAssessments() { return riskAssessments; }
    public List<SymptomPattern> getSymptomPatterns() { return symptomPatterns; }
    public List<PhysiologicalPattern> getPhysiologicalPatterns() { return physiologicalPatterns; }
}
