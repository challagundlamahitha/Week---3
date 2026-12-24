
class JumpGame3 {
    public boolean canReach(int[] arr, int start) {

        // Base condition: check array boundaries
        if (start < 0 || start >= arr.length) {
            return false;
        }

        // If already visited, avoid infinite recursion
        if (arr[start] == -1) {
            return false;
        }

        // If value is 0, return true
        if (arr[start] == 0) {
            return true;
        }

        // Mark the index as visited
        int jump = arr[start];
        arr[start] = -1;

        // Check both possible jumps
        return canReach(arr, start + jump) ||
               canReach(arr, start - jump);
    }
}
