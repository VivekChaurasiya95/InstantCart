package in.swiggy.android.mxn.feature.habitforming;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class i {

    @NotNull
    public static final h Companion = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f58896a;
    public final String b;

    public /* synthetic */ i(int i2, String str, boolean z) {
        this.f58896a = (i2 & 1) == 0 ? false : z;
        if ((i2 & 2) == 0) {
            this.b = "https://instamart-media-assets.swiggy.com/InstamartAssets/Habit_Formation/HF%20onboarding.json";
        } else {
            this.b = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f58896a == iVar.f58896a && Intrinsics.e(this.b, iVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.f58896a) * 31);
    }

    public final String toString() {
        return com.appsflyer.internal.k.h("HabitFormationOnboardingFeatureFlagConfig(onboardingEnabled=", ", lottieUrl=", this.b, this.f58896a, ")");
    }

    public i() {
        this.f58896a = false;
        this.b = "https://instamart-media-assets.swiggy.com/InstamartAssets/Habit_Formation/HF%20onboarding.json";
    }
}
