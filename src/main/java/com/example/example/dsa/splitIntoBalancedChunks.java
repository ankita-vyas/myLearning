package com.example.example.dsa;

import java.util.ArrayList;
import java.util.List;
class ChunkSplitter {
    public static void main(String[] args) {
        int totalRecords = 401;
        int chunkSize = 200;
        List<Integer> records = new ArrayList<>();
        for (int i = 1; i <= totalRecords; i++) {
            records.add(i);
        }
        List<List<Integer>> chunks = splitIntoBalancedChunks(records, chunkSize);
        // Print chunk sizes
        for (int i = 0; i < chunks.size(); i++) {
            System.out.println("Chunk " + (i + 1) + " size: " + chunks.get(i).size());
        }
    }
    public static <T> List<List<T>> splitIntoBalancedChunks(List<T> list, int maxChunkSize) {
        List<List<T>> result = new ArrayList<>();
        int totalSize = list.size();
        int fullChunks = totalSize / maxChunkSize;
        int remainder = totalSize % maxChunkSize;
        int numChunks = fullChunks + (remainder > 0 ? 1 : 0);
        int baseChunkSize = totalSize / numChunks;
        int extra = totalSize % numChunks;
        int start = 0;
        for (int i = 0; i < numChunks; i++) {
            int currentChunkSize = baseChunkSize + (i < extra ? 1 : 0);
            int end = start + currentChunkSize;
            result.add(new ArrayList<>(list.subList(start, end)));
            start = end;
        }
        return result;
    }
}