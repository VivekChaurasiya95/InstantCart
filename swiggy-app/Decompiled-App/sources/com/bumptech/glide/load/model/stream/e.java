package com.bumptech.glide.load.model.stream;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.bumptech.glide.load.g;
import com.bumptech.glide.load.model.u;
import com.bumptech.glide.load.model.v;

/* JADX INFO: loaded from: classes.dex */
public final class e implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15375a;
    public final v b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v f15376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Class f15377d;

    public e(Context context, v vVar, v vVar2, Class cls) {
        this.f15375a = context.getApplicationContext();
        this.b = vVar;
        this.f15376c = vVar2;
        this.f15377d = cls;
    }

    @Override // com.bumptech.glide.load.model.v
    public final boolean a(Object obj) {
        return Build.VERSION.SDK_INT >= 29 && com.facebook.appevents.internal.e.K((Uri) obj);
    }

    @Override // com.bumptech.glide.load.model.v
    public final u b(Object obj, int i2, int i3, g gVar) {
        Uri uri = (Uri) obj;
        return new u(new com.bumptech.glide.signature.d(uri), new d(this.f15375a, this.b, this.f15376c, uri, i2, i3, gVar, this.f15377d));
    }
}
