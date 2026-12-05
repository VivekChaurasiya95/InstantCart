package com.google.android.material.elevation;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import com.facebook.appevents.cloudbridge.c;
import com.google.android.material.b;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f22118a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f22120d;

    public a(Context context) {
        TypedValue typedValueT = c.T(context, b.elevationOverlayEnabled);
        this.f22118a = (typedValueT == null || typedValueT.type != 18 || typedValueT.data == 0) ? false : true;
        TypedValue typedValueT2 = c.T(context, b.elevationOverlayColor);
        this.b = typedValueT2 != null ? typedValueT2.data : 0;
        TypedValue typedValueT3 = c.T(context, b.colorSurface);
        this.f22119c = typedValueT3 != null ? typedValueT3.data : 0;
        this.f22120d = context.getResources().getDisplayMetrics().density;
    }

    public final int a(float f2, int i2) {
        if (!this.f22118a || androidx.core.graphics.b.e(i2, 255) != this.f22119c) {
            return i2;
        }
        float f3 = this.f22120d;
        float fMin = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            fMin = Math.min(((((float) Math.log1p(f2 / f3)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        }
        return androidx.core.graphics.b.e(u.N(fMin, androidx.core.graphics.b.e(i2, 255), this.b), Color.alpha(i2));
    }
}
