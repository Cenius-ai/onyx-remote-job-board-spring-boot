package com.onyx.specification;

import com.onyx.model.Job;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class JobSpecification {

    private JobSpecification() {}

    public static Specification<Job> withFilters(String search, String skill, Boolean remoteOnly) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (search != null && !search.isBlank()) {
                String pattern = "%" + search.trim().toLowerCase() + "%";
                Predicate titleMatch = cb.like(cb.lower(root.get("title")), pattern);
                Predicate companyMatch = cb.like(cb.lower(root.get("company")), pattern);
                predicates.add(cb.or(titleMatch, companyMatch));
            }

            if (skill != null && !skill.isBlank()) {
                String pattern = "%" + skill.trim().toLowerCase() + "%";
                predicates.add(cb.like(cb.lower(root.get("skills")), pattern));
            }

            if (remoteOnly != null && remoteOnly) {
                predicates.add(cb.isTrue(root.get("remote")));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }

    public static List<String> extractDistinctSkills(List<Job> jobs) {
        return jobs.stream()
                .flatMap(j -> List.of(j.getSkills().split("\\s*,\\s*")).stream())
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .distinct()
                .sorted(String::compareToIgnoreCase)
                .toList();
    }
}
