// Copyright (c) 2026 Anup Ranjan. Licensed under Apache 2.0 (https://www.apache.org/licenses/LICENSE-2.0)
package com.nexarank.client;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public class NexaRankEnrichedQuery {

    private String originalQuery;
    private String expandedQuery;
    private String engineType;
    private List<BoostInstruction> boosts;
    private List<PinInstruction> pins;
    private List<BuryInstruction> buries;
    private String redirectUrl;
    private Map<String, Object> engineDsl;
    private List<String> appliedRules;
    private List<String> synonyms;
    private int rulesApplied;
    private long processingMs;
    private List<String> personalizedBoostIds;
    private Integer maxPerBrand;
    private Integer maxPerCategory;
    private ExtractedFilters extractedFilters;

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record BoostInstruction(String field, String value, float factor) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record PinInstruction(String productId, int position) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record BuryInstruction(String field, String value, float factor) {}

    /**
     * NR-TBD: hard filters NexaRank's FILTER_EXTRACTION stage pulled out of the
     * query text ("boots under $100" -> ranges {price: max 100}). Field names are
     * the tenant's own engine fields from facet_config. searchText is the query
     * with the filter phrases removed, or null if nothing was removed.
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record ExtractedFilters(Map<String, Range> ranges, Map<String, String> terms, String searchText) {
        public boolean isEmpty() {
            return (ranges == null || ranges.isEmpty()) && (terms == null || terms.isEmpty());
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Range(Double min, Double max) {}

    public static NexaRankEnrichedQuery passthrough(String query) {
        NexaRankEnrichedQuery r = new NexaRankEnrichedQuery();
        r.setOriginalQuery(query);
        r.setExpandedQuery(query);
        r.setBoosts(List.of());
        r.setPins(List.of());
        r.setBuries(List.of());
        r.setAppliedRules(List.of());
        r.setSynonyms(List.of());
        return r;
    }

    public boolean hasRules() {
        return (appliedRules != null && !appliedRules.isEmpty())
            || rulesApplied > 0;
    }

    public int getAppliedRulesCount() {
        return appliedRules != null ? appliedRules.size() : rulesApplied;
    }

    public boolean hasBoosts() { return boosts != null && !boosts.isEmpty(); }
    public boolean hasPins()   { return pins != null && !pins.isEmpty(); }
    public boolean hasBuries() { return buries != null && !buries.isEmpty(); }
    public boolean isRedirect(){ return redirectUrl != null && !redirectUrl.isBlank(); }
    public boolean hasPersonalization() { return personalizedBoostIds != null && !personalizedBoostIds.isEmpty(); }
    public boolean hasDiversity() { return maxPerBrand != null || maxPerCategory != null; }
    public boolean hasExtractedFilters() { return extractedFilters != null && !extractedFilters.isEmpty(); }

    public String getOriginalQuery() { return originalQuery; }
    public void setOriginalQuery(String q) { this.originalQuery = q; }

    public String getExpandedQuery() { return expandedQuery; }
    public void setExpandedQuery(String q) { this.expandedQuery = q; }

    public String getEngineType() { return engineType; }
    public void setEngineType(String t) { this.engineType = t; }

    public List<BoostInstruction> getBoosts() { return boosts; }
    public void setBoosts(List<BoostInstruction> boosts) { this.boosts = boosts; }

    public List<PinInstruction> getPins() { return pins; }
    public void setPins(List<PinInstruction> pins) { this.pins = pins; }

    public List<BuryInstruction> getBuries() { return buries; }
    public void setBuries(List<BuryInstruction> buries) { this.buries = buries; }

    public String getRedirectUrl() { return redirectUrl; }
    public void setRedirectUrl(String url) { this.redirectUrl = url; }

    public Map<String, Object> getEngineDsl() { return engineDsl; }
    public void setEngineDsl(Map<String, Object> dsl) { this.engineDsl = dsl; }

    public List<String> getAppliedRules() { return appliedRules; }
    public void setAppliedRules(List<String> rules) { this.appliedRules = rules; }

    public List<String> getSynonyms() { return synonyms; }
    public void setSynonyms(List<String> synonyms) { this.synonyms = synonyms; }

    public int getRulesApplied() { return rulesApplied; }
    public void setRulesApplied(int rulesApplied) { this.rulesApplied = rulesApplied; }

    public long getProcessingMs() { return processingMs; }
    public void setProcessingMs(long ms) { this.processingMs = ms; }

    public List<String> getPersonalizedBoostIds() { return personalizedBoostIds; }
    public void setPersonalizedBoostIds(List<String> ids) { this.personalizedBoostIds = ids; }

    public Integer getMaxPerBrand() { return maxPerBrand; }
    public void setMaxPerBrand(Integer maxPerBrand) { this.maxPerBrand = maxPerBrand; }

    public Integer getMaxPerCategory() { return maxPerCategory; }
    public void setMaxPerCategory(Integer maxPerCategory) { this.maxPerCategory = maxPerCategory; }
    public ExtractedFilters getExtractedFilters() { return extractedFilters; }
    public void setExtractedFilters(ExtractedFilters extractedFilters) { this.extractedFilters = extractedFilters; }
}
