# Java Image Filter Viewer

## Description

Java Image Filter Viewer is a Java console application that demonstrates basic image manipulation using Java's built-in image and graphics tools. The program loads an original image, modifies individual RGB pixel values, and saves four filtered versions as separate image files.

## Original Image

The original image is stored in the project directory as `original.jpg`.

## Filters

- **Grayscale:** Converts pixels to shades of gray.
- **Inverted:** Reverses the RGB color values.
- **Brightened:** Increases RGB values to make the image brighter.
- **Darkened:** Decreases RGB values to make the image darker.

## Java Concepts Demonstrated

- BufferedImage
- ImageIO
- File
- Color
- Nested loops
- Methods
- Exception handling
- RGB value manipulation

## Running the Program

1. Clone or download this repository.
2. Open the project in IntelliJ IDEA.
3. Ensure the Java JDK is installed and configured.
4. Make sure `original.jpg` is located in the project root directory.
5. Open `src/ImageFilter.java`.
6. Run the main method.
7. View the generated images in the project directory.

## Program Output

![Console Output](screenshots/Output1.png)

## Image Results

### Original Image

![Original](original.jpg)

### Grayscale

![Grayscale](grayscale.png)

### Inverted

![Inverted](inverted.png)

### Brightened

![Brightened](brightened.png)

### Darkened

![Darkened](darkened.png)