package in.swiggy.android.accounts.components.data.header;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29350a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f29351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f29352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f29353e;

    public k(int i2, String str, Function0 function0, Function1 function1, Function1 function2) {
        str.getClass();
        this.f29350a = i2;
        this.b = str;
        this.f29351c = function0;
        this.f29352d = function1;
        this.f29353e = function2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f29350a == kVar.f29350a && Intrinsics.e(this.b, kVar.b) && this.f29351c.equals(kVar.f29351c) && this.f29352d.equals(kVar.f29352d) && this.f29353e.equals(kVar.f29353e);
    }

    public final int hashCode() {
        return this.f29353e.hashCode() + androidx.activity.a.b(androidx.activity.a.e(this.f29351c, defpackage.w.b(Integer.hashCode(this.f29350a) * 31, 31, this.b), 31), 31, this.f29352d);
    }

    public final String toString() {
        StringBuilder sbN = androidx.compose.ui.unit.a.n(this.f29350a, "OneBlackDropDownItem(iconDrawable=", ", title=", this.b, ", clickAction=");
        sbN.append(this.f29351c);
        sbN.append(", onImpression=");
        sbN.append(this.f29352d);
        sbN.append(", onClick=");
        return androidx.activity.a.q(sbN, this.f29353e, ")");
    }
}
