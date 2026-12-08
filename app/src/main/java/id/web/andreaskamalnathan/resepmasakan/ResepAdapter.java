package id.web.andreaskamalnathan.resepmasakan;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ResepAdapter extends RecyclerView.Adapter<ResepAdapter.ResepViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(Resep resep, int position);
        void onItemLongClick(Resep resep, int position, View itemView);
    }

    private final Context context;
    private final List<Resep> daftarResep;
    private final OnItemClickListener listener;

    public ResepAdapter(Context context, List<Resep> daftarResep, OnItemClickListener listener) {
        this.context = context;
        this.daftarResep = daftarResep;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ResepViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_resep, parent, false);
        return new ResepViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ResepViewHolder holder, int position) {
        Resep current = daftarResep.get(position);
        holder.ivResep.setImageResource(current.getIconResId());
        holder.tvNama.setText(current.getNama());

        String info = current.getKategori() + " • " + current.getRingkasanDurasi();
        if (current.isFavorit()) {
            info = info + " • ★ Favorit";
        }
        holder.tvInfo.setText(info);

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onItemClick(current, holder.getAdapterPosition());
                }
            }
        });

        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                if (listener != null) {
                    listener.onItemLongClick(current, holder.getAdapterPosition(), v);
                }
                return true;
            }
        });
    }

    @Override
    public int getItemCount() {
        return daftarResep.size();
    }

    static class ResepViewHolder extends RecyclerView.ViewHolder {
        ImageView ivResep;
        TextView tvNama;
        TextView tvInfo;

        ResepViewHolder(@NonNull View itemView) {
            super(itemView);
            ivResep = itemView.findViewById(R.id.iv_resep);
            tvNama = itemView.findViewById(R.id.tv_nama_resep);
            tvInfo = itemView.findViewById(R.id.tv_info_resep);
        }
    }
}