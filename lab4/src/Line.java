import java.util.Objects;

public class Line<T extends Point> implements Cloneable {
    private T start;
    private T end;

    public Line(T start, T end) {
        this.start = copyPoint(start);
        this.end = copyPoint(end);
    }

    @SuppressWarnings("unchecked")
    private T copyPoint(T point) {
        Objects.requireNonNull(point, "Точка не должна быть null");
        return (T) point.clone();
    }

    public T getStart() {
        return copyPoint(start);
    }
    public T getEnd() {
        return copyPoint(end);
    }

    public void setStart(T start) {
        this.start = copyPoint(start);
    }
    public void setEnd(T end) {
        this.end = copyPoint(end);
    }

    public double distance() {
        double dx = end.getX() - start.getX();
        double dy = end.getY() - start.getY();
        return Math.hypot(dx, dy);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Line<?> other)) return false;
        return Objects.equals(start, other.start) && Objects.equals(end, other.end);
    }

    @Override
    public int hashCode() {
        return Objects.hash(start, end);
    }

    @Override
    public String toString() {
        return "Линия от " + start + " до " + end;
    }

    @Override
    @SuppressWarnings("unchecked")
    public Line<T> clone() {
        try {
            Line<T> cloned = (Line<T>) super.clone();
            cloned.start = copyPoint(this.start);
            cloned.end = copyPoint(this.end);
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Клонирование не поддерживается", e);
        }
    }
}