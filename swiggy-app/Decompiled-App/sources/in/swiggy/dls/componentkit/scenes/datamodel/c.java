package in.swiggy.dls.componentkit.scenes.datamodel;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f81955a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f81956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f81957d;

    public c(long j2, e eVar, float f2, a aVar) {
        this.f81955a = j2;
        this.b = eVar;
        this.f81956c = f2;
        this.f81957d = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f81955a == cVar.f81955a && this.b.equals(cVar.b) && Float.compare(this.f81956c, cVar.f81956c) == 0 && this.f81957d.equals(cVar.f81957d);
    }

    public final int hashCode() {
        return this.f81957d.hashCode() + a1.c(this.f81956c, (this.b.hashCode() + (Long.hashCode(this.f81955a) * 31)) * 961, 31);
    }

    public final String toString() {
        return "CountDownTimer(startTime=" + this.f81955a + ", countTimerStyle=" + this.b + ", analytics=null, itemSpacing=" + this.f81956c + ", containerStyle=" + this.f81957d + ")";
    }
}
