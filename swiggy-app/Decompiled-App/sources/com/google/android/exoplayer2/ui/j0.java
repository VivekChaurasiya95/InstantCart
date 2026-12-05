package com.google.android.exoplayer2.ui;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.w1;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 extends androidx.recyclerview.widget.v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f19423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f19424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Drawable[] f19425f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o0 f19426g;

    public j0(o0 o0Var, String[] strArr, Drawable[] drawableArr) {
        this.f19426g = o0Var;
        this.f19423d = strArr;
        this.f19424e = new String[strArr.length];
        this.f19425f = drawableArr;
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        return this.f19423d.length;
    }

    @Override // androidx.recyclerview.widget.v0
    public final long f(int i2) {
        return i2;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        i0 i0Var = (i0) w1Var;
        i0Var.u.setText(this.f19423d[i2]);
        String str = this.f19424e[i2];
        TextView textView = i0Var.v;
        if (str == null) {
            textView.setVisibility(8);
        } else {
            textView.setText(str);
        }
        Drawable drawable = this.f19425f[i2];
        ImageView imageView = i0Var.w;
        if (drawable == null) {
            imageView.setVisibility(8);
        } else {
            imageView.setImageDrawable(drawable);
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        o0 o0Var = this.f19426g;
        return new i0(o0Var, LayoutInflater.from(o0Var.getContext()).inflate(s.exo_styled_settings_list_item, viewGroup, false));
    }
}
