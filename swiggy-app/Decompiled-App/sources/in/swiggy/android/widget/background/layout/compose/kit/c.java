package in.swiggy.android.widget.background.layout.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69014a;

    public c(String str) {
        str.getClass();
        this.f69014a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f69014a, ((c) obj).f69014a);
    }

    public final int hashCode() {
        return this.f69014a.hashCode();
    }

    public final String toString() {
        return w.D("Lottie(url=", this.f69014a, ")");
    }
}
