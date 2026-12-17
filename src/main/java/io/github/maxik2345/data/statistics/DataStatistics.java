package io.github.maxik2345.data.statistics;

import io.github.maxik2345.data.model.DataRecord;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class DataStatistics {
    public Map<DataRecord, Integer> countOccurrences(List<DataRecord> records) {
        Map<DataRecord, Integer> counts = new HashMap<>();

        for (DataRecord record : records) {
            counts.merge(record, 1, Integer::sum);
        }

        return counts;
    }

    public Map<String, FloorCounts> countBuildingsByCity(Set<DataRecord> uniqueRecords) {
        Map<String, FloorCounts> countsByCity = new HashMap<>();

        for (DataRecord record : uniqueRecords) {
            countsByCity.compute(record.city(), (city, counts) ->
                    (counts == null ? FloorCounts.ZERO : counts).increment(record.floor()));
        }

        return countsByCity;
    }
}
