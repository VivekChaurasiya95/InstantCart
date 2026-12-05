package in.swiggy.android.menucommons.datamodel;

import in.swiggy.android.tejas.feature.egregiouscart.model.EgregiousCartComms;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class t extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EgregiousCartComms f56098a;

    public t(EgregiousCartComms egregiousCartComms) {
        this.f56098a = egregiousCartComms;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && Intrinsics.e(this.f56098a, ((t) obj).f56098a);
    }

    public final int hashCode() {
        EgregiousCartComms egregiousCartComms = this.f56098a;
        if (egregiousCartComms == null) {
            return 0;
        }
        return egregiousCartComms.hashCode();
    }

    public final String toString() {
        return "LaunchEgregiousCartHalfCard(egregiousCartComms=" + this.f56098a + ")";
    }
}
