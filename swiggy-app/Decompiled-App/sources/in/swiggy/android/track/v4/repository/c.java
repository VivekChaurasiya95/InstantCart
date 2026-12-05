package in.swiggy.android.track.v4.repository;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66963a;

    public c(String str) {
        this.f66963a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f66963a, ((c) obj).f66963a);
    }

    public final int hashCode() {
        String str = this.f66963a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return w.D("Success(toastMessage=", this.f66963a, ")");
    }
}
