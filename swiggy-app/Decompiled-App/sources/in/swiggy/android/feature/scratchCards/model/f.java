package in.swiggy.android.feature.scratchCards.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@g
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f50084a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f50085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f50086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f50087e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f50088f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f50089g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f50090h;

    public /* synthetic */ f(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, c cVar) {
        this.f50084a = (i2 & 1) == 0 ? "android/static-assets/images/scratch-card/wrapper-scratch-card-v2.png" : str;
        if ((i2 & 2) == 0) {
            this.b = "android/static-assets/images/scratch-card/scratch-better-luck-white.png";
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f50085c = "https://media-assets.swiggy.com/android/static-assets/others/pink_scratch_card_ftue.lottie";
        } else {
            this.f50085c = str3;
        }
        if ((i2 & 8) == 0) {
            this.f50086d = "android/static-assets/images/scratch-card/scratch-bg-overlay-v2-4.png";
        } else {
            this.f50086d = str4;
        }
        if ((i2 & 16) == 0) {
            this.f50087e = "android/static-assets/images/scratch-card/scratch-bg-overlay-inside-v2-3.png";
        } else {
            this.f50087e = str5;
        }
        if ((i2 & 32) == 0) {
            this.f50088f = "android/static-assets/images/scratch-card/scratch-bg-overlay-inside-v1.png";
        } else {
            this.f50088f = str6;
        }
        if ((i2 & 64) == 0) {
            this.f50089g = "android/static-assets/images/scratch-card/scratch-better-luck-blue.png";
        } else {
            this.f50089g = str7;
        }
        if ((i2 & 128) == 0) {
            this.f50090h = new c();
        } else {
            this.f50090h = cVar;
        }
    }

    public final String a() {
        return this.f50085c;
    }

    public final String b() {
        return this.f50084a;
    }

    public final String c() {
        return this.f50086d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f50084a, fVar.f50084a) && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f50085c, fVar.f50085c) && Intrinsics.e(this.f50086d, fVar.f50086d) && Intrinsics.e(this.f50087e, fVar.f50087e) && Intrinsics.e(this.f50088f, fVar.f50088f) && Intrinsics.e(this.f50089g, fVar.f50089g) && Intrinsics.e(this.f50090h, fVar.f50090h);
    }

    public final int hashCode() {
        return this.f50090h.hashCode() + w.b(w.b(w.b(w.b(w.b(w.b(this.f50084a.hashCode() * 31, 31, this.b), 31, this.f50085c), 31, this.f50086d), 31, this.f50087e), 31, this.f50088f), 31, this.f50089g);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ScratchCardConfig(overlayV1UnscratchedBackgroundAsset=", this.f50084a, ", overlayV1BetterLuckNextTimeAsset=", this.b, ", overlayV1FtueLottieURL=");
        androidx.compose.ui.unit.a.z(sbW, this.f50085c, ", overlayV2UnscratchedBackgroundAsset=", this.f50086d, ", overlayV2BackgroundAsset=");
        androidx.compose.ui.unit.a.z(sbW, this.f50087e, ", overlayV1AlternativeBackgroundAsset=", this.f50088f, ", overlayV1AlternativeBetterLuckAsset=");
        sbW.append(this.f50089g);
        sbW.append(", overlayV2TiltConfig=");
        sbW.append(this.f50090h);
        sbW.append(")");
        return sbW.toString();
    }

    public f() {
        c cVar = new c();
        this.f50084a = "android/static-assets/images/scratch-card/wrapper-scratch-card-v2.png";
        this.b = "android/static-assets/images/scratch-card/scratch-better-luck-white.png";
        this.f50085c = "https://media-assets.swiggy.com/android/static-assets/others/pink_scratch_card_ftue.lottie";
        this.f50086d = "android/static-assets/images/scratch-card/scratch-bg-overlay-v2-4.png";
        this.f50087e = "android/static-assets/images/scratch-card/scratch-bg-overlay-inside-v2-3.png";
        this.f50088f = "android/static-assets/images/scratch-card/scratch-bg-overlay-inside-v1.png";
        this.f50089g = "android/static-assets/images/scratch-card/scratch-better-luck-blue.png";
        this.f50090h = cVar;
    }
}
