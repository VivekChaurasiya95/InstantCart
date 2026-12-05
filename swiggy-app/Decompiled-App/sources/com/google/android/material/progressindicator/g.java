package com.google.android.material.progressindicator;

import android.animation.ObjectAnimator;
import androidx.appcompat.widget.q2;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f22224l = {0, 1350, 2700, 4050};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f22225m = {667, 2017, 3367, 4717};
    public static final int[] n = {1000, 2350, 3700, 5050};
    public static final q2 o;
    public static final q2 p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f22226a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObjectAnimator f22228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObjectAnimator f22229e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h f22231g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f22233i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f22234j;
    public final float[] b = new float[2];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f22227c = new int[1];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f22232h = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c f22235k = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.interpolator.view.animation.b f22230f = new androidx.interpolator.view.animation.b();

    static {
        Class<Float> cls = Float.class;
        o = new q2(cls, "animationFraction", 8);
        p = new q2(cls, "completeEndFraction", 9);
    }

    public g(h hVar) {
        this.f22231g = hVar;
    }
}
