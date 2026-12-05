package in.swiggy.android.accounts.components.data.header;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29337a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f29338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f29339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f29340e;

    public i(int i2, String str, Function0 function0, Function1 function1, Function1 function2) {
        str.getClass();
        this.f29337a = i2;
        this.b = str;
        this.f29338c = function0;
        this.f29339d = function1;
        this.f29340e = function2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f29337a == iVar.f29337a && Intrinsics.e(this.b, iVar.b) && this.f29338c.equals(iVar.f29338c) && this.f29339d.equals(iVar.f29339d) && this.f29340e.equals(iVar.f29340e);
    }

    public final int hashCode() {
        return this.f29340e.hashCode() + androidx.activity.a.b(androidx.activity.a.e(this.f29338c, defpackage.w.b(Integer.hashCode(this.f29337a) * 31, 31, this.b), 31), 31, this.f29339d);
    }

    public final String toString() {
        StringBuilder sbN = androidx.compose.ui.unit.a.n(this.f29337a, "NonSuperDropDownItem(iconDrawable=", ", title=", this.b, ", clickAction=");
        sbN.append(this.f29338c);
        sbN.append(", onImpression=");
        sbN.append(this.f29339d);
        sbN.append(", onClick=");
        return androidx.activity.a.q(sbN, this.f29340e, ")");
    }
}
