package in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup;

import defpackage.w;

/* JADX INFO: loaded from: classes7.dex */
public final class e {
    private final int count;
    private final int durationInDays;

    public e(int i2, int i3) {
        this.count = i2;
        this.durationInDays = i3;
    }

    public final int a() {
        return this.count;
    }

    public final int b() {
        return this.durationInDays;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.count == eVar.count && this.durationInDays == eVar.durationInDays;
    }

    public final int hashCode() {
        return Integer.hashCode(this.durationInDays) + (Integer.hashCode(this.count) * 31);
    }

    public final String toString() {
        return w.l("Frequency(count=", ", durationInDays=", this.count, this.durationInDays, ")");
    }
}
