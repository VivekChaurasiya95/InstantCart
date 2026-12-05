package in.swiggy.android.mxn.feature.home.video;

import androidx.work.impl.model.p;
import in.swiggy.android.perfkit.mediapolicy.MediaIntent;
import in.swiggy.android.widget.commons.mediapolicy.VideoAutoplayPolicyTelemetry$Surface;
import in.swiggy.android.widget.commons.mediapolicy.i;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.perfkit.mediapolicy.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.perfkit.mediapolicy.e f59070a;
    public final i b;

    public b(in.swiggy.android.perfkit.mediapolicy.e eVar, in.swiggy.android.analytics.interfaces.a aVar) {
        aVar.getClass();
        this.f59070a = eVar;
        this.b = new i(aVar, VideoAutoplayPolicyTelemetry$Surface.MXN_HOME_VIDEO);
    }

    @Override // in.swiggy.android.perfkit.mediapolicy.e
    public final in.swiggy.android.perfkit.mediapolicy.c a(MediaIntent mediaIntent) {
        mediaIntent.getClass();
        in.swiggy.android.perfkit.mediapolicy.c cVarA = this.f59070a.a(mediaIntent);
        int i2 = a.f59069a[mediaIntent.ordinal()];
        i iVar = this.b;
        if (i2 == 1) {
            iVar.a(cVarA.f61921a);
            return cVarA;
        }
        if (i2 != 2) {
            p.j();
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
