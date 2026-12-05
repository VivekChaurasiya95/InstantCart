package kotlinx.coroutines.channels;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class h {
    public static final g b = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f87762a;

    public static final Throwable a(Object obj) {
        f fVar = obj instanceof f ? (f) obj : null;
        if (fVar != null) {
            return fVar.f87761a;
        }
        return null;
    }

    public static final Object b(Object obj) {
        if (obj instanceof g) {
            return null;
        }
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return Intrinsics.e(this.f87762a, ((h) obj).f87762a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f87762a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f87762a;
        if (obj instanceof f) {
            return ((f) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
