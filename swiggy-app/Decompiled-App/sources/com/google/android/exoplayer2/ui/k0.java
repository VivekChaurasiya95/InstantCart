package com.google.android.exoplayer2.ui;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.w1;

/* JADX INFO: loaded from: classes3.dex */
public final class k0 extends w1 {
    public final TextView u;
    public final View v;

    public k0(View view) {
        super(view);
        if (com.google.android.exoplayer2.util.x.f19759a < 26) {
            view.setFocusable(true);
        }
        this.u = (TextView) view.findViewById(q.exo_text);
        this.v = view.findViewById(q.exo_check);
    }
}
