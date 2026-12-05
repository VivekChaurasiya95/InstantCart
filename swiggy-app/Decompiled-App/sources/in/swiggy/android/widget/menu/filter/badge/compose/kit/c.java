package in.swiggy.android.widget.menu.filter.badge.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75249a;

    public c(String str) {
        this.f75249a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f75249a, ((c) obj).f75249a);
    }

    public final int hashCode() {
        String str = this.f75249a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return w.D("DismissTooltip(filterId=", this.f75249a, ")");
    }
}
