package in.swiggy.android.widget.stacked.widget.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class m implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78481a;

    public m(String str) {
        str.getClass();
        this.f78481a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && Intrinsics.e(this.f78481a, ((m) obj).f78481a);
    }

    public final int hashCode() {
        return this.f78481a.hashCode();
    }

    public final String toString() {
        return w.D("TabVisible(tabId=", this.f78481a, ")");
    }
}
