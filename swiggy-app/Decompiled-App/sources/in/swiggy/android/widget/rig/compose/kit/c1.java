package in.swiggy.android.widget.rig.compose.kit;

import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c1 extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g0 f77660d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a0 f77661e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m0 f77662f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final u0 f77663g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k0 f77664h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f77665i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f77666j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f77667k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function1 f77668l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final k2 f77669m;
    public final l2 n;
    public final String o;

    public c1(String str, g0 g0Var, a0 a0Var, m0 m0Var, u0 u0Var, k0 k0Var, String str2, String str3, long j2, Function1 function1) {
        str.getClass();
        g0Var.getClass();
        a0Var.getClass();
        m0Var.getClass();
        u0Var.getClass();
        k0Var.getClass();
        str2.getClass();
        str3.getClass();
        function1.getClass();
        this.f77659c = str;
        this.f77660d = g0Var;
        this.f77661e = a0Var;
        this.f77662f = m0Var;
        this.f77663g = u0Var;
        this.f77664h = k0Var;
        this.f77665i = str2;
        this.f77666j = str3;
        this.f77667k = j2;
        this.f77668l = function1;
        this.f77669m = new k2(1.0f);
        this.n = l2.b;
        this.o = "rig_restaurant_card";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1)) {
            return false;
        }
        c1 c1Var = (c1) obj;
        return Intrinsics.e(this.f77659c, c1Var.f77659c) && Intrinsics.e(this.f77660d, c1Var.f77660d) && Intrinsics.e(this.f77661e, c1Var.f77661e) && Intrinsics.e(this.f77662f, c1Var.f77662f) && Intrinsics.e(this.f77663g, c1Var.f77663g) && Intrinsics.e(this.f77664h, c1Var.f77664h) && Intrinsics.e(this.f77665i, c1Var.f77665i) && Intrinsics.e(this.f77666j, c1Var.f77666j) && this.f77667k == c1Var.f77667k && Intrinsics.e(this.f77668l, c1Var.f77668l);
    }

    public final int hashCode() {
        return this.f77668l.hashCode() + androidx.camera.camera2.internal.l.c(defpackage.w.b(defpackage.w.b((this.f77664h.hashCode() + ((this.f77663g.hashCode() + ((this.f77662f.hashCode() + ((this.f77661e.hashCode() + ((this.f77660d.hashCode() + (this.f77659c.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31, this.f77665i), 31, this.f77666j), 31, this.f77667k);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.o;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.n;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f77659c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f77669m;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RigRestaurantCardUiItem(id=");
        sb.append(this.f77659c);
        sb.append(", display=");
        sb.append(this.f77660d);
        sb.append(", carousel=");
        sb.append(this.f77661e);
        sb.append(", favorite=");
        sb.append(this.f77662f);
        sb.append(", offers=");
        sb.append(this.f77663g);
        sb.append(", explicitSignal=");
        sb.append(this.f77664h);
        sb.append(", accessibilityLabel=");
        androidx.compose.ui.unit.a.z(sb, this.f77665i, ", clickActionLabel=", this.f77666j, ", stateVersion=");
        sb.append(this.f77667k);
        sb.append(", onNestedImpression=");
        sb.append(this.f77668l);
        sb.append(")");
        return sb.toString();
    }
}
