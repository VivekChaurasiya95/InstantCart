package androidx.compose.ui.unit;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes.dex */
public final class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8723a;
    public final float b;

    public e(float f2, float f3) {
        this.f8723a = f2;
        this.b = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Float.compare(this.f8723a, eVar.f8723a) == 0 && Float.compare(this.b, eVar.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.f8723a) * 31);
    }

    @Override // androidx.compose.ui.unit.d
    public final float l0() {
        return this.f8723a;
    }

    @Override // androidx.compose.ui.unit.d
    public final float s0() {
        return this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DensityImpl(density=");
        sb.append(this.f8723a);
        sb.append(", fontScale=");
        return a1.k(sb, this.b, ')');
    }
}
