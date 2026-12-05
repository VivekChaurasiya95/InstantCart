package com.bumptech.glide.manager;

import android.content.Context;
import android.net.ConnectivityManager;

/* JADX INFO: loaded from: classes.dex */
public final class n implements com.bumptech.glide.util.g, com.google.android.play.integrity.internal.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15511a;

    public /* synthetic */ n(Context context) {
        this.f15511a = context;
    }

    @Override // com.google.android.play.integrity.internal.k
    public Object a() {
        return this.f15511a;
    }

    @Override // com.bumptech.glide.util.g
    public Object get() {
        return (ConnectivityManager) this.f15511a.getSystemService("connectivity");
    }
}
