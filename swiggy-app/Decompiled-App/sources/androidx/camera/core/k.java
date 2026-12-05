package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f1701a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Matrix f1704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f1705f;

    public k(Rect rect, int i2, int i3, boolean z, Matrix matrix, boolean z2) {
        if (rect == null) {
            com.google.gson.internal.c.s("Null getCropRect");
            throw null;
        }
        this.f1701a = rect;
        this.b = i2;
        this.f1702c = i3;
        this.f1703d = z;
        if (matrix == null) {
            com.google.gson.internal.c.s("Null getSensorToBufferTransform");
            throw null;
        }
        this.f1704e = matrix;
        this.f1705f = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (this.f1701a.equals(kVar.f1701a) && this.b == kVar.b && this.f1702c == kVar.f1702c && this.f1703d == kVar.f1703d && this.f1704e.equals(kVar.f1704e) && this.f1705f == kVar.f1705f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((this.f1701a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.f1702c) * 1000003) ^ (this.f1703d ? 1231 : 1237)) * 1000003) ^ this.f1704e.hashCode()) * 1000003) ^ (this.f1705f ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransformationInfo{getCropRect=");
        sb.append(this.f1701a);
        sb.append(", getRotationDegrees=");
        sb.append(this.b);
        sb.append(", getTargetRotation=");
        sb.append(this.f1702c);
        sb.append(", hasCameraTransform=");
        sb.append(this.f1703d);
        sb.append(", getSensorToBufferTransform=");
        sb.append(this.f1704e);
        sb.append(", isMirroring=");
        return defpackage.w.q(sb, this.f1705f, "}");
    }
}
