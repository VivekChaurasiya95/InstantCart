package com.bumptech.glide.load.engine.cache;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import androidx.appcompat.app.w;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f15190e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15191a;
    public final ActivityManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f15192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f15193d;

    static {
        f15190e = Build.VERSION.SDK_INT < 26 ? 4 : 1;
    }

    public g(Context context) {
        this.f15193d = f15190e;
        this.f15191a = context;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        this.b = activityManager;
        this.f15192c = new w(context.getResources().getDisplayMetrics());
        if (Build.VERSION.SDK_INT < 26 || !activityManager.isLowRamDevice()) {
            return;
        }
        this.f15193d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }
}
