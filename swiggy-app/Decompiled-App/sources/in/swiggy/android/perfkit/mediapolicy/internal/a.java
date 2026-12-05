package in.swiggy.android.perfkit.mediapolicy.internal;

import in.swiggy.android.perfkit.mediapolicy.MediaIntent;
import in.swiggy.android.perfkit.mediapolicy.MediaPolicyMode;
import in.swiggy.android.perfkit.mediapolicy.c;
import in.swiggy.android.perfkit.mediapolicy.d;
import in.swiggy.android.perfkit.mediapolicy.e;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f61925a;
    public final boolean b;

    public a(d dVar, boolean z) {
        this.f61925a = dVar;
        this.b = z;
    }

    @Override // in.swiggy.android.perfkit.mediapolicy.e
    public final c a(MediaIntent mediaIntent) {
        mediaIntent.getClass();
        if (this.b && this.f61925a.f61923a == MediaPolicyMode.ENFORCED) {
            return mediaIntent == MediaIntent.USER_INITIATED ? c.f61920f : c.f61919e;
        }
        return c.f61918d;
    }
}
