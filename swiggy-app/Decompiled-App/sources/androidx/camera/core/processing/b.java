package androidx.camera.core.processing;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1738a;
    public final androidx.camera.core.impl.utils.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Size f1740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f1741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1742f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Matrix f1743g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.camera.core.impl.m f1744h;

    public b(Object obj, androidx.camera.core.impl.utils.f fVar, int i2, Size size, Rect rect, int i3, Matrix matrix, androidx.camera.core.impl.m mVar) {
        if (obj == null) {
            com.google.gson.internal.c.s("Null data");
            throw null;
        }
        this.f1738a = obj;
        this.b = fVar;
        this.f1739c = i2;
        this.f1740d = size;
        if (rect == null) {
            com.google.gson.internal.c.s("Null cropRect");
            throw null;
        }
        this.f1741e = rect;
        this.f1742f = i3;
        if (matrix == null) {
            com.google.gson.internal.c.s("Null sensorToBufferTransform");
            throw null;
        }
        this.f1743g = matrix;
        if (mVar != null) {
            this.f1744h = mVar;
        } else {
            com.google.gson.internal.c.s("Null cameraCaptureResult");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f1738a.equals(bVar.f1738a)) {
                androidx.camera.core.impl.utils.f fVar = bVar.b;
                androidx.camera.core.impl.utils.f fVar2 = this.b;
                if (fVar2 == null) {
                    if (fVar == null) {
                    }
                } else if (fVar2 != fVar) {
                    return false;
                }
                if (this.f1739c == bVar.f1739c && this.f1740d.equals(bVar.f1740d) && this.f1741e.equals(bVar.f1741e) && this.f1742f == bVar.f1742f && this.f1743g.equals(bVar.f1743g) && this.f1744h.equals(bVar.f1744h)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f1738a.hashCode() ^ 1000003) * 1000003;
        androidx.camera.core.impl.utils.f fVar = this.b;
        return this.f1744h.hashCode() ^ ((((((((((((iHashCode ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003) ^ this.f1739c) * 1000003) ^ this.f1740d.hashCode()) * 1000003) ^ this.f1741e.hashCode()) * 1000003) ^ this.f1742f) * 1000003) ^ this.f1743g.hashCode()) * 1000003);
    }

    public final String toString() {
        return "Packet{data=" + this.f1738a + ", exif=" + this.b + ", format=" + this.f1739c + ", size=" + this.f1740d + ", cropRect=" + this.f1741e + ", rotationDegrees=" + this.f1742f + ", sensorToBufferTransform=" + this.f1743g + ", cameraCaptureResult=" + this.f1744h + "}";
    }
}
