package in.swiggy.android.track.v4.fragment;

import androidx.lifecycle.ViewModelProvider;
import in.swiggy.android.dagger.a6;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TrackActionsFragment f66833a;
    public final /* synthetic */ kotlin.jvm.internal.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TrackActionsFragment f66834c;

    public f(TrackActionsFragment trackActionsFragment, kotlin.jvm.internal.f fVar, TrackActionsFragment trackActionsFragment2) {
        this.f66833a = trackActionsFragment;
        this.b = fVar;
        this.f66834c = trackActionsFragment2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        a6 a6Var = this.f66834c.O;
        if (a6Var != null) {
            return new ViewModelProvider(this.f66833a, new in.swiggy.android.mvvm.utils.i(a6Var)).get(com.facebook.appevents.internal.e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
