package androidx.compose.animation;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f2844a;
    public final androidx.compose.animation.core.b0 b;

    public v1(androidx.compose.animation.core.b0 b0Var, Function1 function1) {
        this.f2844a = function1;
        this.b = b0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v1)) {
            return false;
        }
        v1 v1Var = (v1) obj;
        return this.f2844a.equals(v1Var.f2844a) && this.b.equals(v1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f2844a.hashCode() * 31);
    }

    public final String toString() {
        return "Slide(slideOffset=" + this.f2844a + ", animationSpec=" + this.b + ')';
    }
}
