package androidx.navigation;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10952a;
    public h0 b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f10953c = null;

    public f(int i2) {
        this.f10952a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f10952a != fVar.f10952a || !Intrinsics.e(this.b, fVar.b)) {
            return false;
        }
        Bundle bundle = this.f10953c;
        Bundle bundle2 = fVar.f10953c;
        if (Intrinsics.e(bundle, bundle2)) {
            return true;
        }
        return (bundle == null || bundle2 == null || !com.facebook.appevents.codeless.i.q(bundle, bundle2)) ? false : true;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f10952a) * 31;
        h0 h0Var = this.b;
        int iHashCode2 = iHashCode + (h0Var != null ? h0Var.hashCode() : 0);
        Bundle bundle = this.f10953c;
        if (bundle != null) {
            return com.facebook.appevents.codeless.i.r(bundle) + (iHashCode2 * 31);
        }
        return iHashCode2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(f.class.getSimpleName());
        sb.append("(0x");
        sb.append(Integer.toHexString(this.f10952a));
        sb.append(")");
        if (this.b != null) {
            sb.append(" navOptions=");
            sb.append(this.b);
        }
        return sb.toString();
    }
}
