package in.swiggy.android.perfkit.mediapolicy;

import com.swiggy.assure.v1.x0;
import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f61918d = new c(true, true, true);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f61919e = new c(false, false, false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f61920f = new c(true, false, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f61921a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f61922c;

    public c(boolean z, boolean z2, boolean z3) {
        this.f61921a = z;
        this.b = z2;
        this.f61922c = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f61921a == cVar.f61921a && this.b == cVar.b && this.f61922c == cVar.f61922c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f61922c) + w.c(Boolean.hashCode(this.f61921a) * 31, 31, this.b);
    }

    public final String toString() {
        return w.q(x0.q("MediaDecision(startCurrent=", ", prepareNext=", ", prefetchToDisk=", this.f61921a, this.b), this.f61922c, ")");
    }
}
