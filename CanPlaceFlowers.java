public class CanPlaceFlowers {

    // The input bed has no adjacent flowers.
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        boolean previousOccupied = false;
        for (int i = 0; i < flowerbed.length && n > 0; i++) {
            boolean occupied = flowerbed[i] == 1;
            boolean nextOccupied = i + 1 < flowerbed.length && flowerbed[i + 1] == 1;
            if (!previousOccupied && !occupied && !nextOccupied) {
                occupied = true;
                n--;
            }
            previousOccupied = occupied;
        }
        return n == 0;
    }
}

// Time Complexity: O(n), where n is the bed length
// Space Complexity: O(1)
