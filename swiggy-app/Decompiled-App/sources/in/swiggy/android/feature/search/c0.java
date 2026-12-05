package in.swiggy.android.feature.search;

import in.swiggy.android.searchutils.SRPSourceScreen;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f50183a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SRPSourceScreen f50184c;

    public c0(String str, String str2, SRPSourceScreen sRPSourceScreen) {
        str.getClass();
        str2.getClass();
        sRPSourceScreen.getClass();
        this.f50183a = str;
        this.b = str2;
        this.f50184c = sRPSourceScreen;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return Intrinsics.e(this.f50183a, c0Var.f50183a) && Intrinsics.e(this.b, c0Var.b) && this.f50184c == c0Var.f50184c;
    }

    public final int hashCode() {
        return this.f50184c.hashCode() + defpackage.w.b(this.f50183a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("PendingKeyboardSearch(query=", this.f50183a, ", randomTrackingId=", this.b, ", searchSource=");
        sbW.append(this.f50184c);
        sbW.append(")");
        return sbW.toString();
    }
}
