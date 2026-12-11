public class LineShift {

    public static void shiftStartBy10(Line<? extends Point> line) {
        if (line == null) {
            return;
        }
        shiftStartBy10Helper(line);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Point> void shiftStartBy10Helper(Line<T> line) {
        T start = line.getStart();
        int x = start.getX();
        int newX = x >= 0 ? x + 10 : x - 10;

        T updatedStart = (T) start.clone();
        updatedStart.setX(newX);
        line.setStart(updatedStart);
    }
}