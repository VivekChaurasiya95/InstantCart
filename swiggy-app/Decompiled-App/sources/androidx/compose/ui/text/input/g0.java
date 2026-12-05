package androidx.compose.ui.text.input;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.h f8511a;
    public final r b;

    public g0(androidx.compose.ui.text.h hVar, r rVar) {
        this.f8511a = hVar;
        this.b = rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return Intrinsics.e(this.f8511a, g0Var.f8511a) && this.b.equals(g0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f8511a.hashCode() * 31);
    }

    public final String toString() {
        return "TransformedText(text=" + ((Object) this.f8511a) + ", offsetMapping=" + this.b + ')';
    }
}
