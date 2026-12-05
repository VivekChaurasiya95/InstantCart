package kotlin.ranges;

import androidx.appcompat.widget.a1;
import defpackage.w;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes3.dex */
public class r extends q {
    public static Comparable a(androidx.compose.ui.unit.g gVar, androidx.compose.ui.unit.g gVar2) {
        return gVar.compareTo(gVar2) > 0 ? gVar2 : gVar;
    }

    public static double b(double d2, double d3, double d4) {
        if (d3 <= d4) {
            if (d2 < d3) {
                return d3;
            }
            return d2 > d4 ? d4 : d2;
        }
        StringBuilder sbP = a1.p("Cannot coerce value to an empty range: maximum ", " is less than minimum ", d4);
        sbP.append(d3);
        sbP.append(FilenameUtils.EXTENSION_SEPARATOR);
        throw new IllegalArgumentException(sbP.toString());
    }

    public static float c(float f2, float f3, float f4) {
        if (f3 <= f4) {
            if (f2 < f3) {
                return f3;
            }
            return f2 > f4 ? f4 : f2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f4 + " is less than minimum " + f3 + FilenameUtils.EXTENSION_SEPARATOR);
    }

    public static int d(int i2, int i3, int i4) {
        if (i3 <= i4) {
            if (i2 < i3) {
                return i3;
            }
            return i2 > i4 ? i4 : i2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i4 + " is less than minimum " + i3 + FilenameUtils.EXTENSION_SEPARATOR);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int e(int i2, IntRange intRange) {
        int i3 = intRange.b;
        int i4 = intRange.f87487a;
        if (intRange instanceof g) {
            return ((Number) h(Integer.valueOf(i2), (f) ((g) intRange))).intValue();
        }
        if (!intRange.isEmpty()) {
            if (i2 < Integer.valueOf(i4).intValue()) {
                return Integer.valueOf(i4).intValue();
            }
            return i2 > Integer.valueOf(i3).intValue() ? Integer.valueOf(i3).intValue() : i2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + intRange + FilenameUtils.EXTENSION_SEPARATOR);
    }

    public static long f(long j2, long j3, long j4) {
        if (j3 > j4) {
            com.google.gson.internal.c.t(androidx.activity.a.n(w.s(j4, "Cannot coerce value to an empty range: maximum ", " is less than minimum "), j3, FilenameUtils.EXTENSION_SEPARATOR));
            return 0L;
        }
        if (j2 < j3) {
            return j3;
        }
        return j2 > j4 ? j4 : j2;
    }

    public static Comparable g(Comparable comparable, Comparable comparable2, Comparable comparable3) {
        if (comparable2 == null || comparable3 == null) {
            if (comparable2 != null && comparable.compareTo(comparable2) < 0) {
                return comparable2;
            }
            if (comparable3 != null && comparable.compareTo(comparable3) > 0) {
                return comparable3;
            }
        } else {
            if (comparable2.compareTo(comparable3) > 0) {
                androidx.compose.ui.graphics.a.f(46, "Cannot coerce value to an empty range: maximum ", comparable3, " is less than minimum ", comparable2);
                return null;
            }
            if (comparable.compareTo(comparable2) < 0) {
                return comparable2;
            }
            if (comparable.compareTo(comparable3) > 0) {
                return comparable3;
            }
        }
        return comparable;
    }

    public static Comparable h(Comparable comparable, f fVar) {
        if (fVar.c()) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: " + fVar + FilenameUtils.EXTENSION_SEPARATOR);
        }
        if (!fVar.d(comparable, fVar.b()) || fVar.d(fVar.b(), comparable)) {
            return (!fVar.d(fVar.a(), comparable) || fVar.d(comparable, fVar.a())) ? comparable : fVar.a();
        }
        return fVar.b();
    }

    public static i i(IntRange intRange) {
        h hVar = i.f87486d;
        int i2 = intRange.b;
        int i3 = intRange.f87487a;
        int i4 = -intRange.f87488c;
        hVar.getClass();
        return new i(i2, i3, i4);
    }

    public static i j(int i2, IntRange intRange) {
        intRange.getClass();
        boolean z = i2 > 0;
        Integer numValueOf = Integer.valueOf(i2);
        if (!z) {
            throw new IllegalArgumentException("Step must be positive, was: " + numValueOf + FilenameUtils.EXTENSION_SEPARATOR);
        }
        h hVar = i.f87486d;
        int i3 = intRange.f87487a;
        int i4 = intRange.b;
        if (intRange.f87488c <= 0) {
            i2 = -i2;
        }
        hVar.getClass();
        return new i(i3, i4, i2);
    }

    public static IntRange k(int i2, int i3) {
        if (i3 > Integer.MIN_VALUE) {
            return new IntRange(i2, i3 - 1, 1);
        }
        IntRange.f87476e.getClass();
        return IntRange.f87477f;
    }
}
