package in.swiggy.dls.common_component_kit.model;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f79647a;
    public final int b;

    public g(int i2, int i3) {
        this.f79647a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f79647a == gVar.f79647a && this.b == gVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f79647a) * 31);
    }

    public final String toString() {
        return w.l("Dimension(width=", ", height=", this.f79647a, this.b, ")");
    }
}
