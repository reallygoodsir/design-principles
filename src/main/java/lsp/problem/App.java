package lsp.problem;

public class App {
    public static void main(String[] args) {
        Circle circle = new Circle();
        circle.radius = 5;

        Square square = new Square();
        square.side = 3;

        Rectangle rectangle = new Rectangle();

        ShapeRenderer shapeRenderer = new ShapeRenderer();
        shapeRenderer.render(circle);
        shapeRenderer.render(square);

        shapeRenderer.render(rectangle);
    }
}
