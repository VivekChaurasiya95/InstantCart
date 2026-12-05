package in.swiggy.android.feature.address.smartNudges.latLngCorrection;

import androidx.lifecycle.ViewModelProvider;
import in.swiggy.android.dagger.v3;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LatLngCorrectionActivity f47703a;
    public final /* synthetic */ kotlin.jvm.internal.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LatLngCorrectionActivity f47704c;

    public e(LatLngCorrectionActivity latLngCorrectionActivity, kotlin.jvm.internal.f fVar, LatLngCorrectionActivity latLngCorrectionActivity2) {
        this.f47703a = latLngCorrectionActivity;
        this.b = fVar;
        this.f47704c = latLngCorrectionActivity2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        v3 v3Var = this.f47704c.f47663k;
        if (v3Var != null) {
            return new ViewModelProvider(this.f47703a, new in.swiggy.android.mvvm.utils.i(v3Var)).get(com.facebook.appevents.internal.e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
