package in.swiggy.android.feature.userConsent.ui;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f50545a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f50546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f50547d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f50548e;

    public c(String str, String str2, boolean z, a aVar, boolean z2) {
        this.f50545a = str;
        this.b = str2;
        this.f50546c = z;
        this.f50547d = aVar;
        this.f50548e = z2;
    }

    public static c a(c cVar, boolean z, a aVar, boolean z2, int i2) {
        String str = cVar.f50545a;
        String str2 = cVar.b;
        if ((i2 & 4) != 0) {
            z = cVar.f50546c;
        }
        boolean z3 = z;
        if ((i2 & 8) != 0) {
            aVar = cVar.f50547d;
        }
        a aVar2 = aVar;
        if ((i2 & 16) != 0) {
            z2 = cVar.f50548e;
        }
        cVar.getClass();
        str.getClass();
        str2.getClass();
        return new c(str, str2, z3, aVar2, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f50545a, cVar.f50545a) && Intrinsics.e(this.b, cVar.b) && this.f50546c == cVar.f50546c && Intrinsics.e(this.f50547d, cVar.f50547d) && this.f50548e == cVar.f50548e;
    }

    public final int hashCode() {
        int iC = w.c(w.b(this.f50545a.hashCode() * 31, 31, this.b), 31, this.f50546c);
        a aVar = this.f50547d;
        return Boolean.hashCode(this.f50548e) + ((iC + (aVar == null ? 0 : aVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("UserConsentUiState(userName=", this.f50545a, ", phoneNumber=", this.b, ", currentToggleState=");
        sbW.append(this.f50546c);
        sbW.append(", consentDialogUiState=");
        sbW.append(this.f50547d);
        sbW.append(", isLoading=");
        return w.q(sbW, this.f50548e, ")");
    }
}
