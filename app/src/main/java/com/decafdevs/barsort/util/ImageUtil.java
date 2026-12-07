package com.decafdevs.barsort.util;

import android.content.Context;
import android.net.Uri;
import android.widget.ImageView;

import com.decafdevs.barsort.R;

import java.io.File;
import java.util.UUID;

public class ImageUtil {
    private final static String IMAGE_DIRECTORY = "item_images";
    private final static String IMAGE_FILE_PREFIX = "item_image_";
    private final static String IMAGE_FILE_EXTENSION = ".jpg";

    // Receive a File object containing the directory where item images are stored
    public static File getImagesDirectory(Context context) {
        File imagesDirectory = new File(context.getFilesDir(), IMAGE_DIRECTORY);
        // If the directory doesn't exist, create it
        if (!imagesDirectory.exists())
            imagesDirectory.mkdirs();

        return imagesDirectory;
    }

    // Creates a unique destination File for the image to be stored
    public static File createImageFile(Context context) {
        // Give the image a unique ID
        String imageFileName = IMAGE_FILE_PREFIX +
                UUID.randomUUID().toString() + IMAGE_FILE_EXTENSION;
        return new File(getImagesDirectory(context), imageFileName);
    }

    // Loads the specified image into an ImageView
    public static void loadImage(String imagePath, ImageView imageView) {
        // If an inventory item has an associated image, load it
        if (imagePath != null && !imagePath.isEmpty()) {
            File imageFile = new File(imagePath);
            if (imageFile.exists()) {
                imageView.setImageURI(Uri.fromFile(imageFile));
                return;
            }
        }
        // Otherwise, set the default image
        imageView.setImageResource(R.drawable.ic_item_image_default);
    }

    // Deletes the image
    public static void deleteImage(String imagePath) {
        if (imagePath != null && !imagePath.isEmpty()) {
            File imageFile = new File(imagePath);
            if (imageFile.exists())
                imageFile.delete();
        }
    }
}
