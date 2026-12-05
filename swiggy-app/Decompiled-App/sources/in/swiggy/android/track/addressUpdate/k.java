package in.swiggy.android.track.addressUpdate;

import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class k implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TrackAddressHalfCardFragment f66209a;
    public final /* synthetic */ kotlin.jvm.internal.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TrackAddressHalfCardFragment f66210c;

    public k(TrackAddressHalfCardFragment trackAddressHalfCardFragment, kotlin.jvm.internal.f fVar, TrackAddressHalfCardFragment trackAddressHalfCardFragment2) {
        this.f66209a = trackAddressHalfCardFragment;
        this.b = fVar;
        this.f66210c = trackAddressHalfCardFragment2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        dagger.internal.e eVar = this.f66210c.S;
        if (eVar != null) {
            return new ViewModelProvider(this.f66209a, new in.swiggy.android.mvvm.utils.i(eVar)).get(com.facebook.appevents.internal.e.u(this.b));
        }
        Intrinsics.l("viewModelProvider");
        throw null;
    }
}
