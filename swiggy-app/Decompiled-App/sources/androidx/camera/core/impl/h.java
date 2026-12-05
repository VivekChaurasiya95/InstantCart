package androidx.camera.core.impl;

import android.util.Size;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SurfaceConfig$ConfigType f1457a;
    public final SurfaceConfig$ConfigSize b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1458c;

    public h(SurfaceConfig$ConfigType surfaceConfig$ConfigType, SurfaceConfig$ConfigSize surfaceConfig$ConfigSize, long j2) {
        if (surfaceConfig$ConfigType == null) {
            com.google.gson.internal.c.s("Null configType");
            throw null;
        }
        this.f1457a = surfaceConfig$ConfigType;
        if (surfaceConfig$ConfigSize == null) {
            com.google.gson.internal.c.s("Null configSize");
            throw null;
        }
        this.b = surfaceConfig$ConfigSize;
        this.f1458c = j2;
    }

    public static h a(SurfaceConfig$ConfigType surfaceConfig$ConfigType, SurfaceConfig$ConfigSize surfaceConfig$ConfigSize) {
        return new h(surfaceConfig$ConfigType, surfaceConfig$ConfigSize, 0L);
    }

    public static SurfaceConfig$ConfigType b(int i2) {
        if (i2 == 35) {
            return SurfaceConfig$ConfigType.YUV;
        }
        if (i2 == 256) {
            return SurfaceConfig$ConfigType.JPEG;
        }
        if (i2 == 4101) {
            return SurfaceConfig$ConfigType.JPEG_R;
        }
        return i2 == 32 ? SurfaceConfig$ConfigType.RAW : SurfaceConfig$ConfigType.PRIV;
    }

    public static h c(int i2, int i3, Size size, i iVar) {
        SurfaceConfig$ConfigType surfaceConfig$ConfigTypeB = b(i3);
        SurfaceConfig$ConfigSize surfaceConfig$ConfigSize = SurfaceConfig$ConfigSize.NOT_SUPPORT;
        int iA = androidx.camera.core.internal.utils.b.a(size);
        if (i2 == 1) {
            if (iA <= androidx.camera.core.internal.utils.b.a((Size) iVar.b.get(Integer.valueOf(i3)))) {
                surfaceConfig$ConfigSize = SurfaceConfig$ConfigSize.s720p;
            } else if (iA <= androidx.camera.core.internal.utils.b.a((Size) iVar.f1475d.get(Integer.valueOf(i3)))) {
                surfaceConfig$ConfigSize = SurfaceConfig$ConfigSize.s1440p;
            }
        } else if (iA <= androidx.camera.core.internal.utils.b.a(iVar.f1473a)) {
            surfaceConfig$ConfigSize = SurfaceConfig$ConfigSize.VGA;
        } else if (iA <= androidx.camera.core.internal.utils.b.a(iVar.f1474c)) {
            surfaceConfig$ConfigSize = SurfaceConfig$ConfigSize.PREVIEW;
        } else if (iA <= androidx.camera.core.internal.utils.b.a(iVar.f1476e)) {
            surfaceConfig$ConfigSize = SurfaceConfig$ConfigSize.RECORD;
        } else if (iA <= androidx.camera.core.internal.utils.b.a((Size) iVar.f1477f.get(Integer.valueOf(i3)))) {
            surfaceConfig$ConfigSize = SurfaceConfig$ConfigSize.MAXIMUM;
        } else {
            Size size2 = (Size) iVar.f1478g.get(Integer.valueOf(i3));
            if (size2 != null) {
                if (iA <= size2.getHeight() * size2.getWidth()) {
                    surfaceConfig$ConfigSize = SurfaceConfig$ConfigSize.ULTRA_MAXIMUM;
                }
            }
        }
        return a(surfaceConfig$ConfigTypeB, surfaceConfig$ConfigSize);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f1457a.equals(hVar.f1457a) && this.b.equals(hVar.b) && this.f1458c == hVar.f1458c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((this.f1457a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        long j2 = this.f1458c;
        return ((int) ((j2 >>> 32) ^ j2)) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SurfaceConfig{configType=");
        sb.append(this.f1457a);
        sb.append(", configSize=");
        sb.append(this.b);
        sb.append(", streamUseCase=");
        return defpackage.w.i(this.f1458c, "}", sb);
    }
}
