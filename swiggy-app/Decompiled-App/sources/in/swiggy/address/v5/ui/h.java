package in.swiggy.address.v5.ui;

import defpackage.w;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29055a;

    public h(String str) {
        this.f29055a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && this.f29055a.equals(((h) obj).f29055a);
    }

    public final int hashCode() {
        return this.f29055a.hashCode();
    }

    public final String toString() {
        return w.D("DistanceNudgeState(distance=", this.f29055a, ")");
    }
}
