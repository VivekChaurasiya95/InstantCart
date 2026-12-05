package org.mobilenativefoundation.store.store5;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f90517a;
    public final boolean b;

    static {
        for (CacheType cacheType : CacheType.values()) {
            cacheType.getFlag();
        }
    }

    public h(Object obj, boolean z) {
        this.f90517a = obj;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f90517a, hVar.f90517a) && this.b == hVar.b;
    }

    public final int hashCode() {
        Object obj = this.f90517a;
        return Boolean.hashCode(true) + w.c(w.c(androidx.camera.camera2.internal.l.b(0, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31, this.b), 31, false);
    }

    public final String toString() {
        return "StoreReadRequest(key=" + this.f90517a + ", skippedCaches=0, refresh=" + this.b + ", fallBackToSourceOfTruth=false, fetch=true)";
    }
}
