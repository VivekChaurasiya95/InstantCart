package androidx.camera.core.processing.util;

import android.graphics.Rect;
import android.util.Size;
import defpackage.w;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f1827a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f1829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Size f1830e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1831f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f1832g;

    public b(UUID uuid, int i2, int i3, Rect rect, Size size, int i4, boolean z) {
        if (uuid == null) {
            com.google.gson.internal.c.s("Null getUuid");
            throw null;
        }
        this.f1827a = uuid;
        this.b = i2;
        this.f1828c = i3;
        if (rect == null) {
            com.google.gson.internal.c.s("Null getCropRect");
            throw null;
        }
        this.f1829d = rect;
        if (size == null) {
            com.google.gson.internal.c.s("Null getSize");
            throw null;
        }
        this.f1830e = size;
        this.f1831f = i4;
        this.f1832g = z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f1827a.equals(bVar.f1827a) && this.b == bVar.b && this.f1828c == bVar.f1828c && this.f1829d.equals(bVar.f1829d) && this.f1830e.equals(bVar.f1830e) && this.f1831f == bVar.f1831f && this.f1832g == bVar.f1832g;
    }

    public final int hashCode() {
        return (((this.f1832g ? 1231 : 1237) ^ ((((((((((((this.f1827a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.f1828c) * 1000003) ^ this.f1829d.hashCode()) * 1000003) ^ this.f1830e.hashCode()) * 1000003) ^ this.f1831f) * 1000003)) * 1000003) ^ 1237;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OutConfig{getUuid=");
        sb.append(this.f1827a);
        sb.append(", getTargets=");
        sb.append(this.b);
        sb.append(", getFormat=");
        sb.append(this.f1828c);
        sb.append(", getCropRect=");
        sb.append(this.f1829d);
        sb.append(", getSize=");
        sb.append(this.f1830e);
        sb.append(", getRotationDegrees=");
        sb.append(this.f1831f);
        sb.append(", isMirroring=");
        return w.q(sb, this.f1832g, ", shouldRespectInputCropRect=false}");
    }
}
