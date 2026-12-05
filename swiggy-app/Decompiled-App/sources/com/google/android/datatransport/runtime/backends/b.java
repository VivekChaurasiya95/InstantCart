package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f16711a;
    public final com.google.android.datatransport.runtime.time.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.datatransport.runtime.time.a f16712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f16713d;

    public b(Context context, com.google.android.datatransport.runtime.time.a aVar, com.google.android.datatransport.runtime.time.a aVar2, String str) {
        if (context == null) {
            com.google.gson.internal.c.s("Null applicationContext");
            throw null;
        }
        this.f16711a = context;
        if (aVar == null) {
            com.google.gson.internal.c.s("Null wallClock");
            throw null;
        }
        this.b = aVar;
        if (aVar2 == null) {
            com.google.gson.internal.c.s("Null monotonicClock");
            throw null;
        }
        this.f16712c = aVar2;
        if (str != null) {
            this.f16713d = str;
        } else {
            com.google.gson.internal.c.s("Null backendName");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            b bVar = (b) ((c) obj);
            if (this.f16711a.equals(bVar.f16711a) && this.b.equals(bVar.b) && this.f16712c.equals(bVar.f16712c) && this.f16713d.equals(bVar.f16713d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f16713d.hashCode() ^ ((((((this.f16711a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.f16712c.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.f16711a);
        sb.append(", wallClock=");
        sb.append(this.b);
        sb.append(", monotonicClock=");
        sb.append(this.f16712c);
        sb.append(", backendName=");
        return l.v(sb, this.f16713d, "}");
    }
}
