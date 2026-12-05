package androidx.compose.animation.graphics.vector;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2762a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.animation.core.w f2763c;

    public k(float f2, Object obj, androidx.compose.animation.core.w wVar) {
        this.f2762a = f2;
        this.b = obj;
        this.f2763c = wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Float.compare(this.f2762a, kVar.f2762a) == 0 && Intrinsics.e(this.b, kVar.b) && Intrinsics.e(this.f2763c, kVar.f2763c);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.f2762a) * 31;
        Object obj = this.b;
        return this.f2763c.hashCode() + ((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31);
    }

    public final String toString() {
        return "Keyframe(fraction=" + this.f2762a + ", value=" + this.b + ", interpolator=" + this.f2763c + ')';
    }
}
