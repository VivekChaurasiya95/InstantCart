package androidx.compose.ui.text;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class u extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8677a;
    public final y0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.payment.manager.b f8678c;

    public u(String str, y0 y0Var, in.swiggy.android.tejas.payment.manager.b bVar) {
        this.f8677a = str;
        this.b = y0Var;
        this.f8678c = bVar;
    }

    public static u c(u uVar, y0 y0Var) {
        String str = uVar.f8677a;
        in.swiggy.android.tejas.payment.manager.b bVar = uVar.f8678c;
        uVar.getClass();
        return new u(str, y0Var, bVar);
    }

    @Override // androidx.compose.ui.text.v
    public final in.swiggy.android.tejas.payment.manager.b a() {
        return this.f8678c;
    }

    @Override // androidx.compose.ui.text.v
    public final y0 b() {
        return this.b;
    }

    public final String d() {
        return this.f8677a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.e(this.f8677a, uVar.f8677a) && Intrinsics.e(this.b, uVar.b) && Intrinsics.e(this.f8678c, uVar.f8678c);
    }

    public final int hashCode() {
        int iHashCode = this.f8677a.hashCode() * 31;
        y0 y0Var = this.b;
        int iHashCode2 = (iHashCode + (y0Var != null ? y0Var.hashCode() : 0)) * 31;
        in.swiggy.android.tejas.payment.manager.b bVar = this.f8678c;
        return iHashCode2 + (bVar != null ? bVar.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.t(new StringBuilder("LinkAnnotation.Url(url="), this.f8677a, ')');
    }

    public /* synthetic */ u(String str, y0 y0Var) {
        this(str, y0Var, null);
    }
}
