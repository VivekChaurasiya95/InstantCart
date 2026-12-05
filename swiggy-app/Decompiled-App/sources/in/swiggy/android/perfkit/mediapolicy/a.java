package in.swiggy.android.perfkit.mediapolicy;

import in.swiggy.android.mvvm.viewmodels.y;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f61916a;

    public a(y yVar) {
        this.f61916a = yVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f61916a == ((a) obj).f61916a;
    }

    public final int hashCode() {
        return this.f61916a.hashCode() + (f.f61924a.hashCode() * 31);
    }

    public final String toString() {
        return "Installation(signalProvider=" + f.f61924a + ", configProvider=" + this.f61916a + ")";
    }
}
