package androidx.compose.runtime.composer.gapbuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends in.swiggy.android.discovery.viewmodels.l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.discovery.viewmodels.l f6383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6384d;

    public f(in.swiggy.android.discovery.viewmodels.l lVar, int i2) {
        this.f6383c = lVar;
        this.f6384d = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return fVar.f6383c.equals(this.f6383c) && fVar.f6384d == this.f6384d;
    }

    public final int hashCode() {
        return this.f6383c.hashCode() + (this.f6384d * 31);
    }
}
