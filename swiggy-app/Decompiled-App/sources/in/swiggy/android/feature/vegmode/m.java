package in.swiggy.android.feature.vegmode;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f50604a;
    public final Function0 b;

    public m(String str, Function0 function0) {
        str.getClass();
        this.f50604a = str;
        this.b = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f50604a, mVar.f50604a) && this.b.equals(mVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f50604a.hashCode() * 31);
    }

    public final String toString() {
        return "EndTransition(assetId=" + this.f50604a + ", onDismiss=" + this.b + ")";
    }
}
