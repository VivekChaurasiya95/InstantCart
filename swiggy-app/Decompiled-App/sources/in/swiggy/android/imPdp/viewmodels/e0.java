package in.swiggy.android.imPdp.viewmodels;

import in.swiggy.android.perfkit.mediapolicy.MediaIntent;
import in.swiggy.android.widget.commons.mediapolicy.VideoAutoplayPolicyTelemetry$Surface;

/* JADX INFO: loaded from: classes6.dex */
public final class e0 implements in.swiggy.android.perfkit.mediapolicy.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.perfkit.mediapolicy.e f52859a;
    public final in.swiggy.android.widget.commons.mediapolicy.i b;

    public e0(in.swiggy.android.perfkit.mediapolicy.e eVar, in.swiggy.android.analytics.interfaces.a aVar) {
        this.f52859a = eVar;
        this.b = new in.swiggy.android.widget.commons.mediapolicy.i(aVar, VideoAutoplayPolicyTelemetry$Surface.IM_PDP);
    }

    @Override // in.swiggy.android.perfkit.mediapolicy.e
    public final in.swiggy.android.perfkit.mediapolicy.c a(MediaIntent mediaIntent) {
        mediaIntent.getClass();
        in.swiggy.android.perfkit.mediapolicy.c cVarA = this.f52859a.a(mediaIntent);
        int i2 = d0.f52857a[mediaIntent.ordinal()];
        in.swiggy.android.widget.commons.mediapolicy.i iVar = this.b;
        if (i2 == 1) {
            iVar.a(cVarA.f61921a);
            return cVarA;
        }
        if (i2 != 2) {
            androidx.work.impl.model.p.j();
            return null;
        }
        if (!cVarA.f61921a) {
            iVar.getClass();
            return cVarA;
        }
        if (!iVar.f69602c.get() || !iVar.f69603d.compareAndSet(false, true)) {
            return cVarA;
        }
        iVar.b("manual_play_after_autoplay_blocked", false);
        return cVarA;
    }
}
