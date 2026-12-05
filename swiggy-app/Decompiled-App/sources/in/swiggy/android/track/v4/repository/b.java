package in.swiggy.android.track.v4.repository;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66962a;

    public b(String str) {
        this.f66962a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.f66962a, ((b) obj).f66962a);
    }

    public final int hashCode() {
        String str = this.f66962a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return w.D("Failure(message=", this.f66962a, ")");
    }
}
