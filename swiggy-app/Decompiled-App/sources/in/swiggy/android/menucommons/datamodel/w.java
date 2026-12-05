package in.swiggy.android.menucommons.datamodel;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class w extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56108a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f56109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.menupage.viewmodel.l f56110d;

    public w(String str, String str2, String str3, in.swiggy.android.menupage.viewmodel.l lVar) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f56108a = str;
        this.b = str2;
        this.f56109c = str3;
        this.f56110d = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w) {
            w wVar = (w) obj;
            return Intrinsics.e(this.f56108a, wVar.f56108a) && Intrinsics.e(this.b, wVar.b) && Intrinsics.e(this.f56109c, wVar.f56109c) && this.f56110d == wVar.f56110d;
        }
        return false;
    }

    public final int hashCode() {
        return this.f56110d.hashCode() + defpackage.w.b(defpackage.w.b(this.f56108a.hashCode() * 31, 31, this.b), 31, this.f56109c);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("LaunchJoinGroupCart(groupCartId=", this.f56108a, ", hostName=", this.b, ", restaurantId=");
        sbW.append(this.f56109c);
        sbW.append(", refreshMenu=");
        sbW.append(this.f56110d);
        sbW.append(")");
        return sbW.toString();
    }
}
