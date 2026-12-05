package in.swiggy.android.imCart.operations;

import defpackage.w;
import in.swiggy.android.imCart.data.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52412a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f52413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FreebieType f52414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f52415e;

    public c(String str, String str2, String str3, FreebieType freebieType, l lVar) {
        str.getClass();
        freebieType.getClass();
        this.f52412a = str;
        this.b = str2;
        this.f52413c = str3;
        this.f52414d = freebieType;
        this.f52415e = lVar;
    }

    public final l a() {
        return this.f52415e;
    }

    public final String b() {
        return this.f52413c;
    }

    public final String c() {
        return this.f52412a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f52412a, cVar.f52412a) && this.b.equals(cVar.b) && Intrinsics.e(this.f52413c, cVar.f52413c) && this.f52414d == cVar.f52414d && this.f52415e.equals(cVar.f52415e);
    }

    public final int hashCode() {
        int iB = w.b(this.f52412a.hashCode() * 31, 31, this.b);
        String str = this.f52413c;
        return this.f52415e.hashCode() + ((this.f52414d.hashCode() + ((iB + (str == null ? 0 : str.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ClaimFreebie(spinId=", this.f52412a, ", offerId=", this.b, ", screenName=");
        sbW.append(this.f52413c);
        sbW.append(", freebieType=");
        sbW.append(this.f52414d);
        sbW.append(", optimisticEntry=");
        sbW.append(this.f52415e);
        sbW.append(")");
        return sbW.toString();
    }
}
