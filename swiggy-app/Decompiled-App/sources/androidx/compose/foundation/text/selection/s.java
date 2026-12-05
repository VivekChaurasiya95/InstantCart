package androidx.compose.foundation.text.selection;

import androidx.compose.ui.text.style.ResolvedTextDirection;

/* JADX INFO: loaded from: classes3.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ResolvedTextDirection f5211a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5212c;

    public s(ResolvedTextDirection resolvedTextDirection, int i2, long j2) {
        this.f5211a = resolvedTextDirection;
        this.b = i2;
        this.f5212c = j2;
    }

    public final int a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f5211a == sVar.f5211a && this.b == sVar.b && this.f5212c == sVar.f5212c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f5212c) + androidx.camera.camera2.internal.l.b(this.b, this.f5211a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnchorInfo(direction=");
        sb.append(this.f5211a);
        sb.append(", offset=");
        sb.append(this.b);
        sb.append(", selectableId=");
        return androidx.activity.a.n(sb, this.f5212c, ')');
    }
}
