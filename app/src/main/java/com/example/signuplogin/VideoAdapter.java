package com.example.signuplogin;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.VideoView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;

public class VideoAdapter extends RecyclerView.Adapter<VideoAdapter.VideoViewHolder> {

    private final Context context;
    private final List<Integer> videoResIds;
    private int currentPlayingPosition = -1;

    public VideoAdapter(Context context, List<Integer> videoResIds) {
        this.context = context;
        this.videoResIds = videoResIds;
    }

    public void setCurrentPlayingPosition(int position) {
        currentPlayingPosition = position;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VideoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.activity_video_item, parent, false);
        return new VideoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VideoViewHolder holder, int position) {
        int videoResId = videoResIds.get(position);
        Uri videoUri = Uri.parse("android.resource://" + context.getPackageName() + "/" + videoResId);
        holder.videoView.setVideoURI(videoUri);

        if (position == currentPlayingPosition) {
            holder.videoView.start();
        } else {
            holder.videoView.pause();
        }

        holder.videoView.setOnPreparedListener(mp -> {
            mp.setLooping(true);
            if (!holder.isMuted) mp.setVolume(0f,0f);
        });

        holder.soundToggle.setOnClickListener(v -> {
            holder.isMuted = !holder.isMuted;
            MediaPlayer mp = getMediaPlayer(holder.videoView);
            if (mp != null) {
                if (holder.isMuted) {
                    mp.setVolume(0f, 0f);
                    holder.soundToggle.setImageResource(android.R.drawable.ic_lock_silent_mode);
                } else {
                    mp.setVolume(1f, 1f);
                    holder.soundToggle.setImageResource(android.R.drawable.ic_lock_silent_mode_off);
                }
            }
        });

        // Share button
        holder.shareBtn.setOnClickListener(v -> {
            try {
                Uri contentUri = Uri.parse("android.resource://" + context.getPackageName() + "/" + videoResId);
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("video/*");
                shareIntent.putExtra(Intent.EXTRA_STREAM, contentUri);
                context.startActivity(Intent.createChooser(shareIntent, "Share video via"));
            } catch (Exception e) {
                Toast.makeText(context, "Cannot share this video", Toast.LENGTH_SHORT).show();
                e.printStackTrace();
            }
        });

        // Save button
        holder.saveBtn.setOnClickListener(v -> {
            try {
                InputStream inputStream = context.getResources().openRawResource(videoResId);
                String fileName = "video_" + System.currentTimeMillis() + ".mp4";
                File file;

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    ContentValues values = new ContentValues();
                    values.put(MediaStore.Video.Media.DISPLAY_NAME, fileName);
                    values.put(MediaStore.Video.Media.MIME_TYPE, "video/mp4");
                    values.put(MediaStore.Video.Media.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS);
                    Uri uri = context.getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, values);
                    OutputStream os = context.getContentResolver().openOutputStream(uri);
                    copyStream(inputStream, os);
                    os.close();
                } else {
                    File dir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                    file = new File(dir, fileName);
                    OutputStream os = new FileOutputStream(file);
                    copyStream(inputStream, os);
                    os.close();
                }

                Toast.makeText(context, "Video saved to Downloads", Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                Toast.makeText(context, "Failed to save video", Toast.LENGTH_SHORT).show();
                e.printStackTrace();
            }
        });
    }

    private void copyStream(InputStream is, OutputStream os) throws Exception {
        byte[] buffer = new byte[1024];
        int length;
        while ((length = is.read(buffer)) > 0) {
            os.write(buffer, 0, length);
        }
        is.close();
        os.close();
    }

    @Override
    public int getItemCount() {
        return videoResIds.size();
    }

    static class VideoViewHolder extends RecyclerView.ViewHolder {
        VideoView videoView;
        ImageView soundToggle, shareBtn, saveBtn;
        boolean isMuted = true;

        public VideoViewHolder(@NonNull View itemView) {
            super(itemView);
            videoView = itemView.findViewById(R.id.videoViewItem);
            soundToggle = itemView.findViewById(R.id.soundToggle);
            shareBtn = itemView.findViewById(R.id.shareBtn);
            saveBtn = itemView.findViewById(R.id.saveBtn);
        }
    }

    private MediaPlayer getMediaPlayer(VideoView videoView) {
        try {
            java.lang.reflect.Field mField = VideoView.class.getDeclaredField("mMediaPlayer");
            mField.setAccessible(true);
            return (MediaPlayer) mField.get(videoView);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
