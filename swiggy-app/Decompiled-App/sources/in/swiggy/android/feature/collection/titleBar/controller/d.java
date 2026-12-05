package in.swiggy.android.feature.collection.titleBar.controller;

import in.swiggy.android.dls.titleBar.delegate.ReverseScrollSignal;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReverseScrollSignal f48223a;

    public d(ReverseScrollSignal reverseScrollSignal) {
        reverseScrollSignal.getClass();
        this.f48223a = reverseScrollSignal;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f48223a == ((d) obj).f48223a;
    }

    public final int hashCode() {
        return this.f48223a.hashCode();
    }

    public final String toString() {
        return "ReverseScrollChanged(signal=" + this.f48223a + ")";
    }
}
