package in.swiggy.android.widget.menu.filter.badge.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75255a;

    public h(String str) {
        str.getClass();
        this.f75255a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && Intrinsics.e(this.f75255a, ((h) obj).f75255a);
    }

    public final int hashCode() {
        return this.f75255a.hashCode();
    }

    public final String toString() {
        return w.D("ShowTextTooltip(filterId=", this.f75255a, ")");
    }
}
