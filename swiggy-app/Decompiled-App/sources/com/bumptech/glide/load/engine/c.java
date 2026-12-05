package com.bumptech.glide.load.engine;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class c extends WeakReference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.load.d f15181a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c0 f15182c;

    public c(com.bumptech.glide.load.d dVar, x xVar, ReferenceQueue referenceQueue) {
        super(xVar, referenceQueue);
        com.bumptech.glide.e.h(dVar, "Argument must not be null");
        this.f15181a = dVar;
        boolean z = xVar.f15310a;
        this.f15182c = null;
        this.b = z;
    }
}
