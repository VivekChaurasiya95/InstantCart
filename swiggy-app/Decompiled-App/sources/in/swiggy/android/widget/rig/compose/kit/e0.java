package in.swiggy.android.widget.rig.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77682a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f77684d;

    public e0(String str, String str2, String str3, l lVar) {
        str3.getClass();
        this.f77682a = str;
        this.b = str2;
        this.f77683c = str3;
        this.f77684d = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.f77682a.equals(e0Var.f77682a) && Intrinsics.e(this.b, e0Var.b) && Intrinsics.e(this.f77683c, e0Var.f77683c) && this.f77684d.equals(e0Var.f77684d);
    }

    public final int hashCode() {
        int iHashCode = this.f77682a.hashCode() * 31;
        String str = this.b;
        return this.f77684d.hashCode() + defpackage.w.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f77683c);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("RigRestaurantCardDescriptionUiModel(rating=", this.f77682a, ", details=", this.b, ", contentDescription=");
        sbW.append(this.f77683c);
        sbW.append(", ratingAsset=");
        sbW.append(this.f77684d);
        sbW.append(")");
        return sbW.toString();
    }
}
