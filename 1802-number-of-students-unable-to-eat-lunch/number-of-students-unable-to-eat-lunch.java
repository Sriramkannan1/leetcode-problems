class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int san = 0;
        while (san < sandwiches.length) {
            boolean ate = false;
            for (int i = 0; i < students.length && san < sandwiches.length; i++) {
                if (students[i] == sandwiches[san]) {
                    students[i] = -1;
                    san++;
                    ate = true;
                }
            }
            if (!ate) {
                break;
            }
        }
        return sandwiches.length - san;
    }
}
