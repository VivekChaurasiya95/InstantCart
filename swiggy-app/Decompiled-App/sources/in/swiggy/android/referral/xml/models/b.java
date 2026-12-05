package in.swiggy.android.referral.xml.models;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.composer.feature.referral.data.d1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d1 f62686a;
    public final in.swiggy.android.referral.xml.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f62687c;

    public b(d1 d1Var, in.swiggy.android.referral.xml.c cVar, int i2) {
        this.f62686a = d1Var;
        this.b = cVar;
        this.f62687c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (Intrinsics.e(this.f62686a, bVar.f62686a) && this.b == bVar.b && this.f62687c == bVar.f62687c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        d1 d1Var = this.f62686a;
        int iHashCode = d1Var == null ? 0 : d1Var.hashCode();
        return Integer.hashCode(this.f62687c) + ((this.b.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReferralErrorDataModel(errorData=");
        sb.append(this.f62686a);
        sb.append(", onBackClicked=");
        sb.append(this.b);
        sb.append(", statusBarHeight=");
        return l.r(sb, this.f62687c, ")");
    }
}
