package androidx.compose.material;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5607a;
    public final androidx.compose.runtime.internal.f b;

    public g1(p3 p3Var, androidx.compose.runtime.internal.f fVar) {
        this.f5607a = p3Var;
        this.b = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g1) {
            g1 g1Var = (g1) obj;
            return Intrinsics.e(this.f5607a, g1Var.f5607a) && this.b == g1Var.b;
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f5607a;
        return this.b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "FadeInFadeOutAnimationItem(key=" + this.f5607a + ", transition=" + this.b + ')';
    }
}
