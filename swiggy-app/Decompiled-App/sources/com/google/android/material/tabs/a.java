package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.google.android.gms.measurement.internal.x;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends x {
    @Override // com.google.android.gms.measurement.internal.x
    public final void r(TabLayout tabLayout, View view, View view2, float f2, Drawable drawable) {
        float fSin;
        float fCos;
        RectF rectFO = x.o(tabLayout, view);
        RectF rectFO2 = x.o(tabLayout, view2);
        if (rectFO.left < rectFO2.left) {
            double d2 = (((double) f2) * 3.141592653589793d) / 2.0d;
            fSin = (float) (1.0d - Math.cos(d2));
            fCos = (float) Math.sin(d2);
        } else {
            double d3 = (((double) f2) * 3.141592653589793d) / 2.0d;
            fSin = (float) Math.sin(d3);
            fCos = (float) (1.0d - Math.cos(d3));
        }
        int i2 = (int) rectFO.left;
        int i3 = (int) rectFO2.left;
        LinearInterpolator linearInterpolator = com.google.android.material.animation.a.f21828a;
        int iRound = Math.round(fSin * (i3 - i2)) + i2;
        int i4 = drawable.getBounds().top;
        int i5 = (int) rectFO.right;
        drawable.setBounds(iRound, i4, Math.round(fCos * (((int) rectFO2.right) - i5)) + i5, drawable.getBounds().bottom);
    }
}
