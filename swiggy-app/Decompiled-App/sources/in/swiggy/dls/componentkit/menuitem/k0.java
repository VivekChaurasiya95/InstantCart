package in.swiggy.dls.componentkit.menuitem;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f81091a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.d f81092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f81093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f81094e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f81095f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.widget.rxcards.viewmodels.rig.h f81096g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f81097h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.dls.a f81098i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Boolean f81099j;

    public k0(q qVar, String str, in.swiggy.android.dls.imageloading.d dVar, String str2, String str3, String str4, in.swiggy.android.widget.rxcards.viewmodels.rig.h hVar, Integer num, in.swiggy.android.dls.a aVar, Boolean bool) {
        this.f81091a = qVar;
        this.b = str;
        this.f81092c = dVar;
        this.f81093d = str2;
        this.f81094e = str3;
        this.f81095f = str4;
        this.f81096g = hVar;
        this.f81097h = num;
        this.f81098i = aVar;
        this.f81099j = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return this.f81091a.equals(k0Var.f81091a) && Intrinsics.e(this.b, k0Var.b) && this.f81092c.equals(k0Var.f81092c) && Intrinsics.e(this.f81093d, k0Var.f81093d) && Intrinsics.e(this.f81094e, k0Var.f81094e) && Intrinsics.e(this.f81095f, k0Var.f81095f) && this.f81096g.equals(k0Var.f81096g) && this.f81097h.equals(k0Var.f81097h) && this.f81098i.equals(k0Var.f81098i) && this.f81099j.equals(k0Var.f81099j);
    }

    public final int hashCode() {
        int iHashCode = this.f81091a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (this.f81092c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        String str2 = this.f81093d;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f81094e;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f81095f;
        return this.f81099j.hashCode() + ((this.f81098i.hashCode() + com.swiggy.gandalf.widgets.v2.h.d(this.f81097h, (this.f81096g.hashCode() + ((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31)) * 31, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VerticalMenuItemDataModel(menuItem=");
        sb.append(this.f81091a);
        sb.append(", imageId=");
        sb.append(this.b);
        sb.append(", imageBuilder=");
        sb.append(this.f81092c);
        sb.append(", struckThroughPrice=");
        sb.append(this.f81093d);
        sb.append(", proofingMarker=");
        androidx.compose.ui.unit.a.z(sb, this.f81094e, ", discountText=", this.f81095f, ", actionButton=");
        sb.append(this.f81096g);
        sb.append(", quantity=");
        sb.append(this.f81097h);
        sb.append(", componentAccessibilityInfo=");
        sb.append(this.f81098i);
        sb.append(", isUnavailable=");
        sb.append(this.f81099j);
        sb.append(")");
        return sb.toString();
    }
}
