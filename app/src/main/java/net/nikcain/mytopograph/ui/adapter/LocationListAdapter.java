package net.nikcain.mytopograph.ui.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import net.nikcain.mytopograph.data.LocationItem;
import net.nikcain.mytopograph.databinding.ItemLocationBinding;

import java.util.Locale;

public class LocationListAdapter extends ListAdapter<LocationItem, LocationListAdapter.LocationViewHolder> {

    private final OnLocationClickListener listener;

    public interface OnLocationClickListener {
        void onToggleSelected(LocationItem location, boolean isSelected);
        void onDeleteClick(LocationItem location);
    }

    public LocationListAdapter(OnLocationClickListener listener) {
        super(DIFF_CALLBACK);
        this.listener = listener;
    }

    private static final DiffUtil.ItemCallback<LocationItem> DIFF_CALLBACK = new DiffUtil.ItemCallback<LocationItem>() {
        @Override
        public boolean areItemsTheSame(@NonNull LocationItem oldItem, @NonNull LocationItem newItem) {
            return oldItem.id == newItem.id;
        }

        @Override
        public boolean areContentsTheSame(@NonNull LocationItem oldItem, @NonNull LocationItem newItem) {
            return oldItem.name.equals(newItem.name) &&
                    oldItem.latitude == newItem.latitude &&
                    oldItem.longitude == newItem.longitude &&
                    oldItem.isSelected == newItem.isSelected;
        }
    };

    @NonNull
    @Override
    public LocationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemLocationBinding binding = ItemLocationBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new LocationViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull LocationViewHolder holder, int position) {
        holder.bind(getItem(position), listener);
    }

    static class LocationViewHolder extends RecyclerView.ViewHolder {
        private final ItemLocationBinding binding;

        LocationViewHolder(ItemLocationBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(LocationItem location, OnLocationClickListener listener) {
            binding.textLocationName.setText(location.name);
            binding.textCoordinates.setText(String.format(Locale.getDefault(), "Lat: %.6f, Lon: %.6f", location.latitude, location.longitude));
            
            // Set listener to null to avoid trigger during binding
            binding.switchSelected.setOnCheckedChangeListener(null);
            binding.switchSelected.setChecked(location.isSelected);
            
            binding.switchSelected.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (listener != null) {
                    listener.onToggleSelected(location, isChecked);
                }
            });

            binding.buttonDelete.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onDeleteClick(location);
                }
            });
        }
    }
}
