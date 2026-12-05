package in.swiggy.android.eventMigration;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f47601a;
    public final q0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e0 f47602c;

    public b(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        this.f47601a = iFeatureFlags;
        q0 q0VarA = i.a(Boolean.FALSE);
        this.b = q0VarA;
        this.f47602c = i.d(q0VarA);
        n.w(n.a(o0.f88175a), null, null, new EventPauseResumeUseCase$observeNonConfigEventDispatchResume$1(this, null), 3);
    }

    public final void a(boolean z) {
        com.airbnb.lottie.compose.a.B(z, this.b, null);
    }
}
