package androidx.compose.ui.text;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class t extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8673a;
    public final y0 b;

    public t(String str, y0 y0Var) {
        this.f8673a = str;
        this.b = y0Var;
    }

    public static t c(t tVar, y0 y0Var) {
        String str = tVar.f8673a;
        tVar.getClass();
        tVar.getClass();
        return new t(str, y0Var);
    }

    @Override // androidx.compose.ui.text.v
    public final in.swiggy.android.tejas.payment.manager.b a() {
        return null;
    }

    @Override // androidx.compose.ui.text.v
    public final y0 b() {
        return this.b;
    }

    public final String d() {
        return this.f8673a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f8673a.equals(tVar.f8673a) && Intrinsics.e(this.b, tVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f8673a.hashCode() * 31;
        y0 y0Var = this.b;
        return (iHashCode + (y0Var != null ? y0Var.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.t(new StringBuilder("LinkAnnotation.Clickable(tag="), this.f8673a, ')');
    }
}
