package in.swiggy.koordinates.compass.core.dataModels;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84868a;

    public l(String str) {
        str.getClass();
        this.f84868a = str;
    }

    public final String a() {
        return this.f84868a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && Intrinsics.e(this.f84868a, ((l) obj).f84868a);
    }

    public final int hashCode() {
        return this.f84868a.hashCode();
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.t(new StringBuilder("Address(id="), this.f84868a, ')');
    }
}
