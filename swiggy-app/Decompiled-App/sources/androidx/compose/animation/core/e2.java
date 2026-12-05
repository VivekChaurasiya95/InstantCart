package androidx.compose.animation.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f2514a;
    public final w b;

    public e2(o oVar, w wVar) {
        this.f2514a = oVar;
        this.b = wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e2)) {
            return false;
        }
        e2 e2Var = (e2) obj;
        return Intrinsics.e(this.f2514a, e2Var.f2514a) && Intrinsics.e(this.b, e2Var.b);
    }

    public final int hashCode() {
        return Integer.hashCode(0) + ((this.b.hashCode() + (this.f2514a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "VectorizedKeyframeSpecElementInfo(vectorValue=" + this.f2514a + ", easing=" + this.b + ", arcMode=ArcMode(value=0))";
    }
}
