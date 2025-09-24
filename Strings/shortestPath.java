public class shortestPath {

    public static float getshortestPath(String path) {
        int x = 0, y = 0;
        for (int i = 0; i < path.length(); i++) {
            char dir = path.charAt(i);
            //South
            if (dir == 'S') {
                y--;
            }
            // North
            else if (dir == 'N') {
                y++;
            }
            // West
            else if (dir == 'W') {
                x--;
            }
            // East
            else {
                x++;
            }
        }
        return (float) Math.sqrt(x * x + y * y);
    }
    public static void main(String[] args) {
        String path = "WNEENESENNN";
        path.toUpperCase();

        System.out.println(getshortestPath(path));
    }
}