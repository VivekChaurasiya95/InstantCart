package in.swiggy.android.payment;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61749a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f61750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f61751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f61752e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f61753f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f61754g;

    public /* synthetic */ h(String str, String str2, int i2, String str3, boolean z, String str4, String str5) {
        this(str, str2, str3, str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? true : z, new i(false, "", ""));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f61749a, hVar.f61749a) && Intrinsics.e(this.b, hVar.b) && Intrinsics.e(this.f61750c, hVar.f61750c) && Intrinsics.e(this.f61751d, hVar.f61751d) && Intrinsics.e(this.f61752e, hVar.f61752e) && this.f61753f == hVar.f61753f && Intrinsics.e(this.f61754g, hVar.f61754g);
    }

    public final int hashCode() {
        int iHashCode = this.f61749a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f61750c;
        int iB = w.b((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f61751d);
        String str3 = this.f61752e;
        return this.f61754g.hashCode() + w.c((iB + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.f61753f);
    }

    public final String toString() {
        StringBuilder sbW = w.w("WalletData(walletCode=", this.f61749a, ", balance=", this.b, ", number=");
        androidx.compose.ui.unit.a.z(sbW, this.f61750c, ", displayName=", this.f61751d, ", status=");
        androidx.compose.ui.unit.a.A(sbW, this.f61752e, ", addMoneyAllowed=", this.f61753f, ", walletMetadata=");
        sbW.append(this.f61754g);
        sbW.append(")");
        return sbW.toString();
    }

    public h(String str, String str2, String str3, String str4, String str5, boolean z, i iVar) {
        this.f61749a = str;
        this.b = str2;
        this.f61750c = str3;
        this.f61751d = str4;
        this.f61752e = str5;
        this.f61753f = z;
        this.f61754g = iVar;
    }
}
