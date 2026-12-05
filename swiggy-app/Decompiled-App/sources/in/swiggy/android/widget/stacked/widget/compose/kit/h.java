package in.swiggy.android.widget.stacked.widget.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78476a;

    public h(String str) {
        str.getClass();
        this.f78476a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && Intrinsics.e(this.f78476a, ((h) obj).f78476a);
    }

    public final int hashCode() {
        return this.f78476a.hashCode();
    }

    public final String toString() {
        return w.D("CtaTap(tabId=", this.f78476a, ")");
    }
}
