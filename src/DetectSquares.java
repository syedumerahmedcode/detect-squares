
import java.util.HashMap;
import java.util.Map;

public class DetectSquares {

    // Map to store frequency of points: map of x-corodinate to (map of y-coordinate to frequency)
    private Map<Integer, Map<Integer, Integer>> pointsCount;


    public DetectSquares() {
        pointsCount = new HashMap<>();
    }
    
    /**
     * Adds a new point(x,y) to the data structure
     * @param point
     */
    public void add(int[] point) {

        int x = point[0];
        int y = point[1];
        pointsCount.putIfAbsent(x, new HashMap<>());
        pointsCount.get(x).put(y, pointsCount.get(x).getOrDefault(y, 0) + 1);
    }
    
    /**
     * Count the number of ways to form axis-aligned squares with point[x1,y1]
     * @param point
     * @return
     */
    public int count(int[] point) {
        int x1 = point[0], y1 = point[1];
        int totalSquares = 0;

        // Check all coordinates that share the same x-coordinate with the query point
        if (!pointsCount.containsKey(x1)) {
            return 0;
        }

        // Iterate over all y-coordinates for the current x1
        for (Map.Entry<Integer, Integer> en : pointsCount.get(x1).entrySet()) {
            Integer y2 = en.getKey();
            Integer countY2 = en.getValue();

            // If another point has the same coordinates, ignore it
            if (y2 == y1) {
                continue;
            }

            // edgeLength
            int sideLength = Math.abs(y2 - y1);

            // check the two possible square points horizontally
            // (x1+sideLength, y1) and (x1+sideLength, y2)
            totalSquares += countSquares(x1, y1, x1 + sideLength, y1, y2, countY2);

            // check the two possible square points on the other side
            // (x1-sideLength, y1) and (x1-sideLength, y2)
            totalSquares += countSquares(x1, y1, x1 - sideLength, y1, y2, countY2);
        }
        return totalSquares;
    }
    
    
    private int countSquares(int x1, int y1, int x3, int y3, int y2, int countY2) {
        if (pointsCount.containsKey(x3)) {
            Map<Integer, Integer> x3Points = pointsCount.get(x3);
            return x3Points.getOrDefault(y1, 0) * x3Points.getOrDefault(y2, 0) * countY2;
        }
        return 0;
    }

}
