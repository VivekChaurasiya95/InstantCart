package in.swiggy.android.dls.compose.superbutton;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends _COROUTINE.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f44512e;

    public o(String str) {
        this.f44512e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && Intrinsics.e(this.f44512e, ((o) obj).f44512e);
    }

    public final int hashCode() {
        String str = this.f44512e;
        return (str == null ? 0 : str.hashCode()) * 31;
    }

    public final String toString() {
        return defpackage.w.D("FullWidth(subLabel=", this.f44512e, ", strikeThroughSubLabelPrefix=null)");
    }
}
