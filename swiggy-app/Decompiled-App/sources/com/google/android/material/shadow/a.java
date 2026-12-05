package com.google.android.material.shadow;

import android.graphics.Paint;
import android.graphics.Path;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f22286i = new int[3];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float[] f22287j = {b.DEFAULT_ASPECT_RATIO, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f22288k = new int[4];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float[] f22289l = {b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f22290a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f22291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f22292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f22294f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f22295g = new Path();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f22296h;

    public a() {
        Paint paint = new Paint();
        this.f22296h = paint;
        this.f22290a = new Paint();
        a(-16777216);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f22291c = new Paint(paint2);
    }

    public final void a(int i2) {
        this.f22292d = androidx.core.graphics.b.e(i2, 68);
        this.f22293e = androidx.core.graphics.b.e(i2, 20);
        this.f22294f = androidx.core.graphics.b.e(i2, 0);
        this.f22290a.setColor(this.f22292d);
    }
}
