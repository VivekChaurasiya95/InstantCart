package com.bumptech.glide.load;

import android.text.TextUtils;
import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.moengage.pushbase.a f15317e = new com.moengage.pushbase.a(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f15318a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile byte[] f15320d;

    public f(String str, Object obj, e eVar) {
        if (TextUtils.isEmpty(str)) {
            com.google.gson.internal.c.t("Must not be null or empty");
            throw null;
        }
        this.f15319c = str;
        this.f15318a = obj;
        this.b = eVar;
    }

    public static f a(Object obj, String str) {
        return new f(str, obj, f15317e);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f15319c.equals(((f) obj).f15319c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f15319c.hashCode();
    }

    public final String toString() {
        return l.v(new StringBuilder("Option{key='"), this.f15319c, "'}");
    }
}
