package in.swiggy.android.widget.stacked.widget.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78478a;

    public j(String str) {
        str.getClass();
        this.f78478a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && Intrinsics.e(this.f78478a, ((j) obj).f78478a);
    }

    public final int hashCode() {
        return this.f78478a.hashCode();
    }

    public final String toString() {
        return w.D("RetryTabLoad(tabId=", this.f78478a, ")");
    }
}
