package androidx.work.impl.utils;

import android.net.NetworkRequest;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    public static final String b = androidx.work.r.g("NetworkRequestCompat");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f12762a;

    public k(NetworkRequest networkRequest) {
        this.f12762a = networkRequest;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && Intrinsics.e(this.f12762a, ((k) obj).f12762a);
    }

    public final int hashCode() {
        Object obj = this.f12762a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.s(new StringBuilder("NetworkRequestCompat(wrapped="), this.f12762a, ')');
    }
}
