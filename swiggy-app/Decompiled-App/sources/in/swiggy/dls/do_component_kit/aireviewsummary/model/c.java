package in.swiggy.dls.do_component_kit.aireviewsummary.model;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f82342a;
    public final int b;

    public c(int i2, int i3) {
        this.f82342a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f82342a == cVar.f82342a && this.b == cVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f82342a) * 31);
    }

    public final String toString() {
        return w.l("ItemStyleDataModel(widthPx=", ", heightPx=", this.f82342a, this.b, ")");
    }
}
