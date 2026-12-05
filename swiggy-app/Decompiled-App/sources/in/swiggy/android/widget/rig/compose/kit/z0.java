package in.swiggy.android.widget.rig.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class z0 implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77852a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f77853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f77854d;

    public z0(String str, String str2, e eVar, String str3) {
        this.f77852a = str;
        this.b = str2;
        this.f77853c = eVar;
        this.f77854d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        return this.f77852a.equals(z0Var.f77852a) && this.b.equals(z0Var.b) && Intrinsics.e(this.f77853c, z0Var.f77853c) && Intrinsics.e(this.f77854d, z0Var.f77854d);
    }

    @Override // in.swiggy.android.widget.rig.compose.kit.x
    public final String getId() {
        return this.f77852a;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.f77852a.hashCode() * 31, 31, this.b);
        e eVar = this.f77853c;
        int iHashCode = (iB + (eVar == null ? 0 : eVar.hashCode())) * 31;
        String str = this.f77854d;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("RigRestaurantCardTextBadgeUiModel(id=", this.f77852a, ", text=", this.b, ", icon=");
        sbW.append(this.f77853c);
        sbW.append(", contentDescription=");
        sbW.append(this.f77854d);
        sbW.append(")");
        return sbW.toString();
    }
}
