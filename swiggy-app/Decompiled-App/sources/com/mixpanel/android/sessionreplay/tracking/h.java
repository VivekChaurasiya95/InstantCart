package com.mixpanel.android.sessionreplay.tracking;

import android.app.Application;
import android.graphics.Point;
import android.os.Handler;
import android.os.Looper;
import android.view.GestureDetector;
import com.appsflyer.internal.i;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.mixpanel.android.sessionreplay.h f23812a;
    public final GestureDetector b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f23813c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f23814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Point f23815e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f23816f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f23817g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f23818h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final i f23819i;

    public h(Application application, com.mixpanel.android.sessionreplay.h hVar) {
        this.f23812a = hVar;
        float f2 = application.getResources().getDisplayMetrics().density;
        Float fValueOf = f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? null : Float.valueOf(f2);
        this.f23814d = fValueOf != null ? fValueOf.floatValue() : 1.0f;
        this.f23819i = new i(this, 15);
        this.b = new GestureDetector(application, new androidx.camera.view.impl.a(this, 2));
    }
}
