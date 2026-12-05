package in.swiggy.grouporder.states;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class q extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84578a;

    public q(String str) {
        this.f84578a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q) && this.f84578a.equals(((q) obj).f84578a);
    }

    public final int hashCode() {
        return this.f84578a.hashCode();
    }

    public final String toString() {
        return w.D("ShareLinkState(link=", this.f84578a, ")");
    }
}
