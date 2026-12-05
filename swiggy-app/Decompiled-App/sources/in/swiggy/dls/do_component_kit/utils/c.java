package in.swiggy.dls.do_component_kit.utils;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f83263a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f83264c;

    public c(Object obj, int i2, int i3) {
        this.f83263a = obj;
        this.b = i2;
        this.f83264c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f83263a.equals(cVar.f83263a) && this.b == cVar.b && this.f83264c == cVar.f83264c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f83264c) + l.b(this.b, this.f83263a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanInfo(span=");
        sb.append(this.f83263a);
        sb.append(", start=");
        sb.append(this.b);
        sb.append(", end=");
        return l.r(sb, this.f83264c, ")");
    }
}
