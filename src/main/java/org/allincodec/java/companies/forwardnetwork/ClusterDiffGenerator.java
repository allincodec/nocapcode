package org.allincodec.java.companies.forwardnetwork;

import java.util.*;
import java.util.stream.Collectors;



 public class ClusterDiffGenerator<T> {

     public record ClusterDiff<T>(String clusterId1, String clusterId2, Set<T> added, Set<T> deleted) {}

         public List<ClusterDiff<T>> generateClusterDiff(
            List<Set<T>> clusterGroup1,
            List<Set<T>> clusterGroup2
    ) {
        // how cluster group 1 cluster is mapped to cluster of cluster group2 nodes, when number of
        // nodes in cluster of group 1 has max common nodes with cluster in group 2
        Map<Set<T>, Set<T>> mapping = new HashMap<>();
        for(Set<T> cluster: clusterGroup1) {
            int maxNodes = 0;
            int clusterIndex = -1;
            for(Set<T> clusterOther: clusterGroup2) {
                Set<T> commonNodes = new HashSet<>(cluster);
                commonNodes.retainAll(clusterOther);
                if(maxNodes < commonNodes.size()) {
                    maxNodes = commonNodes.size();
                    clusterIndex = clusterGroup2.indexOf(clusterOther);
                }
            }
            mapping.put(cluster, clusterGroup2.get(clusterIndex));
        }

        // all mapping received here, find what cluster are added and removed
        // cluster -> entries not in clusterOther are removed
        // clusterOther -> entries not in cluster are added

        List<ClusterDiff<T>> clusterDiffs = new ArrayList<>();
        for(Map.Entry<Set<T>, Set<T>> entry: mapping.entrySet()) {
            Set<T> cluster = entry.getKey();
            Set<T> clusterOther = entry.getValue();

            Set<T> deleted = cluster.stream().filter(c -> !clusterOther.contains(c)).collect(Collectors.toSet());
            Set<T> added = clusterOther.stream().filter(c -> !cluster.contains(c)).collect(Collectors.toSet());

            ClusterDiff<T> cluserDiff = new ClusterDiff<>(cluster.toString(), clusterOther.toString(), added, deleted);
            clusterDiffs.add(cluserDiff);
        }

        // sort
        return clusterDiffs.stream().sorted(Comparator
                .comparing((ClusterDiff<T> cd) -> cd.added().size() + cd.deleted().size()).reversed()
                .thenComparing((ClusterDiff<T> cd) -> cd.deleted.size()).reversed()
                .thenComparing((ClusterDiff<T> cd) -> cd.added().size()).reversed()
                .thenComparing(ClusterDiff::clusterId1)
        ).toList();
    }

     public static void main(String[] args) {
         List<Set<Character>> cg1 = List.of(Set.of('A','B','C'), Set.of('D','E','F'),Set.of('G','H'));
         List<Set<Character>> cg2 = List.of(Set.of('G'), Set.of('A','B'),Set.of('D','E','C'));

         ClusterDiffGenerator<Character> cdg = new ClusterDiffGenerator<>();
         List<ClusterDiff<Character>> clusterDiffs = cdg.generateClusterDiff(cg1, cg2);
         System.out.println(clusterDiffs);
     }
}
