package in.swiggy.android.widget.background.layout.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69029a;

    public h(String str) {
        str.getClass();
        this.f69029a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && Intrinsics.e(this.f69029a, ((h) obj).f69029a);
    }

    public final int hashCode() {
        return this.f69029a.hashCode();
    }

    public final String toString() {
        return w.D("RiveEvent(name=", this.f69029a, ")");
    }
}
