package in.swiggy.android.feature.vegmode;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f50586a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f50587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f50588d;

    public j(String str, String str2, String str3, boolean z) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f50586a = str;
        this.b = str2;
        this.f50587c = z;
        this.f50588d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f50586a, jVar.f50586a) && Intrinsics.e(this.b, jVar.b) && this.f50587c == jVar.f50587c && Intrinsics.e(this.f50588d, jVar.f50588d);
    }

    public final int hashCode() {
        return this.f50588d.hashCode() + defpackage.w.c(defpackage.w.b(this.f50586a.hashCode() * 31, 31, this.b), 31, this.f50587c);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("VegModeOption(text=", this.f50586a, ", deeplink=", this.b, ", isSelected=");
        sbW.append(this.f50587c);
        sbW.append(", transitionAssetId=");
        sbW.append(this.f50588d);
        sbW.append(")");
        return sbW.toString();
    }
}
