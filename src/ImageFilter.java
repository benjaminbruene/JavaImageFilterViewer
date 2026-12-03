import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class ImageFilter {
    //Main Method to implement filters
    public static void main(String[] args){
        System.out.println("Java Image Viewer Filter");

        String inputFileName = "original.jpg";

        try{
            //Load the Image
            System.out.println("Loading image" + inputFileName);
            BufferedImage originalImage = ImageIO.read(new File(inputFileName));

            //Check if Image is valid
            if (originalImage == null){
                System.out.println("The image could not be loaded.");
                return;
            }

            //Report the image successfully loaded
            System.out.println("Image loaded successfully.");
            System.out.println();

            //Run the Grayscale Filter
            System.out.println("Running the Grayscale filter.");
            BufferedImage grayscaleImage = createGrayScaleImage(originalImage);
            saveImage(grayscaleImage, "grayscale.png");

            //Run the Inverted Filter
            System.out.println("Running the inverted filter.");
            BufferedImage invertedImage = createInvertedImage(originalImage);
            saveImage(invertedImage, "inverted.png");

            //Run the Brightened Filter
            System.out.println("Running the Brightened Filter");
            BufferedImage brightenedImage = createBrightenedImage(originalImage, 50);
            saveImage(brightenedImage, "brightened.png");

            //Run the Darkened Filter
            System.out.println("Running the Darkened Filter");
            BufferedImage darkenedImage = createDarkenedImage(originalImage, 100);
            saveImage(darkenedImage, "darkened.png");

        }catch (IOException e){
            System.out.println("File Error" + e.getMessage());
        }
    }

    //Method for Grayscale Filter
    public static BufferedImage createGrayScaleImage(BufferedImage originalImage){
        int width = originalImage.getWidth();
        int height = originalImage.getHeight();

        //Create a new Buffered Image
        BufferedImage newImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        //Iterate over all pixels and change them
        for (int y = 0; y < height; y++){
            for (int x = 0; x < width; x++){
                Color originalColor = new Color(originalImage.getRGB(x, y));

                //Break the Colors down to RGB
                int red = originalColor.getRed();
                int green = originalColor.getGreen();
                int blue = originalColor.getBlue();

                //Get the average
                int average = (red + green + blue ) / 3;
                //Paint the pixel with the new color
                Color grayscaleColor = new Color(average, average, average);
                newImage.setRGB(x, y, grayscaleColor.getRGB());
            }
        }
        //Return the image
        return newImage;
    }

    //Method for Inverted Filter
    public static BufferedImage createInvertedImage(BufferedImage originalImage){
        //Get the width and height
        int width = originalImage.getWidth();
        int height = originalImage.getHeight();

        //Create a new buffered image
        BufferedImage newImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);

        //Iterate over every pixel
        for(int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {

                //Get the color of the current pixel
                Color originalColor = new Color(originalImage.getRGB(x, y));
                //Invert each color
                int red = 255 - originalColor.getRed();
                int green = 255 - originalColor.getGreen();
                int blue = 255 - originalColor.getBlue();
                //Paint the pixel on the new image
                Color invertedColor = new Color(red, green, blue);
                newImage.setRGB(x, y, invertedColor.getRGB());
            }
        }

        //Return the new image
        return newImage;

    }

    //Method for Brightened Filter
    public static BufferedImage createBrightenedImage(BufferedImage originalImage, int amount){
        //Get the dimensions
        int width = originalImage.getWidth();
        int height = originalImage.getHeight();

        //Create a new image
        BufferedImage newImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);

        //Iterate over all pixels
        for (int y = 0; y < height; y++){
            for (int x = 0; x < width; x++){
                //Look up the color value of the original pixel
                Color originalColor = new Color(originalImage.getRGB(x, y));

                //Brighten each value
                int red = keepInRange(originalColor.getRed() + amount);
                int green = keepInRange(originalColor.getGreen() + amount);
                int blue = keepInRange(originalColor.getBlue() + amount);

                //Paint the new color in the new image
                Color brightenedColor = new Color(red, green, blue);
                newImage.setRGB(x, y, brightenedColor.getRGB());
            }
        }

        //Return the new image
        return newImage;
    }

    //Method to Darken the Image
    public static BufferedImage createDarkenedImage(BufferedImage originalImage, int amount){
        //Get the dimensions
        int width = originalImage.getWidth();
        int height = originalImage.getHeight();

        //Create a new image
        BufferedImage newImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);

        //Iterate over every pixel
        for (int y = 0; y < height; y++){
            for (int x = 0; x < width; x++){
                //Get the original color
                Color originalColor = new Color(originalImage.getRGB(x, y));

                //Darken every value
                int red = keepInRange(originalColor.getRed() - amount);
                int green = keepInRange(originalColor.getGreen() - amount);
                int blue = keepInRange(originalColor.getBlue() - amount);

                //Paint the new color on the x,y pixel
                Color darkenedColor = new Color(red, green, blue);
                newImage.setRGB(x, y, darkenedColor.getRGB());
            }
        }

        //Return the new Image
        return newImage;
    }


    //Helper Method to Save an Image
    public static void saveImage(BufferedImage image, String fileName)throws IOException{
        //Create the file
        File outputFile = new File(fileName);
        //Write to the file
        ImageIO.write(image, "png", outputFile);
        //Confirm for the user
        System.out.println("Saved" + fileName);
        System.out.println();
    }

    //Helper Method to keep RGB Values in Range
    public static int keepInRange(int value){
        if (value < 0)
            return 0;
        else if (value > 255)
            return 255;
        else
            return value;
    }
}
