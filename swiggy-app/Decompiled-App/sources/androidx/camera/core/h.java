package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Size f1327a;
    public final Rect b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.camera.core.impl.v f1328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f1330e;

    public h(Size size, Rect rect, androidx.camera.core.impl.v vVar, int i2, boolean z) {
        if (size == null) {
            com.google.gson.internal.c.s("Null inputSize");
            throw null;
        }
        this.f1327a = size;
        if (rect == null) {
            com.google.gson.internal.c.s("Null inputCropRect");
            throw null;
        }
        this.b = rect;
        this.f1328c = vVar;
        this.f1329d = i2;
        this.f1330e = z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f1327a.equals(hVar.f1327a) && this.b.equals(hVar.b)) {
                androidx.camera.core.impl.v vVar = hVar.f1328c;
                androidx.camera.core.impl.v vVar2 = this.f1328c;
                if (vVar2 != null ? vVar2.equals(vVar) : vVar == null) {
                    if (this.f1329d == hVar.f1329d && this.f1330e == hVar.f1330e) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((this.f1327a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        androidx.camera.core.impl.v vVar = this.f1328c;
        return (this.f1330e ? 1231 : 1237) ^ ((((iHashCode ^ (vVar == null ? 0 : vVar.hashCode())) * 1000003) ^ this.f1329d) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CameraInputInfo{inputSize=");
        sb.append(this.f1327a);
        sb.append(", inputCropRect=");
        sb.append(this.b);
        sb.append(", cameraInternal=");
        sb.append(this.f1328c);
        sb.append(", rotationDegrees=");
        sb.append(this.f1329d);
        sb.append(", mirroring=");
        return defpackage.w.q(sb, this.f1330e, "}");
    }
}
