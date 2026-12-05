package androidx.compose.foundation.text.selection;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f5214a;
    public final s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5215c;

    public t(s sVar, s sVar2, boolean z) {
        this.f5214a = sVar;
        this.b = sVar2;
        this.f5215c = z;
    }

    public static t a(t tVar, s sVar, s sVar2, boolean z, int i2) {
        if ((i2 & 1) != 0) {
            sVar = tVar.f5214a;
        }
        if ((i2 & 2) != 0) {
            sVar2 = tVar.b;
        }
        tVar.getClass();
        return new t(sVar, sVar2, z);
    }

    public final s b() {
        return this.b;
    }

    public final s c() {
        return this.f5214a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return Intrinsics.e(this.f5214a, tVar.f5214a) && Intrinsics.e(this.b, tVar.b) && this.f5215c == tVar.f5215c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f5215c) + ((this.b.hashCode() + (this.f5214a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Selection(start=");
        sb.append(this.f5214a);
        sb.append(", end=");
        sb.append(this.b);
        sb.append(", handlesCrossed=");
        return androidx.camera.camera2.internal.l.x(sb, this.f5215c, ')');
    }
}
