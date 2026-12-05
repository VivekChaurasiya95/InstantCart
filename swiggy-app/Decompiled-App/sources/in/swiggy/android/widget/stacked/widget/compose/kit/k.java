package in.swiggy.android.widget.stacked.widget.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78479a;

    public k(String str) {
        str.getClass();
        this.f78479a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && Intrinsics.e(this.f78479a, ((k) obj).f78479a);
    }

    public final int hashCode() {
        return this.f78479a.hashCode();
    }

    public final String toString() {
        return w.D("TabHeaderActionTap(tabId=", this.f78479a, ")");
    }
}
