package androidx.camera.core;

import android.graphics.Matrix;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.camera.core.impl.s1 f1320a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Matrix f1322d;

    public f(androidx.camera.core.impl.s1 s1Var, long j2, int i2, Matrix matrix) {
        if (s1Var == null) {
            com.google.gson.internal.c.s("Null tagBundle");
            throw null;
        }
        this.f1320a = s1Var;
        this.b = j2;
        this.f1321c = i2;
        if (matrix != null) {
            this.f1322d = matrix;
        } else {
            com.google.gson.internal.c.s("Null sensorToBufferTransformMatrix");
            throw null;
        }
    }

    @Override // androidx.camera.core.v0
    public final void a(androidx.camera.core.impl.utils.k kVar) {
        kVar.d(this.f1321c);
    }

    @Override // androidx.camera.core.v0
    public final androidx.camera.core.impl.s1 b() {
        return this.f1320a;
    }

    @Override // androidx.camera.core.v0
    public final int c() {
        return this.f1321c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f1320a.equals(fVar.f1320a) && this.b == fVar.b && this.f1321c == fVar.f1321c && this.f1322d.equals(fVar.f1322d)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.v0
    public final long getTimestamp() {
        return this.b;
    }

    public final int hashCode() {
        int iHashCode = (this.f1320a.hashCode() ^ 1000003) * 1000003;
        long j2 = this.b;
        return this.f1322d.hashCode() ^ ((((iHashCode ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.f1321c) * 1000003);
    }

    public final String toString() {
        return "ImmutableImageInfo{tagBundle=" + this.f1320a + ", timestamp=" + this.b + ", rotationDegrees=" + this.f1321c + ", sensorToBufferTransformMatrix=" + this.f1322d + "}";
    }
}
