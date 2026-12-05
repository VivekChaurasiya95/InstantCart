package com.bumptech.glide.load.engine;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class p implements com.bumptech.glide.util.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f15278a;
    public final Object b;

    public p(Function0 function0) {
        this.b = function0;
        this.f15278a = com.moengage.core.internal.collection.a.f24002a;
    }

    public com.bumptech.glide.load.engine.cache.b a() {
        if (((com.bumptech.glide.load.engine.cache.b) this.f15278a) == null) {
            synchronized (this) {
                try {
                    if (((com.bumptech.glide.load.engine.cache.b) this.f15278a) == null) {
                        this.f15278a = ((com.bumptech.glide.load.engine.cache.a) this.b).build();
                    }
                    if (((com.bumptech.glide.load.engine.cache.b) this.f15278a) == null) {
                        this.f15278a = new in.swiggy.android.discovery.sheets.a(17);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (com.bumptech.glide.load.engine.cache.b) this.f15278a;
    }

    public Object b(kotlin.reflect.k kVar) {
        Object objInvoke;
        kVar.getClass();
        Object obj = this.f15278a;
        com.moengage.core.internal.collection.a aVar = com.moengage.core.internal.collection.a.f24002a;
        if (obj != aVar) {
            return obj;
        }
        synchronized (this) {
            objInvoke = this.f15278a;
            if (objInvoke == aVar) {
                objInvoke = ((Function0) this.b).invoke();
                this.f15278a = objInvoke;
            }
        }
        return objInvoke;
    }

    public void c(Object obj, kotlin.reflect.k kVar) {
        kVar.getClass();
        synchronized (this) {
            this.f15278a = obj;
        }
    }

    @Override // com.bumptech.glide.util.g
    public Object get() {
        if (this.f15278a == null) {
            synchronized (this) {
                try {
                    if (this.f15278a == null) {
                        Object obj = ((com.bumptech.glide.util.g) this.b).get();
                        com.bumptech.glide.e.h(obj, "Argument must not be null");
                        this.f15278a = obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f15278a;
    }

    public /* synthetic */ p(Object obj) {
        this.b = obj;
    }
}
