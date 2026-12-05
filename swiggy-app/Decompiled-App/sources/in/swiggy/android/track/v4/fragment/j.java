package in.swiggy.android.track.v4.fragment;

import androidx.fragment.app.FragmentActivity;
import com.facebook.appevents.iap.t;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66839a;
    public final /* synthetic */ TrackOrderFragmentV4 b;

    public /* synthetic */ j(TrackOrderFragmentV4 trackOrderFragmentV4, int i2) {
        this.f66839a = i2;
        this.b = trackOrderFragmentV4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f66839a;
        TrackOrderFragmentV4 trackOrderFragmentV4 = this.b;
        switch (i2) {
            case 0:
                int i3 = TrackOrderFragmentV4.i2;
                FragmentActivity activity = trackOrderFragmentV4.getActivity();
                if (activity != null) {
                    int i4 = TrackOrderFragmentV4.i2;
                    dagger.a aVar = trackOrderFragmentV4.T1;
                    if (aVar == null) {
                        Intrinsics.l("swiggyAppUpdateManager");
                        throw null;
                    }
                    ((in.swiggy.android.apputils.appUpdate.e) aVar.get()).d(activity, 1001);
                }
                return Unit.f87273a;
            case 1:
                int i5 = TrackOrderFragmentV4.i2;
                trackOrderFragmentV4.I1();
                return Unit.f87273a;
            case 2:
                int i6 = TrackOrderFragmentV4.i2;
                dagger.a aVar2 = trackOrderFragmentV4.W1;
                if (aVar2 == null) {
                    Intrinsics.l("featureFlag");
                    throw null;
                }
                String value = ((IFeatureFlags) aVar2.get()).getValue("enable_track_map_deferred_init");
                if (value == null) {
                    value = "true";
                }
                return Boolean.valueOf(Boolean.parseBoolean(value));
            default:
                int i7 = TrackOrderFragmentV4.i2;
                dagger.a aVar3 = trackOrderFragmentV4.W1;
                if (aVar3 == null) {
                    Intrinsics.l("featureFlag");
                    throw null;
                }
                Object obj = aVar3.get();
                obj.getClass();
                return Boolean.valueOf(t.H((IFeatureFlags) obj));
        }
    }
}
