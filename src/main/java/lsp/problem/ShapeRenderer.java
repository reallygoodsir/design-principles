package lsp.problem;

class ShapeRenderer {
    void render(Shape shape) {
        // Render the shape

        if (shape instanceof Circle) {
            Circle circle = (Circle) shape;
            System.out.println(circle.radius);
        } else if (shape instanceof Square) {
            Square square = (Square) shape;
            System.out.println(square.side);
        }
    }
}
