package in.swiggy.android.feature.vegmode;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f50584a;

    public h(String str) {
        str.getClass();
        this.f50584a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && Intrinsics.e(this.f50584a, ((h) obj).f50584a);
    }

    public final int hashCode() {
        return this.f50584a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("FetchDataBasisOnSelection(deeplink=", this.f50584a, ")");
    }
}
