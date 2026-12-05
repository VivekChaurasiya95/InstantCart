package in.swiggy.address.searchLocation.sources.data;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28563a;
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28564c;

    public e(int i2, j jVar, String str) {
        this.f28563a = i2;
        this.b = jVar;
        this.f28564c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f28563a == eVar.f28563a && this.b.equals(eVar.b) && this.f28564c.equals(eVar.f28564c);
    }

    public final int hashCode() {
        return this.f28564c.hashCode() + ((this.b.hashCode() + (Integer.hashCode(this.f28563a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KeyedSearchLocationItem(index=");
        sb.append(this.f28563a);
        sb.append(", item=");
        sb.append(this.b);
        sb.append(", key=");
        return l.v(sb, this.f28564c, ")");
    }
}
