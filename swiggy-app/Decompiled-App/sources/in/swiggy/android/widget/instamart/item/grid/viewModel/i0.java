package in.swiggy.android.widget.instamart.item.grid.viewModel;

import in.swiggy.android.perfkit.mediapolicy.MediaIntent;
import in.swiggy.android.widget.commons.mediapolicy.VideoAutoplayPolicyTelemetry$Surface;

/* JADX INFO: loaded from: classes8.dex */
public final class i0 implements in.swiggy.android.perfkit.mediapolicy.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.perfkit.mediapolicy.e f74221a;
    public final in.swiggy.android.widget.commons.mediapolicy.i b;

    public i0(in.swiggy.android.perfkit.mediapolicy.e eVar, in.swiggy.android.analytics.interfaces.a aVar) {
        aVar.getClass();
        this.f74221a = eVar;
        this.b = new in.swiggy.android.widget.commons.mediapolicy.i(aVar, VideoAutoplayPolicyTelemetry$Surface.OIC_LISTING);
    }

    @Override // in.swiggy.android.perfkit.mediapolicy.e
    public final in.swiggy.android.perfkit.mediapolicy.c a(MediaIntent mediaIntent) {
        mediaIntent.getClass();
        in.swiggy.android.perfkit.mediapolicy.c cVarA = this.f74221a.a(mediaIntent);
        if (mediaIntent == MediaIntent.AUTOMATIC) {
            this.b.a(cVarA.f61921a);
        }
        return cVarA;
    }
}
