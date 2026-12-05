package com.google.android.material.datepicker;

import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.k0;
import androidx.core.view.x0;
import androidx.recyclerview.widget.w1;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class u extends w1 {
    public final TextView u;
    public final MaterialCalendarGridView v;

    public u(LinearLayout linearLayout, boolean z) {
        super(linearLayout);
        TextView textView = (TextView) linearLayout.findViewById(com.google.android.material.f.month_title);
        this.u = textView;
        WeakHashMap weakHashMap = x0.f10008a;
        new k0(androidx.core.e.tag_accessibility_heading, Boolean.class, 0, 28, 3).a(textView, Boolean.TRUE);
        this.v = (MaterialCalendarGridView) linearLayout.findViewById(com.google.android.material.f.month_grid);
        if (z) {
            return;
        }
        textView.setVisibility(8);
    }
}
