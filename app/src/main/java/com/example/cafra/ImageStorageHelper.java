package com.example.cafra;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class ImageStorageHelper {

    public static String saveImage(Context context, Bitmap bitmap, String fileName) {

        File directory = context.getFilesDir();

        File imageFile = new File(directory, fileName);

        try {

            FileOutputStream fos = new FileOutputStream(imageFile);

            bitmap.compress(Bitmap.CompressFormat.PNG,100,fos);

            fos.flush();
            fos.close();

            return imageFile.getAbsolutePath();

        } catch (IOException e) {

            e.printStackTrace();

        }

        return null;

    }

    public static Bitmap loadImage(String path){

        return BitmapFactory.decodeFile(path);

    }

}