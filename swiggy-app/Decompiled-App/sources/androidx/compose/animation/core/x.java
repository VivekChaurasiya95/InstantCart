package androidx.compose.animation.core;

import com.google.mlkit.genai.common.GenAiException;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2692a;

    @Override // androidx.compose.animation.core.w
    public final float a(float f2) {
        float f3;
        float f4;
        switch (this.f2692a) {
            case 0:
                if (f2 < 0.36363637f) {
                    return 7.5625f * f2 * f2;
                }
                if (f2 < 0.72727275f) {
                    float f5 = f2 - 0.54545456f;
                    f3 = 7.5625f * f5 * f5;
                    f4 = 0.75f;
                } else if (f2 < 0.90909094f) {
                    float f6 = f2 - 0.8181818f;
                    f3 = 7.5625f * f6 * f6;
                    f4 = 0.9375f;
                } else {
                    float f7 = f2 - 0.95454544f;
                    f3 = 7.5625f * f7 * f7;
                    f4 = 0.984375f;
                }
                return f3 + f4;
            case 1:
                return (float) ((Math.cos(((double) (f2 + 1.0f)) * 3.141592653589793d) / 2.0d) + 0.5d);
            case 2:
                return f2 * f2;
            case 3:
                float f8 = 1.0f - f2;
                return 1.0f - (f8 * f8);
            case 4:
                return f2 * f2;
            case 5:
                return (float) ((Math.cos(((double) (f2 + 1.0f)) * 3.141592653589793d) / 2.0d) + 0.5d);
            case 6:
                double d2 = f2;
                return (float) (1.0d - (Math.cos(d2 * 20.0d) * Math.exp((-d2) / 0.2d)));
            case 7:
                return (float) ((1.0d - Math.cos(((double) f2) * 3.141592653589793d)) / 2.0d);
            case 8:
                float f9 = 1.0f - f2;
                return 1.0f - (f9 * f9);
            case 9:
                float f10 = 1.0f - f2;
                return 1.0f - (f10 * f10);
            case 10:
                return f2 * f2;
            case 11:
                float f11 = 1.0f - f2;
                return 1.0f - (f11 * f11);
            case 12:
                float f12 = 1.0f - f2;
                return 1.0f - (f12 * f12);
            case 13:
                return (float) ((Math.cos(((double) (f2 + 1.0f)) * 3.141592653589793d) / 2.0d) + 0.5d);
            case 14:
                return (float) ((Math.cos(((double) (f2 + 1.0f)) * 3.141592653589793d) / 2.0d) + 0.5d);
            case 15:
                return (float) ((Math.cos(((double) (f2 + 1.0f)) * 3.141592653589793d) + 1.0d) / 2.0d);
            case 16:
                float f13 = 1.0f - f2;
                return 1.0f - (f13 * f13);
            case 17:
                float f14 = 1.0f - f2;
                return 1.0f - (f14 * f14);
            case 18:
                return f2 * f2;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return (float) ((Math.cos(((double) (f2 + 1.0f)) * 3.141592653589793d) / 2.0d) + 0.5d);
            case 20:
                return (float) ((Math.cos(((double) (f2 + 1.0f)) * 3.141592653589793d) / 2.0d) + 0.5d);
            case 21:
                return f2 * f2;
            case 22:
                float f15 = 1.0f - f2;
                return 1.0f - (f15 * f15);
            case 23:
                return (float) ((Math.cos(((double) (f2 + 1.0f)) * 3.141592653589793d) / 2.0d) + 0.5d);
            case 24:
                return (float) ((Math.cos(((double) (f2 + 1.0f)) * 3.141592653589793d) / 2.0d) + 0.5d);
            case 25:
                return new in.swiggy.android.commons.utils.interpolator.a().getInterpolation(f2);
            case 26:
                return new in.swiggy.android.commons.utils.interpolator.a().getInterpolation(f2);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new in.swiggy.android.commons.utils.interpolator.a().getInterpolation(f2);
            case 28:
                return new in.swiggy.android.commons.utils.interpolator.a().getInterpolation(f2);
            default:
                float f16 = 1.0f - f2;
                return 1.0f - (f16 * f16);
        }
    }
}
