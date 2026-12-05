package in.swiggy.android.discovery.utils;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends in.swiggy.android.widget.list.unserviceable.restaurant.di.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f43210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f43211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f43212e;

    public l(String str, String str2, long j2) {
        str.getClass();
        this.f43210c = str;
        this.f43211d = str2;
        this.f43212e = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f43210c, lVar.f43210c) && this.f43211d.equals(lVar.f43211d) && this.f43212e == lVar.f43212e;
    }

    public final int hashCode() {
        return Long.hashCode(this.f43212e) + w.b(this.f43210c.hashCode() * 31, 31, this.f43211d);
    }

    public final String toString() {
        return w.i(this.f43212e, ")", w.w("End(screenName=", this.f43210c, ", stage=", this.f43211d, ", atMs="));
    }
}
