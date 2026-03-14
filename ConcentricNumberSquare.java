public class ConcentricNumberSquare {

    public static void main(String[] args) {

        // Maximum number in the pattern (outermost layer value)
        int n = 4;

        // The pattern forms a square of size (2*n - 1)
        // For n = 4, the matrix size becomes 7 × 7
        int size = 2 * n - 1;

        // Outer loop iterates through each row of the square
        for (int i = 0; i < size; i++) {

            // Inner loop iterates through each column of the square
            for (int j = 0; j < size; j++) {

                // Calculate the distance of the current cell from each edge
                int top = i;                // Distance from the top edge
                int left = j;               // Distance from the left edge
                int bottom = size - 1 - i;  // Distance from the bottom edge
                int right = size - 1 - j;   // Distance from the right edge

                // The minimum distance determines the "layer" of the square
                // Outer layer -> 4, next layer -> 3, then 2, then center -> 1
                int minDistance = Math.min(Math.min(top, bottom), Math.min(left, right));

                // Subtract the layer distance from n to get the correct number
                int value = n - minDistance;

                // Print the value for the current cell
                System.out.print(value + " ");
            }

            // Move to the next row after finishing the current row
            System.out.println();
        }
    }
}