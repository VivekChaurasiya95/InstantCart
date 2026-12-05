package in.swiggy.android.dls.textview;

/* JADX INFO: loaded from: classes6.dex */
public final class k {
    public static j a(float f2, float f3, float f4, float f5, float f6) {
        if (f2 < 1.0f) {
            f2 = 1.0f;
        }
        if (f3 < 1.0f) {
            f3 = 1.0f;
        }
        double radians = Math.toRadians(f4);
        float fCos = (float) Math.cos(radians);
        float fSin = (float) Math.sin(radians);
        float fAbs = (Math.abs(fSin) * f3) + (Math.abs(fCos) * f2);
        float f7 = (f2 / 2.0f) + f5;
        float f8 = (f3 / 2.0f) + f6;
        float f9 = fAbs / 2.0f;
        float f10 = fCos * f9;
        float f11 = f9 * fSin;
        return new j(f7 - f10, f8 - f11, f7 + f10, f8 + f11);
    }
}
