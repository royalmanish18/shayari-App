package com.example.signuplogin;

import android.Manifest;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PhotoFragment extends Fragment {

    private static final int PERMISSION_REQUEST_CODE = 100;

    private final int[] photoResIds = {
            R.drawable.four, R.drawable.five, R.drawable.eight, R.drawable.nine,
            R.drawable.ten, R.drawable.fourteen, R.drawable.fifteen, R.drawable.sixteen,
            R.drawable.seventeen, R.drawable.eighteen, R.drawable.nineteen,
            R.drawable.twenty, R.drawable.twentyone, R.drawable.twentytwo,
            R.drawable.twentythree, R.drawable.twentyfive, R.drawable.twentysix,
            R.drawable.twentynine, R.drawable.thirtyone, R.drawable.thirtytwo,
            R.drawable.thirtythree, R.drawable.thirtyfour, R.drawable.thirtyfive,
            R.drawable.thirtysix, R.drawable.thirtyseven, R.drawable.forty,
            R.drawable.fortyone, R.drawable.fortytwo, R.drawable.fortythree,
            R.drawable.fortyfour, R.drawable.fortyfive, R.drawable.fortysix,
            R.drawable.fortyseven, R.drawable.fortyeight, R.drawable.fortynine,
            R.drawable.fifty, R.drawable.fiftyone, R.drawable.fiftytwo,
            R.drawable.fiftythree, R.drawable.fiftyfour, R.drawable.fiftyfive,
            R.drawable.fiftysix, R.drawable.fiftyseven, R.drawable.fiftyeight,
            R.drawable.fiftynine, R.drawable.sixty, R.drawable.sixtyone,
            R.drawable.sixtytwo, R.drawable.sixtythree, R.drawable.sixtyfour,
            R.drawable.sixtyfive, R.drawable.sixtysix, R.drawable.sixtyseven,
            R.drawable.sixtyeight, R.drawable.sixtynine, R.drawable.seventy,
            R.drawable.seventyone, R.drawable.seventytwo, R.drawable.seventythree,
            R.drawable.seventyfour, R.drawable.seventyfive, R.drawable.seventysix,
            R.drawable.seventyseven, R.drawable.seventyeight, R.drawable.seventynine,
            R.drawable.eighty, R.drawable.eightyone, R.drawable.eightytwo,
            R.drawable.eightythree, R.drawable.eightyfour, R.drawable.eightyfive,
            R.drawable.eightysix, R.drawable.eightyseven, R.drawable.eightyeight,
            R.drawable.eightynine, R.drawable.ninety, R.drawable.ninetyone,
            R.drawable.ninetytwo, R.drawable.ninetythree, R.drawable.ninetyfour,
            R.drawable.ninetyfive, R.drawable.ninetysix, R.drawable.ninetyseven,
            R.drawable.ninetyeight, R.drawable.ninetynine, R.drawable.hundred
    };

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_photo, container, false);
        LinearLayout photoContainer = view.findViewById(R.id.photoContainer);

        List<Integer> shuffledPhotos = new ArrayList<>();
        for (int id : photoResIds) shuffledPhotos.add(id);
        Collections.shuffle(shuffledPhotos);

        for (int resId : shuffledPhotos) {
            View itemView = inflater.inflate(R.layout.photo_item, photoContainer, false);
            ImageView imageView = itemView.findViewById(R.id.imageView);
            Button shareBtn = itemView.findViewById(R.id.shareBtn);
            Button saveBtn = itemView.findViewById(R.id.saveBtn);

            imageView.setImageResource(resId);

            shareBtn.setOnClickListener(v -> sharePhoto(resId));

            saveBtn.setOnClickListener(v -> {
                if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
                    if (ContextCompat.checkSelfPermission(requireContext(),
                            Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                        requestPermissions(new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, PERMISSION_REQUEST_CODE);
                    } else {
                        savePhotoToGallery(resId);
                    }
                } else {
                    savePhotoToGallery(resId);
                }
            });

            photoContainer.addView(itemView);
        }

        return view;
    }

    // Save photo
    private void savePhotoToGallery(int resId) {
        try {
            Bitmap bitmap = BitmapFactory.decodeResource(getResources(), resId);
            String fileName = "photo_" + System.currentTimeMillis() + ".jpg";

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                ContentResolver resolver = requireContext().getContentResolver();
                ContentValues values = new ContentValues();
                values.put(MediaStore.Images.Media.DISPLAY_NAME, fileName);
                values.put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg");
                values.put(MediaStore.Images.Media.RELATIVE_PATH, Environment.DIRECTORY_PICTURES + "/Shayari App");

                Uri uri = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
                if (uri != null) {
                    try (OutputStream outputStream = resolver.openOutputStream(uri)) {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStream);
                    }
                    Toast.makeText(requireContext(), "✅ Saved to Shayari App folder", Toast.LENGTH_SHORT).show();
                }
            } else {
                File dir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Shayari App");
                if (!dir.exists()) dir.mkdirs();
                File file = new File(dir, fileName);
                try (FileOutputStream fos = new FileOutputStream(file)) {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fos);
                }
                requireContext().sendBroadcast(new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE, Uri.fromFile(file)));
                Toast.makeText(requireContext(), "✅ Saved to Gallery", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(requireContext(), "❌ Error saving photo", Toast.LENGTH_SHORT).show();
        }
    }

    // ✅ Fixed sharePhoto method (fully working)
    private void sharePhoto(int resId) {
        try {
            Bitmap bitmap = BitmapFactory.decodeResource(getResources(), resId);

            File cacheDir = new File(requireContext().getCacheDir(), "shared_images");
            if (!cacheDir.exists()) cacheDir.mkdirs();

            File file = new File(cacheDir, "photo_" + System.currentTimeMillis() + ".jpg");
            FileOutputStream fos = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fos);
            fos.flush();
            fos.close();

            Uri uri = FileProvider.getUriForFile(
                    requireContext(),
                    requireContext().getPackageName() + ".fileprovider",  // 🔥 must be .fileprovider
                    file
            );

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("image/jpeg");
            shareIntent.putExtra(Intent.EXTRA_STREAM, uri);
            shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

            startActivity(Intent.createChooser(shareIntent, "Share via"));
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(requireContext(), "❌ Error sharing image", Toast.LENGTH_SHORT).show();
        }
    }
}
