package com.niiquaye.myvacationlist.UI;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.niiquaye.myvacationlist.R;
import com.niiquaye.myvacationlist.entities.Excursion;

import java.util.List;
import java.util.zip.Inflater;

public class ExcursionAdapter extends RecyclerView.Adapter<ExcursionAdapter.ExcursionViewHolder> {

    private List<Excursion> mExcursions;
    private final Context context;
    private final LayoutInflater mInflater;

    public ExcursionAdapter (Context context) {
        mInflater = LayoutInflater.from(context);
        this.context = context;
    }

    public class ExcursionViewHolder extends RecyclerView.ViewHolder {
        private final TextView excursionItemView;

        private ExcursionViewHolder(@NonNull View itemView){
            super(itemView);
            excursionItemView = itemView.findViewById(R.id.excursionTitleView);

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    int position = getAdapterPosition();
                    final Excursion current = mExcursions.get(position);
                    Intent intent = new Intent(context, ExcursionDetails.class);
                    intent.putExtra("excursionID", current.getExcursionID());
                    intent.putExtra("title", current.getExcursionTitle());
                    intent.putExtra("startDate", current.getExcursionStartDate());
                    intent.putExtra("description", current.getExcursionDescription());
                    intent.putExtra("VacationID", current.getVacationID());
                    context.startActivity(intent);
                }
            });
        }
    }

    @NonNull
    @Override
    public ExcursionAdapter.ExcursionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View itemView = mInflater.inflate(R.layout.excursion_list_item, parent, false);
        return new ExcursionViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ExcursionViewHolder holder, int position) {

        if (mExcursions != null) {
           Excursion current = mExcursions.get(position);
           String title = current.getExcursionTitle();
           holder.excursionItemView.setText(title);
        } else {
            holder.excursionItemView.setText("No Excursion title");
        }
    }

    public void setExcursions(List<Excursion> excursions) {
        mExcursions = excursions;
        notifyDataSetChanged();
    }

    public int getItemCount() {

        if (mExcursions != null) return mExcursions.size();
        else return 0;
    }
}
