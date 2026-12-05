package androidx.compose.ui.graphics;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {
    public static final long b = i0.c(4278190080L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f7007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f7008d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f7009e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f7010f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f7011g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f7012h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f7013i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final long f7014j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final long f7015k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f7016l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7017a;

    static {
        i0.c(4282664004L);
        f7007c = i0.c(4287137928L);
        f7008d = i0.c(4291611852L);
        f7009e = i0.c(4294967295L);
        f7010f = i0.c(4294901760L);
        f7011g = i0.c(4278255360L);
        f7012h = i0.c(4278190335L);
        f7013i = i0.c(4294967040L);
        i0.c(4278255615L);
        i0.c(4294902015L);
        f7014j = i0.b(0);
        float[] fArr = androidx.compose.ui.graphics.colorspace.c.f7030a;
        f7015k = i0.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.ui.graphics.colorspace.c.u);
    }

    public /* synthetic */ a0(long j2) {
        this.f7017a = j2;
    }

    public static final /* synthetic */ a0 a(long j2) {
        return new a0(j2);
    }

    public static final long b(long j2, androidx.compose.ui.graphics.colorspace.b bVar) {
        androidx.compose.ui.graphics.colorspace.f fVarI;
        androidx.compose.ui.graphics.colorspace.b bVarG = g(j2);
        int i2 = bVarG.f7029c;
        int i3 = bVar.f7029c;
        if ((i2 | i3) < 0) {
            fVarI = com.facebook.appevents.f.i(bVarG, bVar);
        } else {
            androidx.collection.b0 b0Var = androidx.compose.ui.graphics.colorspace.g.f7048a;
            int i4 = i2 | (i3 << 6);
            Object objB = b0Var.b(i4);
            if (objB == null) {
                objB = com.facebook.appevents.f.i(bVarG, bVar);
                b0Var.i(i4, objB);
            }
            fVarI = (androidx.compose.ui.graphics.colorspace.f) objB;
        }
        return fVarI.a(j2);
    }

    public static long c(float f2, long j2, int i2) {
        if ((i2 & 1) != 0) {
            f2 = e(j2);
        }
        return i0.a(i(j2), h(j2), f(j2), f2, g(j2));
    }

    public static final boolean d(long j2, long j3) {
        kotlin.u uVar = kotlin.v.b;
        return j2 == j3;
    }

    public static final float e(long j2) {
        float fX;
        float f2;
        long j3 = 63 & j2;
        kotlin.u uVar = kotlin.v.b;
        if (j3 == 0) {
            fX = (float) com.facebook.appevents.internal.e.X((j2 >>> 56) & 255);
            f2 = 255.0f;
        } else {
            fX = (float) com.facebook.appevents.internal.e.X((j2 >>> 6) & 1023);
            f2 = 1023.0f;
        }
        return fX / f2;
    }

    public static final float f(long j2) {
        int i2;
        int i3;
        int i4;
        long j3 = 63 & j2;
        kotlin.u uVar = kotlin.v.b;
        if (j3 == 0) {
            return ((float) com.facebook.appevents.internal.e.X((j2 >>> 32) & 255)) / 255.0f;
        }
        short s = (short) ((j2 >>> 16) & 65535);
        int i5 = Short.MIN_VALUE & s;
        int i6 = ((65535 & s) >>> 10) & 31;
        int i7 = s & 1023;
        if (i6 != 0) {
            int i8 = i7 << 13;
            if (i6 == 31) {
                i2 = 255;
                if (i8 != 0) {
                    i8 |= 4194304;
                }
            } else {
                i2 = i6 + 112;
            }
            int i9 = i2;
            i3 = i8;
            i4 = i9;
        } else {
            if (i7 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i7 + 1056964608) - f0.f7098a;
                return i5 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    public static final androidx.compose.ui.graphics.colorspace.b g(long j2) {
        float[] fArr = androidx.compose.ui.graphics.colorspace.c.f7030a;
        kotlin.u uVar = kotlin.v.b;
        return androidx.compose.ui.graphics.colorspace.c.y[(int) (j2 & 63)];
    }

    public static final float h(long j2) {
        int i2;
        int i3;
        int i4;
        long j3 = 63 & j2;
        kotlin.u uVar = kotlin.v.b;
        if (j3 == 0) {
            return ((float) com.facebook.appevents.internal.e.X((j2 >>> 40) & 255)) / 255.0f;
        }
        short s = (short) ((j2 >>> 32) & 65535);
        int i5 = Short.MIN_VALUE & s;
        int i6 = ((65535 & s) >>> 10) & 31;
        int i7 = s & 1023;
        if (i6 != 0) {
            int i8 = i7 << 13;
            if (i6 == 31) {
                i2 = 255;
                if (i8 != 0) {
                    i8 |= 4194304;
                }
            } else {
                i2 = i6 + 112;
            }
            int i9 = i2;
            i3 = i8;
            i4 = i9;
        } else {
            if (i7 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i7 + 1056964608) - f0.f7098a;
                return i5 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    public static final float i(long j2) {
        int i2;
        int i3;
        int i4;
        long j3 = 63 & j2;
        kotlin.u uVar = kotlin.v.b;
        if (j3 == 0) {
            return ((float) com.facebook.appevents.internal.e.X((j2 >>> 48) & 255)) / 255.0f;
        }
        short s = (short) ((j2 >>> 48) & 65535);
        int i5 = Short.MIN_VALUE & s;
        int i6 = ((65535 & s) >>> 10) & 31;
        int i7 = s & 1023;
        if (i6 != 0) {
            int i8 = i7 << 13;
            if (i6 == 31) {
                i2 = 255;
                if (i8 != 0) {
                    i8 |= 4194304;
                }
            } else {
                i2 = i6 + 112;
            }
            int i9 = i2;
            i3 = i8;
            i4 = i9;
        } else {
            if (i7 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i7 + 1056964608) - f0.f7098a;
                return i5 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    public static String j(long j2) {
        StringBuilder sb = new StringBuilder("Color(");
        sb.append(i(j2));
        sb.append(", ");
        sb.append(h(j2));
        sb.append(", ");
        sb.append(f(j2));
        sb.append(", ");
        sb.append(e(j2));
        sb.append(", ");
        return androidx.camera.camera2.internal.l.t(sb, g(j2).f7028a, ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a0) {
            return this.f7017a == ((a0) obj).f7017a;
        }
        return false;
    }

    public final int hashCode() {
        kotlin.u uVar = kotlin.v.b;
        return Long.hashCode(this.f7017a);
    }

    public final String toString() {
        return j(this.f7017a);
    }
}
