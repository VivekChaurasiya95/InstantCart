package in.swiggy.dls.im.componentkit.models;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f84217a;
    public final int b;

    public /* synthetic */ e(int i2) {
        this((i2 & 1) == 0 ? 0 : 1, 0);
    }

    public static e a(e eVar, int i2) {
        int i3 = eVar.f84217a;
        eVar.getClass();
        return new e(i3, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f84217a == eVar.f84217a && this.b == eVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f84217a) * 31);
    }

    public final String toString() {
        return w.l("StrokeStyle(width=", ", color=", this.f84217a, this.b, ")");
    }

    public e(int i2, int i3) {
        this.f84217a = i2;
        this.b = i3;
    }
}
