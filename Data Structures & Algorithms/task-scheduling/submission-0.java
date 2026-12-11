class Solution {
    public int leastInterval(char[] tasks, int n) {

        int[] freq = new int[26];

        for (char task : tasks) {
            freq[task - 'A']++;
        }

        int maxFreq = 0;

        for (int count : freq) {
            maxFreq = Math.max(maxFreq, count);
        }

        int maxCount = 0;

        for (int count : freq) {
            if (count == maxFreq)
                maxCount++;
        }

        int parts = maxFreq - 1;

        int emptySlots = parts * (n - (maxCount - 1));

        int availableTasks = tasks.length - maxFreq * maxCount;

        int idle = Math.max(0, emptySlots - availableTasks);

        return tasks.length + idle;
    }
}