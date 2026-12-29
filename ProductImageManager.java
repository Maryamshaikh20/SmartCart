
package com.smartcart;

import java.net.URL;

import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.control.Label;

public class ProductImageManager {

    private static final String IMAGE_FOLDER = "/images/";

    // Load product image
    public static Image loadImage(String fileName) {

        if (fileName == null || fileName.isBlank()) {
            return null;
        }

        String imagePath = IMAGE_FOLDER + fileName.trim();

        URL imageUrl =
                ProductImageManager.class.getResource(imagePath);

        if (imageUrl == null) {
            return null;
        }

        try {

            Image image = new Image(
                    imageUrl.toExternalForm(),
                    false
            );

            if (image.isError()) {
                return null;
            }

            return image;

        } catch (Exception e) {

            System.out.println(
                    "Image loading error: " + e.getMessage()
            );

            return null;
        }
    }

    // Create ImageView for product cards
    public static ImageView createImageView(
            String fileName,
            double width,
            double height) {

        if (width <= 0 || height <= 0) {
            return null;
        }

        Image image = loadImage(fileName);

        if (image == null) {
            return null;
        }

        ImageView imageView = new ImageView(image);

        imageView.setFitWidth(width);
        imageView.setFitHeight(height);
        imageView.setPreserveRatio(true);
        imageView.setSmooth(true);

        return imageView;
    }

    // Create product image with emoji fallback
    public static StackPane createProductImage(
            String fileName,
            String emoji,
            double width,
            double height) {

        StackPane container = new StackPane();

        container.setPrefSize(width, height);
        container.setMinSize(width, height);
        container.setMaxSize(width, height);
        container.setAlignment(Pos.CENTER);

        container.setStyle(
                "-fx-background-color: #D9C8F5;" +
                "-fx-background-radius: 12;"
        );

        javafx.scene.shape.Rectangle clip = new javafx.scene.shape.Rectangle(width, height);
        clip.setArcWidth(24);
        clip.setArcHeight(24);
        container.setClip(clip);

        ImageView imageView =
                createImageView(fileName, width, height);

        if (imageView != null) {

            Image img = imageView.getImage();
            double scale = Math.min(img.getWidth() / width, img.getHeight() / height);
            imageView.setViewport(new javafx.geometry.Rectangle2D(
                    (img.getWidth() - width * scale) / 2, (img.getHeight() - height * scale) / 2,
                    width * scale, height * scale));
            container.getChildren().add(imageView);

        } else {

            Label fallback = new Label(
                    emoji == null || emoji.isBlank()
                            ? "📦"
                            : emoji
            );

            fallback.setStyle("-fx-font-size: 42px;");

            container.getChildren().add(fallback);
        }

        return container;
    }
}
