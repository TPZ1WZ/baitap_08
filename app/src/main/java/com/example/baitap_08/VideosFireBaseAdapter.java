package com.example.baitap_08;

import android.media.MediaPlayer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.baitap_08.databinding.SingleVideoRowBinding;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;

public class VideosFireBaseAdapter extends FirebaseRecyclerAdapter<Video, VideosFireBaseAdapter.MyHolder> {

    private boolean isFav = false;

    public VideosFireBaseAdapter(@NonNull FirebaseRecyclerOptions<Video> options) {
        super(options);
    }

    @Override
    protected void onBindViewHolder(@NonNull MyHolder holder, int position, @NonNull Video model) {
        holder.setData(model);

        holder.binding.icFavorites.setOnClickListener(v -> {
            if (!isFav) {
                holder.binding.icFavorites.setImageResource(R.drawable.ic_fill_favorite);
                isFav = true;
            } else {
                holder.binding.icFavorites.setImageResource(R.drawable.ic_favorite);
                isFav = false;
            }
        });
    }

    @NonNull
    @Override
    public MyHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.single_video_row, parent, false);
        return new MyHolder(view);
    }

    class MyHolder extends RecyclerView.ViewHolder {

        SingleVideoRowBinding binding;

        public MyHolder(@NonNull View itemView) {
            super(itemView);
            binding = SingleVideoRowBinding.bind(itemView);
        }

        void setData(Video video) {
            binding.textVideoTitle.setText(video.getTitle());
            binding.textVideoDescription.setText(video.getDesc());
            binding.videoView.setVideoPath(video.getUrl());

            binding.videoView.setOnPreparedListener(mp -> {
                binding.videoProgressBar.setVisibility(View.GONE);
                mp.start();

                float videoRatio = mp.getVideoWidth() / (float) mp.getVideoHeight();
                float screenRatio = binding.videoView.getWidth() / (float) binding.videoView.getHeight();
                float scale = videoRatio / screenRatio;
                if (scale >= 1f) {
                    binding.videoView.setScaleX(scale);
                } else {
                    binding.videoView.setScaleY(1f / scale);
                }
            });

            binding.videoView.setOnCompletionListener(MediaPlayer::start);
        }
    }
}