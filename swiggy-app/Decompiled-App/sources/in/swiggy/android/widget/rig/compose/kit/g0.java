package in.swiggy.android.widget.rig.compose.kit;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77695a;
    public final d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e0 f77696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f77697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y0 f77698e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final x0 f77699f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f0 f77700g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final w0 f77701h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f77702i;

    public g0(String str, d0 d0Var, e0 e0Var, List list, y0 y0Var, x0 x0Var, f0 f0Var, w0 w0Var, boolean z) {
        list.getClass();
        this.f77695a = str;
        this.b = d0Var;
        this.f77696c = e0Var;
        this.f77697d = list;
        this.f77698e = y0Var;
        this.f77699f = x0Var;
        this.f77700g = f0Var;
        this.f77701h = w0Var;
        this.f77702i = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return this.f77695a.equals(g0Var.f77695a) && Intrinsics.e(this.b, g0Var.b) && Intrinsics.e(this.f77696c, g0Var.f77696c) && Intrinsics.e(this.f77697d, g0Var.f77697d) && Intrinsics.e(this.f77698e, g0Var.f77698e) && Intrinsics.e(this.f77699f, g0Var.f77699f) && Intrinsics.e(this.f77700g, g0Var.f77700g) && this.f77701h.equals(g0Var.f77701h) && this.f77702i == g0Var.f77702i;
    }

    public final int hashCode() {
        int iHashCode = this.f77695a.hashCode() * 31;
        d0 d0Var = this.b;
        int iHashCode2 = (iHashCode + (d0Var == null ? 0 : d0Var.hashCode())) * 31;
        e0 e0Var = this.f77696c;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode2 + (e0Var == null ? 0 : e0Var.hashCode())) * 31, 31, this.f77697d);
        y0 y0Var = this.f77698e;
        int iHashCode3 = (iD + (y0Var == null ? 0 : y0Var.hashCode())) * 31;
        x0 x0Var = this.f77699f;
        int iHashCode4 = (iHashCode3 + (x0Var == null ? 0 : x0Var.hashCode())) * 31;
        f0 f0Var = this.f77700g;
        return Boolean.hashCode(true) + defpackage.w.c((this.f77701h.hashCode() + ((iHashCode4 + (f0Var != null ? f0Var.hashCode() : 0)) * 31)) * 31, 31, this.f77702i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RigRestaurantCardDisplayUiModel(restaurantName=");
        sb.append(this.f77695a);
        sb.append(", delivery=");
        sb.append(this.b);
        sb.append(", description=");
        sb.append(this.f77696c);
        sb.append(", badges=");
        sb.append(this.f77697d);
        sb.append(", preorder=");
        sb.append(this.f77698e);
        sb.append(", personalization=");
        sb.append(this.f77699f);
        sb.append(", disabled=");
        sb.append(this.f77700g);
        sb.append(", overlay=");
        sb.append(this.f77701h);
        sb.append(", isClosed=");
        return defpackage.w.q(sb, this.f77702i, ", showBadges=true)");
    }
}
