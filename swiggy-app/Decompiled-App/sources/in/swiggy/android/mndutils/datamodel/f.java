package in.swiggy.android.mndutils.datamodel;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57120a;

    public f(String str) {
        str.getClass();
        this.f57120a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Intrinsics.e(this.f57120a, ((f) obj).f57120a);
    }

    public final int hashCode() {
        return this.f57120a.hashCode();
    }

    public final String toString() {
        return w.D("Lottie(url=", this.f57120a, ")");
    }
}
