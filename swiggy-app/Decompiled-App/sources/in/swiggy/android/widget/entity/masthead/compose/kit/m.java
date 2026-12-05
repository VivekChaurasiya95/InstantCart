package in.swiggy.android.widget.entity.masthead.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f71347a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f71348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f71349d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f71350e;

    public m(String str, String str2, String str3, boolean z, String str4) {
        str4.getClass();
        this.f71347a = str;
        this.b = str2;
        this.f71348c = str3;
        this.f71349d = str4;
        this.f71350e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f71347a, mVar.f71347a) && Intrinsics.e(this.b, mVar.b) && Intrinsics.e(this.f71348c, mVar.f71348c) && Intrinsics.e(this.f71349d, mVar.f71349d) && this.f71350e == mVar.f71350e;
    }

    public final int hashCode() {
        String str = this.f71347a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f71348c;
        return Boolean.hashCode(this.f71350e) + w.b((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.f71349d);
    }

    public final String toString() {
        StringBuilder sbW = w.w("MastheadRatingUi(value=", this.f71347a, ", countText=", this.b, ", logoUrl=");
        androidx.compose.ui.unit.a.z(sbW, this.f71348c, ", bracketName=", this.f71349d, ", isV2Style=");
        return w.q(sbW, this.f71350e, ")");
    }
}
