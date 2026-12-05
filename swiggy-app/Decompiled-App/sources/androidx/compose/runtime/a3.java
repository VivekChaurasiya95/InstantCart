package androidx.compose.runtime;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a3 implements c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6278a;

    public a3(Object obj) {
        this.f6278a = obj;
    }

    @Override // androidx.compose.runtime.c3
    public final Object a(androidx.compose.runtime.internal.k kVar) {
        return this.f6278a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a3) && Intrinsics.e(this.f6278a, ((a3) obj).f6278a);
    }

    public final int hashCode() {
        Object obj = this.f6278a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.s(new StringBuilder("StaticValueHolder(value="), this.f6278a, ')');
    }
}
