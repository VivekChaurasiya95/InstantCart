package androidx.compose.ui.graphics;

import android.view.autofill.AutofillId;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements androidx.compose.ui.graphics.colorspace.h, androidx.core.splashscreen.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7006a;

    public /* synthetic */ a(int i2) {
        this.f7006a = i2;
    }

    public static /* bridge */ /* synthetic */ AutofillId e(Object obj) {
        return (AutofillId) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void f(int i2, String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3 + ((char) i2));
    }

    @Override // androidx.compose.ui.graphics.colorspace.h
    public double a(double d2) {
        switch (this.f7006a) {
            case 15:
                double d3 = d2 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? -d2 : d2;
                return Math.copySign(d3 >= 0.0031308049535603718d ? (Math.pow(d3, 0.4166666666666667d) - 0.05213270142180095d) / 0.9478672985781991d : d3 / 0.07739938080495357d, d2);
            case 16:
                double d4 = d2 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? -d2 : d2;
                return Math.copySign(d4 >= 0.04045d ? Math.pow((0.9478672985781991d * d4) + 0.05213270142180095d, 2.4d) : d4 * 0.07739938080495357d, d2);
            case 17:
                float[] fArr = androidx.compose.ui.graphics.colorspace.c.f7030a;
                return androidx.compose.ui.graphics.colorspace.c.b(androidx.compose.ui.graphics.colorspace.c.f7031c, d2);
            case 18:
                float[] fArr2 = androidx.compose.ui.graphics.colorspace.c.f7030a;
                return androidx.compose.ui.graphics.colorspace.c.a(androidx.compose.ui.graphics.colorspace.c.f7031c, d2);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                float[] fArr3 = androidx.compose.ui.graphics.colorspace.c.f7030a;
                return androidx.compose.ui.graphics.colorspace.c.d(androidx.compose.ui.graphics.colorspace.c.f7032d, d2);
            case 20:
                float[] fArr4 = androidx.compose.ui.graphics.colorspace.c.f7030a;
                return androidx.compose.ui.graphics.colorspace.c.c(androidx.compose.ui.graphics.colorspace.c.f7032d, d2);
            default:
                return d2;
        }
    }

    @Override // androidx.core.splashscreen.f
    public boolean b() {
        return false;
    }
}
