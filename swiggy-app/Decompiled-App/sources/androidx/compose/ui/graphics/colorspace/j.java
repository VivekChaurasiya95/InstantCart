package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.i0;

/* JADX INFO: loaded from: classes.dex */
public final class j extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f7053d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(long j2, String str, int i2, int i3) {
        super(i2, str, j2);
        this.f7053d = i3;
    }

    @Override // androidx.compose.ui.graphics.colorspace.b
    public final float a(int i2) {
        switch (this.f7053d) {
            case 0:
                return i2 == 0 ? 100.0f : 128.0f;
            default:
                return 2.0f;
        }
    }

    @Override // androidx.compose.ui.graphics.colorspace.b
    public final float b(int i2) {
        switch (this.f7053d) {
            case 0:
                if (i2 == 0) {
                    return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                return -128.0f;
            default:
                return -2.0f;
        }
    }

    @Override // androidx.compose.ui.graphics.colorspace.b
    public final long d(float f2, float f3, float f4) {
        long jFloatToRawIntBits;
        long j2;
        switch (this.f7053d) {
            case 0:
                if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f2 = 0.0f;
                }
                if (f2 > 100.0f) {
                    f2 = 100.0f;
                }
                if (f3 < -128.0f) {
                    f3 = -128.0f;
                }
                if (f3 > 128.0f) {
                    f3 = 128.0f;
                }
                float f5 = (f2 + 16.0f) / 116.0f;
                float f6 = (f3 * 0.002f) + f5;
                float f7 = f6 > 0.20689656f ? f6 * f6 * f6 : (f6 - 0.13793103f) * 0.12841855f;
                float f8 = f5 > 0.20689656f ? f5 * f5 * f5 : (f5 - 0.13793103f) * 0.12841855f;
                float[] fArr = i.f7052e;
                float f9 = f7 * fArr[0];
                float f10 = f8 * fArr[1];
                long jFloatToRawIntBits2 = Float.floatToRawIntBits(f9);
                jFloatToRawIntBits = Float.floatToRawIntBits(f10);
                j2 = jFloatToRawIntBits2 << 32;
                break;
            default:
                if (f2 < -2.0f) {
                    f2 = -2.0f;
                }
                if (f2 > 2.0f) {
                    f2 = 2.0f;
                }
                if (f3 < -2.0f) {
                    f3 = -2.0f;
                }
                float f11 = f3 <= 2.0f ? f3 : 2.0f;
                long jFloatToRawIntBits3 = Float.floatToRawIntBits(f2);
                jFloatToRawIntBits = Float.floatToRawIntBits(f11);
                j2 = jFloatToRawIntBits3 << 32;
                break;
        }
        return j2 | (jFloatToRawIntBits & 4294967295L);
    }

    @Override // androidx.compose.ui.graphics.colorspace.b
    public final float e(float f2, float f3, float f4) {
        switch (this.f7053d) {
            case 0:
                if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f2 = 0.0f;
                }
                if (f2 > 100.0f) {
                    f2 = 100.0f;
                }
                if (f4 < -128.0f) {
                    f4 = -128.0f;
                }
                if (f4 > 128.0f) {
                    f4 = 128.0f;
                }
                float f5 = ((f2 + 16.0f) / 116.0f) - (f4 * 0.005f);
                return (f5 > 0.20689656f ? f5 * f5 * f5 : 0.12841855f * (f5 - 0.13793103f)) * i.f7052e[2];
            default:
                if (f4 < -2.0f) {
                    f4 = -2.0f;
                }
                if (f4 > 2.0f) {
                    return 2.0f;
                }
                return f4;
        }
    }

    @Override // androidx.compose.ui.graphics.colorspace.b
    public final long f(float f2, float f3, float f4, float f5, b bVar) {
        switch (this.f7053d) {
            case 0:
                float[] fArr = i.f7052e;
                float f6 = f2 / fArr[0];
                float f7 = f3 / fArr[1];
                float f8 = f4 / fArr[2];
                float fCbrt = f6 > 0.008856452f ? (float) Math.cbrt(f6) : (f6 * 7.787037f) + 0.13793103f;
                float fCbrt2 = f7 > 0.008856452f ? (float) Math.cbrt(f7) : (f7 * 7.787037f) + 0.13793103f;
                float fCbrt3 = f8 > 0.008856452f ? (float) Math.cbrt(f8) : (f8 * 7.787037f) + 0.13793103f;
                float f9 = (116.0f * fCbrt2) - 16.0f;
                float f10 = (fCbrt - fCbrt2) * 500.0f;
                float f11 = (fCbrt2 - fCbrt3) * 200.0f;
                if (f9 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f9 = 0.0f;
                }
                if (f9 > 100.0f) {
                    f9 = 100.0f;
                }
                if (f10 < -128.0f) {
                    f10 = -128.0f;
                }
                if (f10 > 128.0f) {
                    f10 = 128.0f;
                }
                if (f11 < -128.0f) {
                    f11 = -128.0f;
                }
                return i0.a(f9, f10, f11 <= 128.0f ? f11 : 128.0f, f5, bVar);
            default:
                if (f2 < -2.0f) {
                    f2 = -2.0f;
                }
                if (f2 > 2.0f) {
                    f2 = 2.0f;
                }
                if (f3 < -2.0f) {
                    f3 = -2.0f;
                }
                if (f3 > 2.0f) {
                    f3 = 2.0f;
                }
                if (f4 < -2.0f) {
                    f4 = -2.0f;
                }
                return i0.a(f2, f3, f4 <= 2.0f ? f4 : 2.0f, f5, bVar);
        }
    }
}
