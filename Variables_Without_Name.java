void main() {
    var _ = 42; // Variable sans nom

    var list = IntStream.range(0, 10).toArray();
    for (var _ : list) {
        IO.println("Hello, World!");
    }
}
