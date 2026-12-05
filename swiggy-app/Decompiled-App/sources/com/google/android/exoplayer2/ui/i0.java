package com.google.android.exoplayer2.ui;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.w1;

/* JADX INFO: loaded from: classes3.dex */
public final class i0 extends w1 {
    public final TextView u;
    public final TextView v;
    public final ImageView w;
    public final /* synthetic */ o0 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(o0 o0Var, View view) {
        super(view);
        this.x = o0Var;
        int i2 = 1;
        if (com.google.android.exoplayer2.util.x.f19759a < 26) {
            view.setFocusable(true);
        }
        this.u = (TextView) view.findViewById(q.exo_main_text);
        this.v = (TextView) view.findViewById(q.exo_sub_text);
        this.w = (ImageView) view.findViewById(q.exo_icon);
        view.setOnClickListener(new b0(this, i2));
    }
}
