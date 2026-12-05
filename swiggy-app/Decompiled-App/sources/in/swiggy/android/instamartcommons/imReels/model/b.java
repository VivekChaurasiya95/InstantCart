package in.swiggy.android.instamartcommons.imReels.model;

import in.swiggy.android.tejas.im.configs.n;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f55181a;

    public b(n nVar) {
        this.f55181a = nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.f55181a, ((b) obj).f55181a);
    }

    public final int hashCode() {
        n nVar = this.f55181a;
        if (nVar == null) {
            return 0;
        }
        return nVar.hashCode();
    }

    public final String toString() {
        return "OnPageLoaded(reelPageConfig=" + this.f55181a + ")";
    }
}
