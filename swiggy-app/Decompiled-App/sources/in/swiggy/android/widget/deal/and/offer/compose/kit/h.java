package in.swiggy.android.widget.deal.and.offer.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70099a;

    public h(String str) {
        this.f70099a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && Intrinsics.e(this.f70099a, ((h) obj).f70099a);
    }

    public final int hashCode() {
        String str = this.f70099a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return w.D("NudgeTap(deeplink=", this.f70099a, ")");
    }
}
