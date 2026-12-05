package in.swiggy.android.widget.stacked.widget.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78480a;

    public l(String str) {
        str.getClass();
        this.f78480a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && Intrinsics.e(this.f78480a, ((l) obj).f78480a);
    }

    public final int hashCode() {
        return this.f78480a.hashCode();
    }

    public final String toString() {
        return w.D("TabSelect(tabId=", this.f78480a, ")");
    }
}
