package coil.size;

import in.swiggy.android.discovery.viewmodels.l;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13397c;

    public a(int i2) {
        this.f13397c = i2;
        if (i2 > 0) {
            return;
        }
        com.google.gson.internal.c.t("px must be > 0.");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return this.f13397c == ((a) obj).f13397c;
        }
        return false;
    }

    public final int hashCode() {
        return this.f13397c;
    }

    public final String toString() {
        return String.valueOf(this.f13397c);
    }
}
