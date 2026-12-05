package androidx.compose.ui.unit;

/* JADX INFO: loaded from: classes.dex */
public interface d {
    default long B(float f2) {
        return p(o0(f2));
    }

    default int B0(long j2) {
        return Math.round(U(j2));
    }

    default long H0(long j2) {
        if (j2 == 9205357640488583168L) {
            return 9205357640488583168L;
        }
        float fV0 = v0(i.b(j2));
        float fV1 = v0(i.a(j2));
        return (((long) Float.floatToRawIntBits(fV0)) << 32) | (((long) Float.floatToRawIntBits(fV1)) & 4294967295L);
    }

    default int S(float f2) {
        float fV0 = v0(f2);
        if (Float.isInfinite(fV0)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fV0);
    }

    default float U(long j2) {
        if (!p.a(o.b(j2), 4294967296L)) {
            j.b("Only Sp can convert to Px");
        }
        return v0(v(j2));
    }

    float l0();

    default float n0(int i2) {
        return i2 / l0();
    }

    default float o0(float f2) {
        return f2 / l0();
    }

    default long p(float f2) {
        float[] fArr = androidx.compose.ui.unit.fontscaling.b.f8726a;
        if (s0() < 1.03f) {
            return com.google.android.gms.dynamite.f.F0(4294967296L, f2 / s0());
        }
        androidx.compose.ui.unit.fontscaling.a aVarA = androidx.compose.ui.unit.fontscaling.b.a(s0());
        return com.google.android.gms.dynamite.f.F0(4294967296L, aVarA != null ? aVarA.convertDpToSp(f2) : f2 / s0());
    }

    default long q(long j2) {
        if (j2 != 9205357640488583168L) {
            return com.facebook.appevents.j.b(o0(Float.intBitsToFloat((int) (j2 >> 32))), o0(Float.intBitsToFloat((int) (j2 & 4294967295L))));
        }
        return 9205357640488583168L;
    }

    float s0();

    default float v(long j2) {
        if (!p.a(o.b(j2), 4294967296L)) {
            j.b("Only Sp can convert to Px");
        }
        float[] fArr = androidx.compose.ui.unit.fontscaling.b.f8726a;
        if (s0() < 1.03f) {
            return s0() * o.c(j2);
        }
        androidx.compose.ui.unit.fontscaling.a aVarA = androidx.compose.ui.unit.fontscaling.b.a(s0());
        if (aVarA != null) {
            return aVarA.convertSpToDp(o.c(j2));
        }
        return s0() * o.c(j2);
    }

    default float v0(float f2) {
        return l0() * f2;
    }

    default long z(int i2) {
        return p(n0(i2));
    }
}
