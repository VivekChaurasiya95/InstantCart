package in.swiggy.dls.componentkit.orderitemcard.models;

import defpackage.w;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81365a;
    public final in.swiggy.android.dls.icon.compose.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f81366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f81367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CardActionButtonType f81368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f81369f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f81370g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f81371h;

    public b(String str, in.swiggy.android.dls.icon.compose.b bVar, boolean z, CardActionButtonType cardActionButtonType, boolean z2, Function0 function0, Function0 function1, int i2) {
        bVar = (i2 & 2) != 0 ? null : bVar;
        z = (i2 & 4) != 0 ? false : z;
        boolean z3 = (i2 & 8) != 0;
        z2 = (i2 & 32) != 0 ? false : z2;
        function1 = (i2 & 128) != 0 ? null : function1;
        str.getClass();
        cardActionButtonType.getClass();
        function0.getClass();
        this.f81365a = str;
        this.b = bVar;
        this.f81366c = z;
        this.f81367d = z3;
        this.f81368e = cardActionButtonType;
        this.f81369f = z2;
        this.f81370g = function0;
        this.f81371h = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f81365a, bVar.f81365a) && Intrinsics.e(this.b, bVar.b) && this.f81366c == bVar.f81366c && this.f81367d == bVar.f81367d && this.f81368e == bVar.f81368e && this.f81369f == bVar.f81369f && Intrinsics.e(this.f81370g, bVar.f81370g) && Intrinsics.e(this.f81371h, bVar.f81371h);
    }

    public final int hashCode() {
        int iHashCode = this.f81365a.hashCode() * 31;
        in.swiggy.android.dls.icon.compose.b bVar = this.b;
        int iE = androidx.activity.a.e(this.f81370g, w.c((this.f81368e.hashCode() + w.c(w.c((iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31, 31, this.f81366c), 31, this.f81367d)) * 31, 31, this.f81369f), 31);
        Function0 function0 = this.f81371h;
        return iE + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Button(label=");
        sb.append(this.f81365a);
        sb.append(", icon=");
        sb.append(this.b);
        sb.append(", isBold=");
        com.airbnb.lottie.compose.a.A(sb, this.f81366c, ", isEnabled=", this.f81367d, ", type=");
        sb.append(this.f81368e);
        sb.append(", fullWidth=");
        sb.append(this.f81369f);
        sb.append(", onClick=");
        sb.append(this.f81370g);
        sb.append(", logImpression=");
        sb.append(this.f81371h);
        sb.append(")");
        return sb.toString();
    }
}
