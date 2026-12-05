package in.swiggy.android.widget.rig.compose.kit;

import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class r1 extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i1 f77789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f77790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f77791f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f77792g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final g1 f77793h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f77794i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Integer f77795j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f77796k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function1 f77797l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final k2 f77798m;
    public final l2 n;
    public final String o;

    public r1(String str, i1 i1Var, String str2, boolean z, List list, g1 g1Var, Integer num, Integer num2, String str3, Function1 function1) {
        str.getClass();
        i1Var.getClass();
        list.getClass();
        str3.getClass();
        function1.getClass();
        this.f77788c = str;
        this.f77789d = i1Var;
        this.f77790e = str2;
        this.f77791f = z;
        this.f77792g = list;
        this.f77793h = g1Var;
        this.f77794i = num;
        this.f77795j = num2;
        this.f77796k = str3;
        this.f77797l = function1;
        this.f77798m = new k2(1.0f);
        this.n = l2.b;
        this.o = "rig_thumbnail";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r1)) {
            return false;
        }
        r1 r1Var = (r1) obj;
        return Intrinsics.e(this.f77788c, r1Var.f77788c) && Intrinsics.e(this.f77789d, r1Var.f77789d) && Intrinsics.e(this.f77790e, r1Var.f77790e) && this.f77791f == r1Var.f77791f && Intrinsics.e(this.f77792g, r1Var.f77792g) && Intrinsics.e(this.f77793h, r1Var.f77793h) && Intrinsics.e(this.f77794i, r1Var.f77794i) && Intrinsics.e(this.f77795j, r1Var.f77795j) && Intrinsics.e(this.f77796k, r1Var.f77796k) && Intrinsics.e(this.f77797l, r1Var.f77797l);
    }

    public final int hashCode() {
        int iHashCode = (this.f77789d.hashCode() + (this.f77788c.hashCode() * 31)) * 31;
        String str = this.f77790e;
        int iHashCode2 = (this.f77793h.f77703a.hashCode() + androidx.camera.camera2.internal.l.d(defpackage.w.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f77791f), 31, this.f77792g)) * 31;
        Integer num = this.f77794i;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f77795j;
        return this.f77797l.hashCode() + defpackage.w.b((iHashCode3 + (num2 != null ? num2.hashCode() : 0)) * 31, 31, this.f77796k);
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
        return this.f77788c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f77798m;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RigThumbnailUiItem(id=");
        sb.append(this.f77788c);
        sb.append(", header=");
        sb.append(this.f77789d);
        sb.append(", title=");
        androidx.compose.ui.unit.a.A(sb, this.f77790e, ", showTitle=", this.f77791f, ", nestedItemSlots=");
        sb.append(this.f77792g);
        sb.append(", collectionContext=");
        sb.append(this.f77793h);
        sb.append(", fixedRailHeightDp=");
        androidx.appcompat.widget.a1.A(sb, this.f77794i, ", initialScrollIndex=", this.f77795j, ", accessibilityLabel=");
        sb.append(this.f77796k);
        sb.append(", onNestedImpression=");
        sb.append(this.f77797l);
        sb.append(")");
        return sb.toString();
    }
}
