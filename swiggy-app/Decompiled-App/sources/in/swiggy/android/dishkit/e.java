package in.swiggy.android.dishkit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f43869a;

    public e(String str) {
        str.getClass();
        this.f43869a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.f43869a, ((e) obj).f43869a);
    }

    public final int hashCode() {
        return Integer.hashCode(0) + (this.f43869a.hashCode() * 31);
    }

    public final String toString() {
        return defpackage.w.D("ShowSnackBar(text=", this.f43869a, ", duration=0)");
    }
}
