package com.example.signuplogin;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class HomeFragment extends Fragment {

    private int[] cardIds = {R.id.shayariCard, R.id.shayariCard1, R.id.shayariCard2, R.id.shayariCard3, R.id.shayariCard4,R.id.shayariCard5};
    private int[] titleIds = {R.id.shayariTitle, R.id.shayariTitle1, R.id.shayariTitle2, R.id.shayariTitle3, R.id.shayariTitle4,R.id.shayariTitle5};
    private int[] textIds = {R.id.shayariText, R.id.shayariText1, R.id.shayariText2, R.id.shayariText3, R.id.shayariText4,R.id.shayariText5};
    private int[] copyBtnIds = {R.id.btnCopy, R.id.btnCopy1, R.id.btnCopy2, R.id.btnCopy3, R.id.btnCopy4,R.id.btnCopy5};
    private int[] saveBtnIds = {R.id.btnSaved, R.id.btnSaved1, R.id.btnSaved2, R.id.btnSaved3, R.id.btnSaved4,R.id.btnSaved5};
    private int[] shareBtnIds = {R.id.btnShare, R.id.btnShare1, R.id.btnShare2, R.id.btnShare3, R.id.btnShare4,R.id.btnShare5};

    private ScrollView scrollView;
    private ImageButton btnScrollTop;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        scrollView = view.findViewById(R.id.scrollView); // Make sure your root ScrollView has this ID
        btnScrollTop = view.findViewById(R.id.btnScrollTop); // Add an ImageButton in your layout for "up"

        btnScrollTop.setVisibility(View.GONE); // initially hidden

        // Show button when scrolled down
        scrollView.getViewTreeObserver().addOnScrollChangedListener(() -> {
            if (scrollView.getScrollY() > 500) { // Show after scrolling 500px
                btnScrollTop.setVisibility(View.VISIBLE);
            } else {
                btnScrollTop.setVisibility(View.GONE);
            }
        });

        btnScrollTop.setOnClickListener(v -> scrollView.smoothScrollTo(0, 0)); // Scroll to top

        for (int i = 0; i < cardIds.length; i++) {
            LinearLayout card = view.findViewById(cardIds[i]);
            TextView title = view.findViewById(titleIds[i]);
            TextView text = view.findViewById(textIds[i]);
            ImageButton copyBtn = view.findViewById(copyBtnIds[i]);
            ImageButton saveBtn = view.findViewById(saveBtnIds[i]);
            ImageButton shareBtn = view.findViewById(shareBtnIds[i]);

            copyBtn.setOnClickListener(v -> copyShayari(title, text));
            saveBtn.setOnClickListener(v -> saveShayariToGallery(card));
            shareBtn.setOnClickListener(v -> shareShayari(card));
        }

        return view;
    }

    private void copyShayari(TextView title, TextView text) {
        String full = title.getText().toString() + "\n" + text.getText().toString();
        ClipboardManager clipboard = (ClipboardManager) requireActivity().getSystemService(Context.CLIPBOARD_SERVICE);
        clipboard.setPrimaryClip(ClipData.newPlainText("Shayari", full));
        Toast.makeText(requireContext(), "Shayari copied!", Toast.LENGTH_SHORT).show();
    }

    private Bitmap getBitmapFromView(View view) {
        Bitmap bitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        view.draw(canvas);
        return bitmap;
    }

    private void saveShayariToGallery(View view) {
        Bitmap bitmap = getBitmapFromView(view);
        String filename = "Shayari_" + System.currentTimeMillis() + ".png";
        try (OutputStream fos = createOutputStream(filename)) {
            if (fos != null) {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);
                Toast.makeText(requireContext(), "Saved to Gallery!", Toast.LENGTH_SHORT).show();
            }
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(requireContext(), "Failed to save!", Toast.LENGTH_SHORT).show();
        }
    }

    private OutputStream createOutputStream(String filename) throws IOException {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            ContentValues values = new ContentValues();
            values.put(android.provider.MediaStore.MediaColumns.DISPLAY_NAME, filename);
            values.put(android.provider.MediaStore.MediaColumns.MIME_TYPE, "image/png");
            values.put(android.provider.MediaStore.MediaColumns.RELATIVE_PATH, "DCIM/ShayariApp");
            Uri uri = requireActivity().getContentResolver().insert(android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
            return uri != null ? requireActivity().getContentResolver().openOutputStream(uri) : null;
        } else {
            File dir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM), "ShayariApp");
            if (!dir.exists()) dir.mkdirs();
            File image = new File(dir, filename);
            requireActivity().sendBroadcast(new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE, Uri.fromFile(image)));
            return new FileOutputStream(image);
        }
    }

    private void shareShayari(View view) {
        Bitmap bitmap = getBitmapFromView(view);
        try {
            File cachePath = new File(requireActivity().getCacheDir(), "images");
            cachePath.mkdirs();
            File file = new File(cachePath, "shared_shayari_" + System.currentTimeMillis() + ".png");
            FileOutputStream stream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream);
            stream.flush();
            stream.close();

            Uri contentUri = FileProvider.getUriForFile(requireActivity(), requireActivity().getPackageName() + ".provider", file);
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("image/png");
            shareIntent.putExtra(Intent.EXTRA_STREAM, contentUri);
            shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            startActivity(Intent.createChooser(shareIntent, "Share Shayari via"));
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(requireContext(), "Failed to share!", Toast.LENGTH_SHORT).show();
        }
    }
}
