package in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.utility;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65458a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65460d;

    public b(String str, String str2, String str3, String str4) {
        this.f65458a = str;
        this.b = str2;
        this.f65459c = str3;
        this.f65460d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f65458a, bVar.f65458a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f65459c, bVar.f65459c) && Intrinsics.e(this.f65460d, bVar.f65460d);
    }

    public final int hashCode() {
        String str = this.f65458a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f65459c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f65460d;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        return l.w(w.w("LinkAuthorizeResult(status=", this.f65458a, ", authCode=", this.b, ", lwaClientId="), this.f65459c, ", redirectUri=", this.f65460d, ")");
    }
}
