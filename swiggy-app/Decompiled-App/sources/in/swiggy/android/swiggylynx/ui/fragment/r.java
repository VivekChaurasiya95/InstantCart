package in.swiggy.android.swiggylynx.ui.fragment;

import defpackage.w;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65984a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f65985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f65986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LynxTransactionType f65987e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f65988f;

    public r(String str, String str2, Map map, boolean z, LynxTransactionType lynxTransactionType, String str3) {
        str.getClass();
        lynxTransactionType.getClass();
        this.f65984a = str;
        this.b = str2;
        this.f65985c = map;
        this.f65986d = z;
        this.f65987e = lynxTransactionType;
        this.f65988f = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.e(this.f65984a, rVar.f65984a) && Intrinsics.e(this.b, rVar.b) && Intrinsics.e(this.f65985c, rVar.f65985c) && this.f65986d == rVar.f65986d && this.f65987e == rVar.f65987e && Intrinsics.e(this.f65988f, rVar.f65988f);
    }

    public final int hashCode() {
        int iHashCode = (this.f65987e.hashCode() + w.c(androidx.activity.a.d(this.f65985c, w.b(this.f65984a.hashCode() * 31, 31, this.b), 31), 961, this.f65986d)) * 31;
        String str = this.f65988f;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = w.w("LynxWebViewConfig(url=", this.f65984a, ", webFlow=", this.b, ", headers=");
        sbW.append(this.f65985c);
        sbW.append(", clearHistory=");
        sbW.append(this.f65986d);
        sbW.append(", title=null, transactionType=");
        sbW.append(this.f65987e);
        sbW.append(", backClickUrl=");
        sbW.append(this.f65988f);
        sbW.append(")");
        return sbW.toString();
    }
}
