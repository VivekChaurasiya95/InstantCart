package in.swiggy.android.accounts.components.data.header;

import androidx.appcompat.widget.a1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.y2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class n extends in.swiggy.android.accounts.dataModel.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29361a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f29362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y2 f29363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y2 f29364e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f29365f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f29366g;

    public n(int i2, String str, Function0 function0, h1 h1Var, h1 h1Var2, boolean z, Integer num) {
        str.getClass();
        function0.getClass();
        h1Var.getClass();
        h1Var2.getClass();
        this.f29361a = i2;
        this.b = str;
        this.f29362c = function0;
        this.f29363d = h1Var;
        this.f29364e = h1Var2;
        this.f29365f = z;
        this.f29366g = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f29361a == nVar.f29361a && Intrinsics.e(this.b, nVar.b) && Intrinsics.e(this.f29362c, nVar.f29362c) && Intrinsics.e(this.f29363d, nVar.f29363d) && Intrinsics.e(this.f29364e, nVar.f29364e) && this.f29365f == nVar.f29365f && Intrinsics.e(this.f29366g, nVar.f29366g);
    }

    public final int hashCode() {
        int iC = defpackage.w.c((this.f29364e.hashCode() + ((this.f29363d.hashCode() + androidx.activity.a.e(this.f29362c, defpackage.w.b(Integer.hashCode(this.f29361a) * 31, 31, this.b), 31)) * 31)) * 31, 31, this.f29365f);
        Integer num = this.f29366g;
        return iC + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sbN = androidx.compose.ui.unit.a.n(this.f29361a, "PaymentOptionUIState(icon=null, iconSize=", ", title=", this.b, ", clickAction=");
        sbN.append(this.f29362c);
        sbN.append(", isVisible=");
        sbN.append(this.f29363d);
        sbN.append(", displayMessage=");
        sbN.append(this.f29364e);
        sbN.append(", showDivider=");
        sbN.append(this.f29365f);
        sbN.append(", iconDrawable=");
        return a1.l(sbN, this.f29366g, ")");
    }
}
