package in.swiggy.android.feature.vegmode;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f50582a;

    public d(String str) {
        str.getClass();
        this.f50582a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.e(this.f50582a, ((d) obj).f50582a);
    }

    public final int hashCode() {
        return this.f50582a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("DismissWithSelectionState(deeplink=", this.f50582a, ")");
    }
}
