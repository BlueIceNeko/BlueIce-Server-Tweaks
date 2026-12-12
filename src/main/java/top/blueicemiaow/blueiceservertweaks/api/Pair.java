package top.blueicemiaow.blueiceservertweaks.api;

public record Pair<L, R>(L left, R right) {
    public static <L, R> Pair<L, R> of(L left, R right) {
        return new Pair<>(left, right);
    }

    public static <L, R> Pair<L, R> ofLeft(L left) {
        return of(left, null);
    }

    public static <L, R> Pair<L, R> ofRight(R right) {
        return of(null, right);
    }

    public Pair<L, R> withLeft(L left) {
        return of(left, this.right);
    }

    public Pair<L, R> witRight(R right) {
        return of(this.left, right);
    }

    public Pair<R, L> swap() {
        return of(this.right, this.left);
    }

    public L leftOrDefault(L left) {
        return this.left == null ? left : this.left;
    }

    public R rightOrDefault(R right) {
        return this.right == null ? right : this.right;
    }

    public boolean hasLeft() {
        return this.left != null;
    }

    public boolean hasRight() {
        return this.right != null;
    }
}
