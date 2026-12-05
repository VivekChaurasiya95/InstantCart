package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.appcompat.app.w;
import androidx.compose.runtime.t0;
import com.bumptech.glide.load.engine.q;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h extends ContextWrapper {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f15074k = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.bitmap_recycle.h f15075a;
    public final com.bumptech.glide.load.engine.p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moengage.firebase.a f15076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f15077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f15078e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.collection.g f15079f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q f15080g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final w f15081h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f15082i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.bumptech.glide.request.g f15083j;

    public h(Context context, com.bumptech.glide.load.engine.bitmap_recycle.h hVar, t0 t0Var, com.moengage.firebase.a aVar, b bVar, androidx.collection.g gVar, List list, q qVar, w wVar, int i2) {
        super(context.getApplicationContext());
        this.f15075a = hVar;
        this.f15076c = aVar;
        this.f15077d = bVar;
        this.f15078e = list;
        this.f15079f = gVar;
        this.f15080g = qVar;
        this.f15081h = wVar;
        this.f15082i = i2;
        this.b = new com.bumptech.glide.load.engine.p(t0Var);
    }

    public final j a() {
        return (j) this.b.get();
    }
}
