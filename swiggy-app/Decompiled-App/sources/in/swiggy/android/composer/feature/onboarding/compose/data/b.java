package in.swiggy.android.composer.feature.onboarding.compose.data;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lin/swiggy/android/composer/feature/onboarding/compose/data/b;", "", "Lin/swiggy/android/composer/feature/onboarding/compose/data/a;", "a", "Lin/swiggy/android/composer/feature/onboarding/compose/data/a;", "getLandingPage", "()Lin/swiggy/android/composer/feature/onboarding/compose/data/a;", "landingPage", "composer"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("landingPageNUDU_android")
    @NotNull
    private final a landingPage;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.landingPage, ((b) obj).landingPage);
    }

    public final int hashCode() {
        return this.landingPage.hashCode();
    }

    public final String toString() {
        return "NewNuxOnboardData(landingPage=" + this.landingPage + ")";
    }
}
