package in.swiggy.android.discovery.utils;

import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends in.swiggy.android.widget.list.unserviceable.restaurant.di.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f43213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f43214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f43215e;

    public m(String str, String str2, long j2) {
        this.f43213c = str;
        this.f43214d = str2;
        this.f43215e = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f43213c.equals(mVar.f43213c) && this.f43214d.equals(mVar.f43214d) && this.f43215e == mVar.f43215e;
    }

    public final int hashCode() {
        return Long.hashCode(this.f43215e) + w.b(this.f43213c.hashCode() * 31, 31, this.f43214d);
    }

    public final String toString() {
        return w.i(this.f43215e, ")", w.w("Start(screenName=", this.f43213c, ", stage=", this.f43214d, ", atMs="));
    }
}
