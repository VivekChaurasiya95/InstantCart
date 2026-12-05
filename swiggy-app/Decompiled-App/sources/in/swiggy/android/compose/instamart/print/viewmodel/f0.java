package in.swiggy.android.compose.instamart.print.viewmodel;

import com.swiggy.assure.v1.x0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33676a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f33678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f33679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f33680f;

    public f0(String str, String str2, String str3, String str4, boolean z, String str5) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        this.f33676a = str;
        this.b = str2;
        this.f33677c = str3;
        this.f33678d = str4;
        this.f33679e = str5;
        this.f33680f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return Intrinsics.e(this.f33676a, f0Var.f33676a) && Intrinsics.e(this.b, f0Var.b) && Intrinsics.e(this.f33677c, f0Var.f33677c) && Intrinsics.e(this.f33678d, f0Var.f33678d) && Intrinsics.e(this.f33679e, f0Var.f33679e) && this.f33680f == f0Var.f33680f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f33680f) + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(this.f33676a.hashCode() * 31, 31, this.b), 31, this.f33677c), 31, this.f33678d), 31, this.f33679e);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("SelectorOptionUiItem(groupId=", this.f33676a, ", value=", this.b, ", title=");
        androidx.compose.ui.unit.a.z(sbW, this.f33677c, ", subTitle=", this.f33678d, ", iconUrl=");
        return x0.n(sbW, this.f33679e, ", isSelected=", this.f33680f, ")");
    }
}
