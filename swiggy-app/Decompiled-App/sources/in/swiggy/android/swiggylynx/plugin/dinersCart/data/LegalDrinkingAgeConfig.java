package in.swiggy.android.swiggylynx.plugin.dinersCart.data;

import androidx.camera.camera2.internal.l;
import com.google.android.gms.internal.ads.a;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/data/LegalDrinkingAgeConfig;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class LegalDrinkingAgeConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f65263a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f65266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f65267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f65268g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f65269h;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/data/LegalDrinkingAgeConfig$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/data/LegalDrinkingAgeConfig;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return LegalDrinkingAgeConfig$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ LegalDrinkingAgeConfig(int i2, boolean z, int i3, String str, String str2, String str3, String str4, String str5, int i4) {
        if ((i2 & 1) == 0) {
            this.f65263a = false;
        } else {
            this.f65263a = z;
        }
        if ((i2 & 2) == 0) {
            this.b = 0;
        } else {
            this.b = i3;
        }
        if ((i2 & 4) == 0) {
            this.f65264c = "";
        } else {
            this.f65264c = str;
        }
        if ((i2 & 8) == 0) {
            this.f65265d = "";
        } else {
            this.f65265d = str2;
        }
        if ((i2 & 16) == 0) {
            this.f65266e = "";
        } else {
            this.f65266e = str3;
        }
        if ((i2 & 32) == 0) {
            this.f65267f = "";
        } else {
            this.f65267f = str4;
        }
        if ((i2 & 64) == 0) {
            this.f65268g = "";
        } else {
            this.f65268g = str5;
        }
        if ((i2 & 128) == 0) {
            this.f65269h = 0;
        } else {
            this.f65269h = i4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LegalDrinkingAgeConfig)) {
            return false;
        }
        LegalDrinkingAgeConfig legalDrinkingAgeConfig = (LegalDrinkingAgeConfig) obj;
        return this.f65263a == legalDrinkingAgeConfig.f65263a && this.b == legalDrinkingAgeConfig.b && Intrinsics.e(this.f65264c, legalDrinkingAgeConfig.f65264c) && Intrinsics.e(this.f65265d, legalDrinkingAgeConfig.f65265d) && Intrinsics.e(this.f65266e, legalDrinkingAgeConfig.f65266e) && Intrinsics.e(this.f65267f, legalDrinkingAgeConfig.f65267f) && Intrinsics.e(this.f65268g, legalDrinkingAgeConfig.f65268g) && this.f65269h == legalDrinkingAgeConfig.f65269h;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f65269h) + w.b(w.b(w.b(w.b(w.b(l.b(this.b, Boolean.hashCode(this.f65263a) * 31, 31), 31, this.f65264c), 31, this.f65265d), 31, this.f65266e), 31, this.f65267f), 31, this.f65268g);
    }

    public final String toString() {
        StringBuilder sbI = a.i("LegalDrinkingAgeConfig(isEnabled=", ", legalDrinkingAge=", this.b, ", titleText=", this.f65263a);
        androidx.compose.ui.unit.a.z(sbI, this.f65264c, ", subtitleText=", this.f65265d, ", consentText=");
        androidx.compose.ui.unit.a.z(sbI, this.f65266e, ", primaryButtonText=", this.f65267f, ", secondaryButtonText=");
        sbI.append(this.f65268g);
        sbI.append(", windowTimeInSeconds=");
        sbI.append(this.f65269h);
        sbI.append(")");
        return sbI.toString();
    }

    public LegalDrinkingAgeConfig(boolean z, int i2, String str, String str2, String str3, String str4, String str5, int i3) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        this.f65263a = z;
        this.b = i2;
        this.f65264c = str;
        this.f65265d = str2;
        this.f65266e = str3;
        this.f65267f = str4;
        this.f65268g = str5;
        this.f65269h = i3;
    }
}
