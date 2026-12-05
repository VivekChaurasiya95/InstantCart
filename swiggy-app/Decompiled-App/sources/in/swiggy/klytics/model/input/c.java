package in.swiggy.klytics.model.input;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f84629a;
    public final f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f84630c;

    public c(b bVar, f fVar, g gVar) {
        this.f84629a = bVar;
        this.b = fVar;
        this.f84630c = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f84629a.equals(cVar.f84629a) && this.b.equals(cVar.b) && this.f84630c.equals(cVar.f84630c);
    }

    public final int hashCode() {
        return this.f84630c.hashCode() + w.c(((this.f84629a.hashCode() * 31) - 1860961176) * 31, 31, true);
    }

    public final String toString() {
        return "AnalyticsConfig(staticAppData=" + this.f84629a + ", gtmSequenceNumberKey=gtm_sequence_number, gtmConfig=" + this.b + ", swiggylyticsConfig=" + this.f84630c + ')';
    }
}
